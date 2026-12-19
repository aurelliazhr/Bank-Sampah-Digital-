package src;

public class TransaksiSetoran {
    private int noRekening;
    private String namaNasabah;
    private double totalBerat;
    private double totalRupiah;
    private int totalPoin;

    public TransaksiSetoran(int noRekening, String namaNasabah, double totalBerat, double totalRupiah, int totalPoin) {
        this.noRekening = noRekening;
        this.namaNasabah = namaNasabah;
        this.totalBerat = totalBerat;
        this.totalRupiah = totalRupiah;
        this.totalPoin = totalPoin;
    }

    public int getNoRekening() { return noRekening; }
    public String getNamaNasabah() { return namaNasabah; }
    public double getTotalBerat() { return totalBerat; }
    public double getTotalRupiah() { return totalRupiah; }
    public int getTotalPoin() { return totalPoin; }

    @Override
    public String toString() {
        return String.format("Rek %d (%s) | %.2f kg | Rp%.0f | %d poin",
                noRekening, namaNasabah, totalBerat, totalRupiah, totalPoin);
    }
}
