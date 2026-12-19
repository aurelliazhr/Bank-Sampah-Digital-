package src;

import java.util.*;

public class GrafRuteAngkut {
    private static class Sisi {
        String tujuan;
        double bobot;
        Sisi(String tujuan, double bobot) {
            this.tujuan = tujuan;
            this.bobot = bobot;
        }
    }

    private final Map<String, List<Sisi>> adj = new LinkedHashMap<>();

    public void tambahSimpul(String simpul) {
        adj.putIfAbsent(simpul, new ArrayList<>());
    }

    public void tambahSisiDuaArah(String asal, String tujuan, double jarakKm) {
        tambahSimpul(asal);
        tambahSimpul(tujuan);
        adj.get(asal).add(new Sisi(tujuan, jarakKm));
        adj.get(tujuan).add(new Sisi(asal, jarakKm));
    }

    public Set<String> getSimpul() {
        return adj.keySet();
    }

    public List<String> bfs(String mulai) {
        List<String> urutan = new ArrayList<>();
        if (!adj.containsKey(mulai)) return urutan;
        Set<String> dikunjungi = new HashSet<>();
        List<String> queue = new ArrayList<>(); // tanpa java.util.LinkedList
        dikunjungi.add(mulai);
        queue.add(mulai);
        int head = 0;
        while (head < queue.size()) {
            String u = queue.get(head++);
            urutan.add(u);
            for (Sisi s : adj.get(u)) {
                if (!dikunjungi.contains(s.tujuan)) {
                    dikunjungi.add(s.tujuan);
                    queue.add(s.tujuan);
                }
            }
        }
        return urutan;
    }

    public List<String> dfs(String mulai) {
        List<String> urutan = new ArrayList<>();
        if (!adj.containsKey(mulai)) return urutan;
        dfsRec(mulai, new HashSet<>(), urutan);
        return urutan;
    }

    private void dfsRec(String u, Set<String> dikunjungi, List<String> urutan) {
        dikunjungi.add(u);
        urutan.add(u);
        for (Sisi s : adj.get(u)) {
            if (!dikunjungi.contains(s.tujuan)) {
                dfsRec(s.tujuan, dikunjungi, urutan);
            }
        }
    }

    public String dijkstra(String mulai, String tujuan) {
        if (!adj.containsKey(mulai) || !adj.containsKey(tujuan)) {
            return "Simpul lokasi tidak ditemukan.";
        }
        Map<String, Double> jarak = new HashMap<>();
        Map<String, String> prev = new HashMap<>();
        for (String v : adj.keySet()) jarak.put(v, Double.POSITIVE_INFINITY);
        jarak.put(mulai, 0.0);

        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingDouble(jarak::get));
        pq.add(mulai);

        while (!pq.isEmpty()) {
            String u = pq.poll();
            if (u.equals(tujuan)) break;
            for (Sisi s : adj.get(u)) {
                double alt = jarak.get(u) + s.bobot;
                if (alt < jarak.get(s.tujuan)) {
                    jarak.put(s.tujuan, alt);
                    prev.put(s.tujuan, u);
                    pq.remove(s.tujuan);
                    pq.add(s.tujuan);
                }
            }
        }

        if (jarak.get(tujuan) == Double.POSITIVE_INFINITY) {
            return "Graf tidak terhubung antara " + mulai + " dan " + tujuan;
        }

        List<String> jalur = new ArrayList<>();
        for (String at = tujuan; at != null; at = prev.get(at)) {
            jalur.add(at);
        }
        Collections.reverse(jalur);
        return String.format("Rute Terpendek: %s\nTotal Jarak: %.1f km (Hemat BBM & Emisi CO2)",
                String.join(" -> ", jalur), jarak.get(tujuan));
    }
}
