package src;

public class RotasiArmadaCircularList {
    private static class Node {
        String namaArmada;
        Node next;
        Node(String namaArmada) { this.namaArmada = namaArmada; }
    }

    private Node tail;
    private Node current;

    public void insert(String namaArmada) {
        Node baru = new Node(namaArmada);
        if (tail == null) {
            tail = baru;
            tail.next = tail;
            current = tail;
        } else {
            baru.next = tail.next;
            tail.next = baru;
            tail = baru;
        }
    }

    public boolean hapus(String namaArmada) {
        if (tail == null) return false;
        Node curr = tail.next;
        Node prev = tail;
        do {
            if (curr.namaArmada.equalsIgnoreCase(namaArmada)) {
                if (curr == tail && curr.next == tail) {
                    tail = null;
                    current = null;
                } else {
                    prev.next = curr.next;
                    if (curr == tail) tail = prev;
                    if (curr == current) current = curr.next;
                }
                return true;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != tail.next);
        return false;
    }

    public String putarBerikutnya() {
        if (current == null) return null;
        current = current.next;
        return current.namaArmada;
    }

    public String getCurrent() {
        return current != null ? current.namaArmada : "Belum ada armada";
    }

    public void tampil() {
        if (tail == null) {
            System.out.println("Tidak ada armada terdaftar.");
            return;
        }
        Node curr = tail.next;
        do {
            String aktif = (curr == current) ? " [BERTUGAS SAAT INI]" : "";
            System.out.println(" - " + curr.namaArmada + aktif);
            curr = curr.next;
        } while (curr != tail.next);
    }
}
