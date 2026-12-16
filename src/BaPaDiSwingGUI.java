package src;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class BaPaDiSwingGUI extends JFrame {
    private final NasabahBST bstNasabah;
    private final SampahLinkedList listSampah;
    private final RotasiArmadaCircularList circularTruk;
    private final AntreanSetoranQueue queueAntrean;
    private final RiwayatTransaksiStack stackTransaksi;
    private final GrafRuteAngkut grafRute;
    private final String csvPath;

    private final List<ItemSetoran> keranjangSaatIni = new ArrayList<>();
    private double totalSampahTerkelolaKg = 0.0;

    private DefaultTableModel modelTabelNasabah, modelTabelAntrean, modelTabelKeranjang, modelTabelSampah;
    private JLabel lblNasabahDilayani, lblTotalRekursif, lblArmadaAktif, lblStatistikDLH;
    private JComboBox<JenisSampah> comboJenisSampah;
    private JComboBox<String> comboAsal, comboTujuan;

    public BaPaDiSwingGUI(
            NasabahBST bstNasabah,
            SampahLinkedList listSampah,
            RotasiArmadaCircularList circularTruk,
            AntreanSetoranQueue queueAntrean,
            RiwayatTransaksiStack stackTransaksi,
            GrafRuteAngkut grafRute,
            String csvPath) {
        this.bstNasabah = bstNasabah;
        this.listSampah = listSampah;
        this.circularTruk = circularTruk;
        this.queueAntrean = queueAntrean;
        this.stackTransaksi = stackTransaksi;
        this.grafRute = grafRute;
        this.csvPath = csvPath;
        setupUI();
    }

    private void setupUI() {
        setTitle("BaPaDi - Bank Sampah Digital (GUI Swing - SDGs 11 & 12)");
        setSize(980, 640);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("SansSerif", Font.BOLD, 13));

        tabbedPane.addTab("1. Nasabah (BST) & Antrean (Queue)", buatPanelNasabahDanAntrean());
        tabbedPane.addTab("2. Setoran (Rekursi) & Undo (Stack)", buatPanelTransaksiSetoran());
        tabbedPane.addTab("3. Katalog Sampah (Linked List)", buatPanelKatalogSampah());
        tabbedPane.addTab("4. Rute Angkut (Graf) & DLH", buatPanelLogistikDanDLH());

        add(tabbedPane);
        refreshSemuaTampilan();
    }

    private JPanel buatPanelNasabahDanAntrean() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel kiri = new JPanel(new BorderLayout(5, 5));
        kiri.setBorder(BorderFactory.createTitledBorder("Data Nasabah (Binary Search Tree)"));

        JPanel formNasabah = new JPanel(new GridLayout(3, 2, 5, 5));
        JTextField txtNoRek = new JTextField();
        JTextField txtNama = new JTextField();
        JButton btnDaftar = new JButton("Daftar Nasabah");
        JButton btnCari = new JButton("Cari No. Rek (BST)");

        formNasabah.add(new JLabel("No. Rekening (Angka):"));
        formNasabah.add(txtNoRek);
        formNasabah.add(new JLabel("Nama Nasabah:"));
        formNasabah.add(txtNama);
        formNasabah.add(btnDaftar);
        formNasabah.add(btnCari);

        modelTabelNasabah = new DefaultTableModel(new String[]{"No. Rek", "Nama", "Saldo (Rp)", "Poin"}, 0);
        kiri.add(formNasabah, BorderLayout.NORTH);
        kiri.add(new JScrollPane(new JTable(modelTabelNasabah)), BorderLayout.CENTER);

        JPanel kanan = new JPanel(new BorderLayout(5, 5));
        kanan.setBorder(BorderFactory.createTitledBorder("Antrean Penimbangan (Queue - FIFO)"));

        JPanel formAntrean = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtRekAntre = new JTextField(10);
        JButton btnMasukAntrean = new JButton("Masuk Antrean");
        formAntrean.add(new JLabel("No. Rek:"));
        formAntrean.add(txtRekAntre);
        formAntrean.add(btnMasukAntrean);

        modelTabelAntrean = new DefaultTableModel(new String[]{"Urutan", "No. Rek", "Nama Nasabah"}, 0);
        kanan.add(formAntrean, BorderLayout.NORTH);
        kanan.add(new JScrollPane(new JTable(modelTabelAntrean)), BorderLayout.CENTER);

        btnDaftar.addActionListener(e -> {
            try {
                int rek = Integer.parseInt(txtNoRek.getText().trim());
                String nama = txtNama.getText().trim();
                if (nama.isEmpty()) throw new Exception("Nama wajib diisi!");
                if (bstNasabah.search(rek) != null) {
                    JOptionPane.showMessageDialog(this, "Nomor rekening sudah terdaftar!");
                    return;
                }
                bstNasabah.insert(new Nasabah(rek, nama));
                txtNoRek.setText("");
                txtNama.setText("");
                refreshSemuaTampilan();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Input tidak valid: " + ex.getMessage());
            }
        });

        btnCari.addActionListener(e -> {
            try {
                int rek = Integer.parseInt(txtNoRek.getText().trim());
                Nasabah hasil = bstNasabah.search(rek);
                JOptionPane.showMessageDialog(this, hasil != null
                        ? "Ditemukan via BST:\n" + hasil
                        : "Nasabah dengan No. Rek " + rek + " tidak ditemukan.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Masukkan nomor rekening berupa angka!");
            }
        });

        btnMasukAntrean.addActionListener(e -> {
            try {
                int rek = Integer.parseInt(txtRekAntre.getText().trim());
                Nasabah n = bstNasabah.search(rek);
                if (n == null) {
                    JOptionPane.showMessageDialog(this, "No. Rekening tidak ditemukan di BST!");
                    return;
                }
                if (!queueAntrean.enqueue(n)) {
                    JOptionPane.showMessageDialog(this, "Antrean penuh!");
                    return;
                }
                txtRekAntre.setText("");
                refreshSemuaTampilan();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Masukkan angka nomor rekening!");
            }
        });

        panel.add(kiri);
        panel.add(kanan);
        return panel;
    }

    private JPanel buatPanelTransaksiSetoran() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBorder(BorderFactory.createTitledBorder("Loket Penimbangan Sampah"));
        lblNasabahDilayani = new JLabel("Nasabah Aktif: -");
        lblNasabahDilayani.setFont(new Font("SansSerif", Font.BOLD, 14));
        header.add(lblNasabahDilayani);

        JPanel panelInput = new JPanel(new FlowLayout(FlowLayout.LEFT));
        comboJenisSampah = new JComboBox<>();
        JTextField txtBerat = new JTextField(6);
        JButton btnTambahItem = new JButton("+ Tambah ke Keranjang");
        panelInput.add(new JLabel("Jenis Sampah:"));
        panelInput.add(comboJenisSampah);
        panelInput.add(new JLabel("Berat (kg):"));
        panelInput.add(txtBerat);
        panelInput.add(btnTambahItem);

        JPanel topWrapper = new JPanel(new BorderLayout());
        topWrapper.add(header, BorderLayout.NORTH);
        topWrapper.add(panelInput, BorderLayout.SOUTH);

        modelTabelKeranjang = new DefaultTableModel(new String[]{"Jenis Sampah", "Berat (kg)", "Subtotal (Rp)", "Poin"}, 0);

        JPanel footer = new JPanel(new BorderLayout());
        lblTotalRekursif = new JLabel("Total Rekursif -> Berat: 0.0 kg | Nilai: Rp0 | Poin: 0");
        lblTotalRekursif.setFont(new Font("SansSerif", Font.BOLD, 13));

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnResetKeranjang = new JButton("Kosongkan");
        JButton btnSimpanSetoran = new JButton("Selesaikan Setoran");
        JButton btnUndoSetoran = new JButton("Undo Setoran (Stack Pop)");

        tombolPanel.add(btnResetKeranjang);
        tombolPanel.add(btnSimpanSetoran);
        tombolPanel.add(btnUndoSetoran);

        footer.add(lblTotalRekursif, BorderLayout.WEST);
        footer.add(tombolPanel, BorderLayout.EAST);

        btnTambahItem.addActionListener(e -> {
            if (queueAntrean.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Antrean kosong! Masukkan nasabah di Tab 1.");
                return;
            }
            try {
                double berat = Double.parseDouble(txtBerat.getText().trim());
                if (berat <= 0) throw new Exception("Berat harus > 0");
                JenisSampah js = (JenisSampah) comboJenisSampah.getSelectedItem();
                keranjangSaatIni.add(new ItemSetoran(js, berat));
                txtBerat.setText("");
                updateKeranjangDanRekursi();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Masukkan berat valid (contoh: 2.5)");
            }
        });

        btnResetKeranjang.addActionListener(e -> {
            keranjangSaatIni.clear();
            updateKeranjangDanRekursi();
        });

        btnSimpanSetoran.addActionListener(e -> {
            Nasabah aktif = queueAntrean.peek();
            if (aktif == null || keranjangSaatIni.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pastikan ada nasabah aktif dan keranjang tidak kosong!");
                return;
            }
            double totalBerat = KalkulatorRekursif.hitungTotalBerat(keranjangSaatIni, 0);
            double totalRp = KalkulatorRekursif.hitungTotalRupiah(keranjangSaatIni, 0);
            int totalPoin = KalkulatorRekursif.hitungTotalPoin(keranjangSaatIni, 0);

            aktif.tambahSaldoDanPoin(totalRp, totalPoin);
            totalSampahTerkelolaKg += totalBerat;
            stackTransaksi.push(new TransaksiSetoran(aktif.getNoRekening(), aktif.getNama(), totalBerat, totalRp, totalPoin));
            queueAntrean.dequeue();
            keranjangSaatIni.clear();

            JOptionPane.showMessageDialog(this, String.format(
                    "Setoran berhasil!\nNasabah: %s\nBerat: %.2f kg | Saldo +Rp%.0f | Poin +%d",
                    aktif.getNama(), totalBerat, totalRp, totalPoin));
            refreshSemuaTampilan();
        });

        btnUndoSetoran.addActionListener(e -> {
            if (stackTransaksi.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Stack transaksi kosong.");
                return;
            }
            TransaksiSetoran batal = stackTransaksi.pop();
            Nasabah n = bstNasabah.search(batal.getNoRekening());
            if (n != null) {
                n.kurangiSaldoDanPoin(batal.getTotalRupiah(), batal.getTotalPoin());
                totalSampahTerkelolaKg = Math.max(0, totalSampahTerkelolaKg - batal.getTotalBerat());
            }
            JOptionPane.showMessageDialog(this, "UNDO Berhasil: " + batal);
            refreshSemuaTampilan();
        });

        panel.add(topWrapper, BorderLayout.NORTH);
        panel.add(new JScrollPane(new JTable(modelTabelKeranjang)), BorderLayout.CENTER);
        panel.add(footer, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buatPanelKatalogSampah() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.setBorder(BorderFactory.createTitledBorder("Kelola Kategori Sampah (Linked List)"));
        JTextField txtKode = new JTextField(5);
        JTextField txtNama = new JTextField(13);
        JTextField txtHarga = new JTextField(6);
        JTextField txtPoin = new JTextField(4);
        JButton btnTambah = new JButton("Tambah");
        JButton btnHapus = new JButton("Hapus Kode");

        form.add(new JLabel("Kode:")); form.add(txtKode);
        form.add(new JLabel("Nama:")); form.add(txtNama);
        form.add(new JLabel("Harga/kg:")); form.add(txtHarga);
        form.add(new JLabel("Poin/kg:")); form.add(txtPoin);
        form.add(btnTambah);
        form.add(btnHapus);

        modelTabelSampah = new DefaultTableModel(new String[]{"Kode", "Jenis Sampah", "Harga / kg (Rp)", "Poin / kg"}, 0);

        btnTambah.addActionListener(e -> {
            try {
                String kode = txtKode.getText().trim();
                String nama = txtNama.getText().trim();
                double harga = Double.parseDouble(txtHarga.getText().trim());
                int poin = Integer.parseInt(txtPoin.getText().trim());
                if (kode.isEmpty() || nama.isEmpty()) throw new Exception("Isi semua kolom");
                listSampah.insertBelakang(new JenisSampah(kode, nama, harga, poin));
                txtKode.setText(""); txtNama.setText(""); txtHarga.setText(""); txtPoin.setText("");
                refreshSemuaTampilan();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Input jenis sampah tidak valid!");
            }
        });

        btnHapus.addActionListener(e -> {
            String kode = txtKode.getText().trim();
            if (listSampah.hapus(kode)) {
                txtKode.setText("");
                refreshSemuaTampilan();
            } else {
                JOptionPane.showMessageDialog(this, "Kode tidak ditemukan di Linked List.");
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(new JTable(modelTabelSampah)), BorderLayout.CENTER);
        return panel;
    }

    private JPanel buatPanelLogistikDanDLH() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelRotasi = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelRotasi.setBorder(BorderFactory.createTitledBorder("Jadwal Rotasi Armada Angkut (Circular Linked List)"));
        lblArmadaAktif = new JLabel("Armada Bertugas: -");
        lblArmadaAktif.setFont(new Font("SansSerif", Font.BOLD, 13));
        JButton btnPutarJadwal = new JButton("Rotasi ke Armada Berikutnya ->");

        btnPutarJadwal.addActionListener(e -> {
            circularTruk.putarBerikutnya();
            refreshSemuaTampilan();
        });

        panelRotasi.add(lblArmadaAktif);
        panelRotasi.add(btnPutarJadwal);

        JPanel panelGraf = new JPanel(new BorderLayout(5, 5));
        panelGraf.setBorder(BorderFactory.createTitledBorder("Optimasi Rute Pengangkutan TPS ke TPA (Graf Berbobot)"));

        JPanel kontrolRute = new JPanel(new FlowLayout(FlowLayout.LEFT));
        comboAsal = new JComboBox<>();
        comboTujuan = new JComboBox<>();
        JButton btnCariRute = new JButton("Hitung Rute (Dijkstra + BFS/DFS)");
        JTextArea areaHasilRute = new JTextArea(6, 40);
        areaHasilRute.setEditable(false);
        areaHasilRute.setFont(new Font("Monospaced", Font.PLAIN, 12));

        kontrolRute.add(new JLabel("Asal:"));
        kontrolRute.add(comboAsal);
        kontrolRute.add(new JLabel("Tujuan:"));
        kontrolRute.add(comboTujuan);
        kontrolRute.add(btnCariRute);

        btnCariRute.addActionListener(e -> {
            String asal = (String) comboAsal.getSelectedItem();
            String tujuan = (String) comboTujuan.getSelectedItem();
            String hasilDijkstra = grafRute.dijkstra(asal, tujuan);
            String hasilBfs = "BFS: " + grafRute.bfs(asal);
            String hasilDfs = "DFS: " + grafRute.dfs(asal);
            areaHasilRute.setText(hasilDijkstra + "\n\n" + hasilBfs + "\n" + hasilDfs);
        });

        panelGraf.add(kontrolRute, BorderLayout.NORTH);
        panelGraf.add(new JScrollPane(areaHasilRute), BorderLayout.CENTER);

        JPanel panelDLH = new JPanel(new BorderLayout());
        panelDLH.setBorder(BorderFactory.createTitledBorder("Dashboard DLH & Simpan CSV"));
        lblStatistikDLH = new JLabel();
        lblStatistikDLH.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblStatistikDLH.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnSimpanCSV = new JButton("Simpan Data ke CSV");
        btnSimpanCSV.addActionListener(e -> {
            if (DataInitializer.simpanNasabahKeCSV(bstNasabah, csvPath)) {
                JOptionPane.showMessageDialog(this, "Data berhasil disimpan ke " + csvPath);
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan file CSV.");
            }
        });

        panelDLH.add(lblStatistikDLH, BorderLayout.CENTER);
        panelDLH.add(btnSimpanCSV, BorderLayout.EAST);

        panel.add(panelRotasi, BorderLayout.NORTH);
        panel.add(panelGraf, BorderLayout.CENTER);
        panel.add(panelDLH, BorderLayout.SOUTH);
        return panel;
    }

    private void updateKeranjangDanRekursi() {
        modelTabelKeranjang.setRowCount(0);
        for (ItemSetoran item : keranjangSaatIni) {
            double subRp = item.getBeratKg() * item.getJenis().getHargaPerKg();
            int subPoin = (int) Math.round(item.getBeratKg() * item.getJenis().getPoinPerKg());
            modelTabelKeranjang.addRow(new Object[]{
                    item.getJenis().getNama(),
                    item.getBeratKg(),
                    String.format("Rp%.0f", subRp),
                    subPoin
            });
        }
        double totBerat = KalkulatorRekursif.hitungTotalBerat(keranjangSaatIni, 0);
        double totRp = KalkulatorRekursif.hitungTotalRupiah(keranjangSaatIni, 0);
        int totPoin = KalkulatorRekursif.hitungTotalPoin(keranjangSaatIni, 0);

        lblTotalRekursif.setText(String.format("Total Rekursif -> Berat: %.2f kg | Nilai: Rp%.0f | Poin: %d",
                totBerat, totRp, totPoin));
    }

    private void refreshSemuaTampilan() {
        modelTabelNasabah.setRowCount(0);
        for (Nasabah n : bstNasabah.toSortedList()) {
            modelTabelNasabah.addRow(new Object[]{n.getNoRekening(), n.getNama(), String.format("Rp%.0f", n.getSaldo()), n.getTotalPoin()});
        }

        modelTabelAntrean.setRowCount(0);
        int urut = 1;
        for (Nasabah n : queueAntrean.toList()) {
            modelTabelAntrean.addRow(new Object[]{urut++, n.getNoRekening(), n.getNama()});
        }

        Nasabah aktif = queueAntrean.peek();
        lblNasabahDilayani.setText(aktif != null
                ? "Nasabah Aktif: [" + aktif.getNoRekening() + "] " + aktif.getNama()
                : "Nasabah Aktif: - (Masukkan nasabah ke antrean di Tab 1)");

        modelTabelSampah.setRowCount(0);
        comboJenisSampah.removeAllItems();
        for (JenisSampah js : listSampah.toList()) {
            modelTabelSampah.addRow(new Object[]{js.getKode(), js.getNama(), String.format("Rp%.0f", js.getHargaPerKg()), js.getPoinPerKg()});
            comboJenisSampah.addItem(js);
        }

        lblArmadaAktif.setText("Armada Bertugas Saat Ini: " + circularTruk.getCurrent());

        if (comboAsal.getItemCount() == 0) {
            for (String loc : grafRute.getSimpul()) {
                comboAsal.addItem(loc);
                comboTujuan.addItem(loc);
            }
            comboTujuan.setSelectedItem("TPA Regional Banjarbakula");
        }

        double estimasiCO2 = totalSampahTerkelolaKg * 1.5;
        lblStatistikDLH.setText(String.format(
                "Total Sampah Tereduksi: %.2f kg | Estimasi Pengurangan Emisi: %.2f kg CO2e",
                totalSampahTerkelolaKg, estimasiCO2));

        updateKeranjangDanRekursi();
    }

    public static void main(String[] args) {
        NasabahBST bst = new NasabahBST();
        SampahLinkedList list = new SampahLinkedList();
        RotasiArmadaCircularList circ = new RotasiArmadaCircularList();
        GrafRuteAngkut graf = new GrafRuteAngkut();
        DataInitializer.muatDataAwal(bst, list, circ, graf, "data_nasabah.csv");

        SwingUtilities.invokeLater(() -> {
            new BaPaDiSwingGUI(bst, list, circ, new AntreanSetoranQueue(50), new RiwayatTransaksiStack(50), graf, "data_nasabah.csv").setVisible(true);
        });
    }
}
