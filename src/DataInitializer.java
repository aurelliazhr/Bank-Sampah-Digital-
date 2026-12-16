package src;

import java.io.*;

public class DataInitializer {
    public static void muatDataAwal(
            NasabahBST bst,
            SampahLinkedList listSampah,
            RotasiArmadaCircularList circularTruk,
            GrafRuteAngkut graf,
            String csvPath) {

        // 1. Muat >= 20 data nasabah (dari CSV jika ada, jika tidak dari data bawaan)
        File file = new File(csvPath);
        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                boolean header = true;
                while ((line = br.readLine()) != null) {
                    if (header) { header = false; continue; }
                    String[] p = line.split(",");
                    if (p.length >= 2) {
                        int rek = Integer.parseInt(p[0].trim());
                        String nama = p[1].trim();
                        Nasabah n = new Nasabah(rek, nama);
                        if (p.length >= 4) {
                            n.tambahSaldoDanPoin(Double.parseDouble(p[2].trim()), Integer.parseInt(p[3].trim()));
                        }
                        bst.insert(n);
                    }
                }
            } catch (Exception e) {
                muatNasabahDefault(bst);
            }
        } else {
            muatNasabahDefault(bst);
        }

        // 2. Jenis Sampah (Linked List)
        listSampah.insertBelakang(new JenisSampah("PL01", "Botol Plastik PET", 3500, 10));
        listSampah.insertBelakang(new JenisSampah("PL02", "Plastik Kemasan PP", 2200, 6));
        listSampah.insertBelakang(new JenisSampah("KR01", "Kardus Cokelat", 2000, 5));
        listSampah.insertBelakang(new JenisSampah("KR02", "Kertas HVS / Buku", 2500, 7));
        listSampah.insertBelakang(new JenisSampah("LG01", "Kaleng Aluminium", 12000, 25));
        listSampah.insertBelakang(new JenisSampah("LG02", "Besi Tua Campur", 4500, 12));
        listSampah.insertBelakang(new JenisSampah("KC01", "Botol Kaca Bening", 1500, 4));

        // 3. Armada Angkut (Circular Linked List)
        circularTruk.insert("Truk Hijau 01 - Tim Pak Hendra");
        circularTruk.insert("Truk Hijau 02 - Tim Pak Dedi");
        circularTruk.insert("Pick-Up Unit 03 - Tim Mas Rizky");
        circularTruk.insert("Truk Kompak 04 - Tim Pak Wahyu");

        // 4. Graf Berbobot (8 Simpul, 12 Sisi - Jaringan TPS ke TPA Banjarbakula)
        graf.tambahSisiDuaArah("Bank Sampah Melati (TPS 1)", "TPS Loktabat Utara", 2.4);
        graf.tambahSisiDuaArah("Bank Sampah Melati (TPS 1)", "TPS Kemuning", 1.8);
        graf.tambahSisiDuaArah("TPS Loktabat Utara", "TPS Mentaos", 2.1);
        graf.tambahSisiDuaArah("TPS Loktabat Utara", "TPS Syamsudin Noor", 5.2);
        graf.tambahSisiDuaArah("TPS Kemuning", "TPS Mentaos", 1.9);
        graf.tambahSisiDuaArah("TPS Kemuning", "TPS Sungai Besar", 2.6);
        graf.tambahSisiDuaArah("TPS Mentaos", "TPS Landasan Ulin", 4.7);
        graf.tambahSisiDuaArah("TPS Sungai Besar", "TPS Cempaka", 4.3);
        graf.tambahSisiDuaArah("TPS Sungai Besar", "TPS Landasan Ulin", 5.5);
        graf.tambahSisiDuaArah("TPS Syamsudin Noor", "TPS Landasan Ulin", 3.1);
        graf.tambahSisiDuaArah("TPS Landasan Ulin", "TPA Regional Banjarbakula", 7.4);
        graf.tambahSisiDuaArah("TPS Cempaka", "TPA Regional Banjarbakula", 6.2);
    }

    private static void muatNasabahDefault(NasabahBST bst) {
        Object[][] data = {
            {1010, "Siti Aminah"}, {1005, "Budi Santoso"}, {1015, "Rina Marlina"},
            {1002, "Ahmad Fauzi"}, {1008, "Dewi Lestari"}, {1012, "Hendra Wijaya"},
            {1018, "Nurul Hidayah"}, {1001, "Rizky Pratama"}, {1004, "Fitriani"},
            {1007, "Agus Setiawan"}, {1009, "Maya Sari"}, {1011, "Dedi Kurniawan"},
            {1014, "Sri Wahyuni"}, {1017, "Bambang Supriyadi"}, {1020, "Indah Permata"},
            {1003, "Yusuf Maulana"}, {1006, "Ratna Dewi"}, {1013, "Fajar Nugroho"},
            {1016, "Nadia Putri"}, {1019, "Zulkifli Hasan"}
        };
        for (Object[] row : data) {
            bst.insert(new Nasabah((int) row[0], (String) row[1]));
        }
    }

    public static boolean simpanNasabahKeCSV(NasabahBST bst, String csvPath) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(csvPath))) {
            pw.println("no_rekening,nama,saldo,total_poin");
            for (Nasabah n : bst.toSortedList()) {
                pw.printf("%d,%s,%.0f,%d%n", n.getNoRekening(), n.getNama(), n.getSaldo(), n.getTotalPoin());
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
