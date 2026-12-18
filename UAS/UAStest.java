import java.util.Scanner;

public class UAStest {

    static String CekKelulusan (double avg){
        return (avg >= 68) ? "Lulus" : "Tidak Lulus";
    }

    static int Niltotrekursif(int[] nilai, int indeks){
        if (indeks >= nilai.length){
            return 0;
        }
        return nilai[indeks] + Niltotrekursif(nilai, indeks + 1);
    }

    public static void main(String[] args){
        Scanner input = new Scanner (System.in);

        System.out.print("Masukan Jumlah Mahasiswa: ");
        int JumMhs = input.nextInt();
        input.nextLine();

        if (JumMhs <= 0) {
            System.out.println("Jumlah mahasiswa harus lebih dari 0.");
            input.close();
            return;
        }

        final int JUMLAH_KOMPONEN = 5;
        String[] mahasiswa = new String[JumMhs];
        String[][] komponen = new String[JumMhs][JUMLAH_KOMPONEN];
        int[][] nilai = new int[JumMhs][JUMLAH_KOMPONEN];

        for (int i = 0; i < JumMhs; i++){
            System.out.println("\n--- Data Mahasiswa Ke-" + (i + 1) + " ---");
            System.out.print("Nama Mahasiswa: ");
            mahasiswa[i] = input.nextLine();

            for (int j = 0; j < JUMLAH_KOMPONEN; j++){
                System.out.print("Nama Komponen Ke-" + (j + 1) + ": ");
                komponen[i][j] = input.nextLine();

                System.out.print("Nilai " + komponen[i][j] + ": ");
                nilai[i][j] = input.nextInt();
                input.nextLine();
            }
        }
        System.out.println("\n=== Hasil Rekap Nilai ===");
        for (int i = 0; i < JumMhs; i++){
            int total = Niltotrekursif(nilai[i], 0);
            double avg = (double) total / nilai[i].length;
            String status = CekKelulusan(avg);

            System.out.println("Nama: " + mahasiswa[i] + " | Total: " + total + " | Rata-rata: " + String.format("%.2f", avg) + " | Status: " + status);
        }
        input.close();
    }  
}