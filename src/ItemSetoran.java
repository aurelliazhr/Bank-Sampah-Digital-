package src;

public class ItemSetoran {
    private JenisSampah jenis;
    private double beratKg;

    public ItemSetoran(JenisSampah jenis, double beratKg) {
        this.jenis = jenis;
        this.beratKg = beratKg;
    }

    public JenisSampah getJenis() {
        return jenis;
    }

    public double getBeratKg() {
        return beratKg;
    }
}