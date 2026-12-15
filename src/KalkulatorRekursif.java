
package src;

import java.util.List;

public class KalkulatorRekursif {

    public static double hitungTotalBerat(List<ItemSetoran> items, int index) {
        if (items == null || index >= items.size()) {
            return 0.0;
        }

        return items.get(index).getBeratKg()
                + hitungTotalBerat(items, index + 1);
    }

    public static int hitungTotalPoin(List<ItemSetoran> items, int index) {
        if (items == null || index >= items.size()) {
            return 0;
        }

        ItemSetoran item = items.get(index);

        int poinItem = (int) Math.round(
            item.getBeratKg() * item.getJenis().getPoinPerKg()
        );

        return poinItem + hitungTotalPoin(items, index + 1);
    }

    public static double hitungTotalRupiah(List<ItemSetoran> items, int index) {
        if (items == null || index >= items.size()) {
            return 0.0;
        }

        ItemSetoran item = items.get(index);

        double subtotal = item.getBeratKg()
                * item.getJenis().getHargaPerKg();

        return subtotal + hitungTotalRupiah(items, index + 1);
    }
}