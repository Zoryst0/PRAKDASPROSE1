import java.util.Scanner;

public class kantinUASsem1 {
     // F4: Banyaknya hari tutup sebuah stan
    static int hitungHariTutup(int[] baris) {
        // TODO
        return 0;
    }

    // F2: Total porsi seluruh stan pada satu hari
    static int totalHari(int[][] data, int hari) {
        // TODO
        return 0;
    }

    // F1: Rata-rata penjualan satu stan pada hari buka
    static double rataRataStan(int[][] data, int stan) {
        // TODO
        return 0;
    }

    // F3: Indeks elemen terbesar sebuah array 1D, sesuai aturan seri pada narasi
    static int cariIndeksMaks(int[] a) {
        // TODO
        return 0;
    }

    // F5: Status UNGGUL, AMAN, atau PERLU PEMBINAAN
    static String statusStan(double rata, int target, int hariTutup) {
        // TODO
        return "";
    }

    public static void main(String[] args) {
        String[] namaStan = {"Soto", "Bakso", "Nasi Goreng", "Mie Ayam", "Gado-gado"};
        String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[] target = {40, 35, 50, 30, 25};
        int[][] penjualan = {                 // [baris][kolom]
            {42, 38, -1, 45, 40, 41},
            {30, 33, 36, -1, -1, 35},
            {55, 48, 52, 50, 49, 51},
            {20, 22, 18, 25, -1, 21},
            {-1, 26, 24, 25, 27, -1}
        };   
    }
}