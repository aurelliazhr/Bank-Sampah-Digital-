package src;

public class Nasabah {
    private int noRekening;
    private String nama;
    private double saldo;
    private int totalPoin;

    public Nasabah(int noRekening, String nama) {
        this.noRekening = noRekening;
        this.nama = nama;
        this.saldo = 0.0;
        this.totalPoin = 0;
    }

    public int getNoRekening() { return noRekening; }
    public String getNama() { return nama; }
    public double getSaldo() { return saldo; }
    public int getTotalPoin() { return totalPoin; }

    public void tambahSaldoDanPoin(double nominal, int poin) {
        this.saldo += nominal;
        this.totalPoin += poin;
    }

    public void kurangiSaldoDanPoin(double nominal, int poin) {
        this.saldo = Math.max(0, this.saldo - nominal);
        this.totalPoin = Math.max(0, this.totalPoin - poin);
    }

    @Override
    public String toString() {
        return String.format("[%d] %s | Saldo: Rp%.0f | Poin: %d", noRekening, nama, saldo, totalPoin);
    }
}
