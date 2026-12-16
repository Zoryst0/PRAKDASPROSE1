import java.util.Scanner;

public class Percobaan2Rekursif13exp {

    // Base Case: y == 0 -> 1 | Recursion Call: x * hitungPangkat(x, y - 1)
    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x, y - 1));
        }
    }

    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil = hasil * x;
        }
        return hasil;
    }

    // Mencetak deret perhitungan, mis. 2x2x2x2x2x1
    static String deretPangkat(int x, int y) {
        if (y == 0) {
            return "1";
        } else {
            return x + "x" + deretPangkat(x, y - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bilangan, pangkat;

        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();

        System.out.println("Rekursif : " + hitungPangkat(bilangan, pangkat));
        System.out.println("Deret    : " + deretPangkat(bilangan, pangkat) + " = " + hitungPangkat(bilangan, pangkat));
        System.out.println("Iteratif : " + hitungPangkatIteratif(bilangan, pangkat));

        System.out.println("\n--- Pertanyaan 2 ---");
        System.out.println("hitungPangkat(5,0) = " + hitungPangkat(5, 0));
        System.out.println("hitungPangkat(0,5) = " + hitungPangkat(0, 5));
        sc.close();
    }
}
