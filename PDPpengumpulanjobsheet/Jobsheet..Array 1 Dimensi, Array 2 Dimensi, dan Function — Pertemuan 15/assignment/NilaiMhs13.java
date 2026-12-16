import java.util.Scanner;

public class NilaiMhs13 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    // Membaca nilai 0-100 dan mengulang jika tidak valid
    public static double bacaNilai(Scanner sc, String label) {
        double nilai;
        System.out.print(label + ": ");
        nilai = sc.nextDouble();
        while (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid (harus 0-100), ulangi!");
            System.out.print(label + ": ");
            nilai = sc.nextDouble();
        }
        return nilai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        String lagi;

        do {
            System.out.print("\nNama: ");
            String nama = sc.next();
            sc.nextLine();

            double kuis = bacaNilai(sc, "Nilai Kuis");
            double uts = bacaNilai(sc, "Nilai UTS");
            double uas = bacaNilai(sc, "Nilai UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += bacaNilai(sc, "Nilai Tugas " + i);
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.printf("Nilai Akhir %s = %.2f -> %s%n", nama, na, status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.next();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("\n=== Rekap ===");
        System.out.println("Jumlah mahasiswa : " + jumlahMhs);
        System.out.println("Jumlah lulus     : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
        sc.close();
    }
}
