import java.util.Scanner;

public class UAStest {

    static String CekKelulusan (double avg){
        return (avg >= 67) ? "Lulus" : "Tidak Lulus";
    }

    static int Niltotrekursif(int[] nilai, int indeks){
        if (indeks >= nilai.length){
            return 0;
        }
        return nilai[indeks] + Niltotrekursif(nilai, indeks + 1);
    }

    public static void main(String[] args){
        Scanner input = new Scanner (System.in);

        System.out.println("Masukan Jumlah Mahasiswa:   ");
        int JumMhs = input.nextInt();
        input.nextLine();

        if (JumMhs <= 0) {
            System.out.println("Jumlah mahasiswa harus lebih dari 0.");
            input.close();
            return;
        }

        String[] komponen = {"Tugas", "Kuis1", "Kuis2", "UTS", "UAS"};
        String[] mahasiswa = new String[JumMhs];
        int[][] nilai = new int[JumMhs][komponen.length];

        for (int i = 0; i < JumMhs; i++){
            System.out.println("\n ---   Data Mahasiswa Ke-" + (i + 1) + "   ---");
            System.out.println("Nama Mahasiswa:   ");
            mahasiswa[i] = input.nextLine();

            for (int j = 0; j < komponen.length; j++){
                System.out.println("Nilai  " + komponen[j] + ":  ");
                nilai[i][j] = input.nextInt();
            }
            input.nextLine();
        }
        System.out.println("\n === Hasil Rekap Nilai ===");
        for (int i = 0; i < JumMhs; i++){
            int total = Niltotrekursif(nilai [i], 0);
            double avg = (double) total / nilai[i].length;
            String status = CekKelulusan(avg);

            System.out.println("Nama:  " + mahasiswa[i] + "  |  Total:  " + total + "  |  Rata-rata:  " + String.format("%.2f", avg) + "  |  Status:  " + status);
        }
        input.close();
    }  
}