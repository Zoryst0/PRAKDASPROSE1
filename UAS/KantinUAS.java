import java.util.Locale;

public class KantinUAS {

    // CHECKPOINT 1: F4, F2, F1
    // F4: Banyaknya hari tutup sebuah stan
    static int jumlahHtutup(int[] baris) {
        int jumlah = 0;
        for (int nilai : baris) {
            if (nilai == -1) {
                jumlah++;
            }
        }
        return jumlah;
    }

    // F2: Total porsi seluruh stan pada satu hari
    static int TotalH(int[][] data, int hari) {
        int total = 0;
        for (int[] baris : data) {
            if (baris[hari] != -1) {
                total += baris[hari];
            }
        }
        return total;
    }

    // F1: Rata-rata penjualan satu stan pada hari buka
    static double avgStan(int[][] data, int stan) {
        int total = 0;
        int hariBuka = 0;
        for (int penjualan : data[stan]) {
            if (penjualan != -1) {
                total += penjualan;
                hariBuka++;
            }
        }
        return hariBuka == 0 ? 0 : (double) total / hariBuka;
    }

    // CHECKPOINT 2: F3, F5, main
    // F3: Indeks elemen terbesar sebuah array 1D, sesuai aturan seri pada narasi
    static int cariIndeksMaks(int[] a) {
        int indeksMaks = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[indeksMaks]) {
                indeksMaks = i;
            }
        }
        return indeksMaks;
    }

    // F5: Status dari Stan (Unggul, Aman, atau perlu Pembinaan)
    static String statusStan(double rata, int target, int hariTutup) {
        if (rata >= target && hariTutup <= 1) {
            return "Unggul";
        }
        if (rata < target * 0.75 || hariTutup > 2) {
            return "Perlu Pembinaan";
        }
        return "Aman";
    }

    // main: callback fungsi dan mencetak output
    public static void main(String[] args) {
        String[] namaStan = {
            "Soto", "Bakso", "Nasi Goreng", "Mie Ayam", "Gado-gado"
        };
        String[] namaHari = {
            "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"
        };
        int[] target = {40, 35, 50, 30, 25};
        int[][] penjualan = {
            {42, 38, -1, 45, 40, 41},
            {30, 33, 36, -1, -1, 35},
            {55, 48, 52, 50, 49, 51},
            {20, 22, 18, 25, -1, 21},
            {-1, 26, 24, 25, 27, -1}
        };
        
        System.out.println("~~~ Rekap Per Stan ~~~");
        for (int i = 0; i < namaStan.length; i++) {
            double rata = avgStan(penjualan, i);
            int hariTutup = jumlahHtutup(penjualan[i]);
            String status = statusStan(rata, target[i], hariTutup);
            System.out.printf(
                Locale.US,
                "%s || rata=%.2f tutup=%d status=%s%n",
                namaStan[i], rata, hariTutup, status
            );
        }

        int[] totalPerHari = new int[namaHari.length];
        for (int hari = 0; hari < namaHari.length; hari++) {
            totalPerHari[hari] = TotalH(penjualan, hari);
        }

        System.out.println("\n=== TOTAL PER HARI ===");
        for (int hari = 0; hari < namaHari.length; hari++) {
            System.out.println(namaHari[hari] + " " + totalPerHari[hari]);
        }

        int hariTertinggi = cariIndeksMaks(totalPerHari);
        System.out.println(
            "Hari tertinggi: " + namaHari[hariTertinggi]
            + " (" + totalPerHari[hariTertinggi] + " porsi)"
        );
    }
}