package src;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class BaPaDiConsoleApp {
    public static void main(String[] args) {
        NasabahBST bstNasabah = new NasabahBST();
        SampahLinkedList listSampah = new SampahLinkedList();
        RotasiArmadaCircularList circularTruk = new RotasiArmadaCircularList();
        AntreanSetoranQueue queueAntrean = new AntreanSetoranQueue(50);
        RiwayatTransaksiStack stackTransaksi = new RiwayatTransaksiStack(50);
        GrafRuteAngkut grafRute = new GrafRuteAngkut();

        String csvPath = "data_nasabah.csv";
        DataInitializer.muatDataAwal(bstNasabah, listSampah, circularTruk, grafRute, csvPath);

        Scanner sc = new Scanner(System.in);
        double totalSampahKg = 0.0;
        boolean jalan = true;

        while (jalan) {
            System.out.println("\n====================================================");
            System.out.println("  BaPaDi - BANK SAMPAH DIGITAL (SDGs 11 & 12)");
            System.out.println("====================================================");
            System.out.println("1. Data Nasabah (BST: Tambah, Cari, Inorder/Pre/Post, Min/Max)");
            System.out.println("2. Katalog Jenis Sampah (Linked List: Tambah, Hapus, Cari, Tampil)");
            System.out.println("3. Antrean Setoran Nasabah (Queue: Enqueue, Tampil, Clear)");
            System.out.println("4. Proses Setoran Loket (Dequeue + Rekursi + Push Stack)");
            System.out.println("5. Undo Setoran Terakhir (Stack: Peek & Pop)");
            System.out.println("6. Rotasi Armada Angkut (Circular List: Tampil & Putar Jadwal)");
            System.out.println("7. Rute Angkut TPS ke TPA (Graf: BFS, DFS & Dijkstra)");
            System.out.println("8. Dashboard DLH & Simpan Data ke CSV (Pengayaan 1)");
            System.out.println("9. Buka Antarmuka GUI Swing (Pengayaan 2)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            String pilihan = sc.nextLine().trim();
            switch (pilihan) {
                case "1":
                    System.out.println("\n--- MENU NASABAH (BST) ---");
                    System.out.println("a. Tambah Nasabah | b. Cari No. Rek | c. Tampil Inorder | d. Preorder & Postorder | e. Min & Max Rek");
                    System.out.print("Pilih sub-menu: ");
                    String sub1 = sc.nextLine().trim().toLowerCase();
                    if (sub1.equals("a")) {
                        System.out.print("No. Rekening (angka): ");
                        int rek = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Nama Nasabah: ");
                        String nama = sc.nextLine().trim();
                        bstNasabah.insert(new Nasabah(rek, nama));
                        System.out.println("Nasabah berhasil ditambahkan ke BST.");
                    } else if (sub1.equals("b")) {
                        System.out.print("Masukkan No. Rekening: ");
                        int rek = Integer.parseInt(sc.nextLine().trim());
                        Nasabah n = bstNasabah.search(rek);
                        System.out.println(n != null ? "Ditemukan: " + n : "Nasabah tidak ditemukan.");
                    } else if (sub1.equals("c")) {
                        System.out.println("Daftar Nasabah Terurut (Inorder):");
                        bstNasabah.inorder();
                    } else if (sub1.equals("d")) {
                        System.out.println("Preorder:"); bstNasabah.preorder();
                        System.out.println("Postorder:"); bstNasabah.postorder();
                    } else if (sub1.equals("e")) {
                        System.out.println("Rekening Terkecil (Min): " + bstNasabah.min());
                        System.out.println("Rekening Terbesar (Max): " + bstNasabah.max());
                    }
                    break;

                case "2":
                    System.out.println("\n--- KATALOG JENIS SAMPAH (LINKED LIST) ---");
                    listSampah.tampil();
                    System.out.println("a. Tambah Belakang | b. Tambah Depan | c. Hapus Kode | d. Cari Kode");
                    System.out.print("Pilih (Enter untuk kembali): ");
                    String sub2 = sc.nextLine().trim().toLowerCase();
                    if (sub2.equals("a") || sub2.equals("b")) {
                        System.out.print("Kode: "); String k = sc.nextLine().trim();
                        System.out.print("Nama: "); String nm = sc.nextLine().trim();
                        System.out.print("Harga/kg: "); double h = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("Poin/kg: "); int p = Integer.parseInt(sc.nextLine().trim());
                        JenisSampah js = new JenisSampah(k, nm, h, p);
                        if (sub2.equals("a")) listSampah.insertBelakang(js); else listSampah.insertDepan(js);
                        System.out.println("Berhasil ditambahkan.");
                    } else if (sub2.equals("c")) {
                        System.out.print("Kode yang dihapus: ");
                        System.out.println(listSampah.hapus(sc.nextLine().trim()) ? "Berhasil dihapus." : "Kode tidak ditemukan.");
                    } else if (sub2.equals("d")) {
                        System.out.print("Kode yang dicari: ");
                        JenisSampah found = listSampah.cari(sc.nextLine().trim());
                        System.out.println(found != null ? "Ditemukan: " + found : "Tidak ditemukan.");
                    }
                    break;

                case "3":
                    System.out.println("\n--- ANTREAN SETORAN (QUEUE) ---");
                    queueAntrean.print();
                    System.out.print("Masukkan No. Rekening untuk masuk antrean (0 untuk batal): ");
                    int rekAntre = Integer.parseInt(sc.nextLine().trim());
                    if (rekAntre != 0) {
                        Nasabah n = bstNasabah.search(rekAntre);
                        if (n != null) {
                            queueAntrean.enqueue(n);
                            System.out.println(n.getNama() + " masuk antrean.");
                        } else {
                            System.out.println("No. Rekening tidak terdaftar.");
                        }
                    }
                    break;

                case "4":
                    if (queueAntrean.isEmpty()) {
                        System.out.println("Antrean kosong! Tambahkan nasabah ke antrean di Menu 3.");
                        break;
                    }
                    Nasabah dilayani = queueAntrean.dequeue();
                    System.out.println("\nMelayani Nasabah: " + dilayani);
                    listSampah.tampil();
                    List<ItemSetoran> keranjang = new ArrayList<>();
                    while (true) {
                        System.out.print("Masukkan Kode Sampah (atau ketik 'selesai'): ");
                        String kode = sc.nextLine().trim();
                        if (kode.equalsIgnoreCase("selesai")) break;
                        JenisSampah js = listSampah.cari(kode);
                        if (js == null) {
                            System.out.println("Kode sampah tidak ditemukan!");
                            continue;
                        }
                        System.out.print("Berat (kg): ");
                        double berat = Double.parseDouble(sc.nextLine().trim());
                        keranjang.add(new ItemSetoran(js, berat));
                    }
                    if (!keranjang.isEmpty()) {
                        double totBerat = KalkulatorRekursif.hitungTotalBerat(keranjang, 0);
                        double totRp = KalkulatorRekursif.hitungTotalRupiah(keranjang, 0);
                        int totPoin = KalkulatorRekursif.hitungTotalPoin(keranjang, 0);

                        dilayani.tambahSaldoDanPoin(totRp, totPoin);
                        totalSampahKg += totBerat;
                        stackTransaksi.push(new TransaksiSetoran(dilayani.getNoRekening(), dilayani.getNama(), totBerat, totRp, totPoin));
                        System.out.printf("Setoran Selesai (Rekursif) -> Berat: %.2f kg | Saldo +Rp%.0f | Poin +%d%n",
                                totBerat, totRp, totPoin);
                    }
                    break;

                case "5":
                    if (stackTransaksi.isEmpty()) {
                        System.out.println("Tidak ada transaksi di Stack untuk di-Undo.");
                    } else {
                        System.out.println("Transaksi Terakhir (Peek): " + stackTransaksi.peek());
                        System.out.print("Batalkan transaksi ini? (y/n): ");
                        if (sc.nextLine().trim().equalsIgnoreCase("y")) {
                            TransaksiSetoran batal = stackTransaksi.pop();
                            Nasabah n = bstNasabah.search(batal.getNoRekening());
                            if (n != null) {
                                n.kurangiSaldoDanPoin(batal.getTotalRupiah(), batal.getTotalPoin());
                                totalSampahKg = Math.max(0, totalSampahKg - batal.getTotalBerat());
                            }
                            System.out.println("UNDO berhasil! Saldo dan poin nasabah dikembalikan.");
                        }
                    }
                    break;

                case "6":
                    System.out.println("\n--- ROTASI ARMADA ANGKUT (CIRCULAR LIST) ---");
                    circularTruk.tampil();
                    System.out.print("Putar giliran ke armada berikutnya? (y/n): ");
                    if (sc.nextLine().trim().equalsIgnoreCase("y")) {
                        System.out.println("Armada bertugas berikutnya: " + circularTruk.putarBerikutnya());
                    }
                    break;

                case "7":
                    System.out.println("\n--- RUTE TPS KE TPA (GRAF BERBOBOT) ---");
                    List<String> lokasi = new ArrayList<>(grafRute.getSimpul());
                    for (int i = 0; i < lokasi.size(); i++) {
                        System.out.println((i + 1) + ". " + lokasi.get(i));
                    }
                    System.out.print("Pilih nomor lokasi asal (TPS): ");
                    String asal = lokasi.get(Integer.parseInt(sc.nextLine().trim()) - 1);
                    System.out.print("Pilih nomor lokasi tujuan (TPA): ");
                    String tujuan = lokasi.get(Integer.parseInt(sc.nextLine().trim()) - 1);

                    System.out.println("Penelusuran BFS dari " + asal + ": " + grafRute.bfs(asal));
                    System.out.println("Penelusuran DFS dari " + asal + ": " + grafRute.dfs(asal));
                    System.out.println(grafRute.dijkstra(asal, tujuan));
                    break;

                case "8":
                    System.out.println("\n--- DASHBOARD MONITORING DLH & EKSPOR CSV ---");
                    System.out.printf("Total Sampah Terkelola: %.2f kg | Reduksi Emisi: %.2f kg CO2e%n",
                            totalSampahKg, totalSampahKg * 1.5);
                    if (DataInitializer.simpanNasabahKeCSV(bstNasabah, csvPath)) {
                        System.out.println("Data nasabah berhasil disimpan ke " + csvPath);
                    }
                    break;

                case "9":
                    System.out.println("Membuka jendela GUI Swing BaPaDi...");
                    SwingUtilities.invokeLater(() -> {
                        new BaPaDiSwingGUI(bstNasabah, listSampah, circularTruk, queueAntrean, stackTransaksi, grafRute, csvPath).setVisible(true);
                    });
                    break;

                case "0":
                    jalan = false;
                    System.out.println("Terima kasih telah menggunakan BaPaDi!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        sc.close();
    }
}
