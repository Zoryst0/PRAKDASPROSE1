import java.util.Scanner;

public class Percobaan3Rekursif13exp {

    // Base Case: tahun == 0 -> saldo | Recursion Call: 1.11 * hitungLaba(saldo, tahun - 1)
    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }

    // Pertanyaan 4: persentase laba menjadi parameter tambahan
    static double hitungLaba(double saldo, int tahun, double persen) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return ((1 + persen / 100) * hitungLaba(saldo, tahun - 1, persen));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        int tahun;

        System.out.print("Jumlah saldo awal : ");
        saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun) : ");
        tahun = sc.nextInt();

        System.out.print("Jumlah saldo setelah " + tahun + " tahun : ");
        System.out.println(hitungLaba(saldoAwal, tahun));

        System.out.println("\n--- Pertanyaan 2 & 3 ---");
        System.out.println("hitungLaba(100000,3) = " + hitungLaba(100000, 3));
        System.out.println("hitungLaba(100000,0) = " + hitungLaba(100000, 0));
        System.out.println("hitungLaba(100000,1) = " + hitungLaba(100000, 1));

        System.out.println("\n--- Pertanyaan 4 (saldo Rp100.000, 3 tahun) ---");
        System.out.println("Laba  5% : " + hitungLaba(100000, 3, 5));
        System.out.println("Laba 10% : " + hitungLaba(100000, 3, 10));
        sc.close();
    }
}
