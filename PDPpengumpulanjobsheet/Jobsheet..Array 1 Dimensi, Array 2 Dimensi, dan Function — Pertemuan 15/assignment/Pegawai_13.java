import java.util.Scanner;

public class Pegawai_13 {

    public static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = jamKerja[0];
        for (int jam : jamKerja) {
            if (jam > terbanyak) {
                terbanyak = jam;
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];
        int[] totalPerHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                int jam;
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jam = sc.nextInt();
                while (jam < 0 || jam > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jam = sc.nextInt();
                }
                jamKerja[i][j] = jam;
                totalJam += jam;
                totalPerHari[j] += jam;
            }
            sc.nextLine();

            System.out.println("Hasil " + nama[i] + ": total " + totalJam
                    + ", terbanyak " + cariJamTerbanyak(jamKerja[i])
                    + ", " + tentukanStatusLembur(totalJam));
        }

        System.out.println("\n=== Total jam kerja seluruh pegawai per hari ===");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari[j]);
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: hari " + (hariTertinggi + 1)
                + " (" + totalPerHari[hariTertinggi] + " jam)");
        sc.close();
    }
}
