package src;

public class JenisSampah {
    private String kode;
    private String nama;
    private double hargaPerKg;
    private int poinPerKg;

    public JenisSampah(String kode, String nama, double hargaPerKg, int poinPerKg) {
        this.kode = kode;
        this.nama = nama;
        this.hargaPerKg = hargaPerKg;
        this.poinPerKg = poinPerKg;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public double getHargaPerKg() {
        return hargaPerKg;
    }

    public int getPoinPerKg() {
        return poinPerKg;
    }

    @Override
    public String toString() {
        return String.format(
            "[%s] %s (Rp%.0f/kg | %d poin/kg)",
            kode, nama, hargaPerKg, poinPerKg
        );
    }
}