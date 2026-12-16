public class Percobaan1Rekursif13exp {

    // Base Case: n == 0 -> 1 | Recursion Call: n * faktorialRekursif(n - 1)
    static int faktorialRekursif(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * faktorialRekursif(n - 1));
        }
    }

    static int faktorialIteratif(int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }

    // Versi SALAH (Pertanyaan 4): recursion call n + 1 -> tidak pernah mencapai n == 0
    static int faktorialRekursifSalah(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * faktorialRekursifSalah(n + 1));
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Langkah 4-5: pemanggilan n = 5 ===");
        System.out.println(faktorialRekursif(5));
        System.out.println(faktorialIteratif(5));

        System.out.println("\n=== Pertanyaan 2: n = 0, 1, 5 ===");
        int[] uji = {0, 1, 5};
        for (int n : uji) {
            System.out.println("n = " + n + " | Rekursif = " + faktorialRekursif(n)
                    + " | Iteratif = " + faktorialIteratif(n));
        }

        System.out.println("\n=== Pertanyaan 3: faktorialRekursif(4) ===");
        System.out.println(faktorialRekursif(4));

        System.out.println("\n=== Pertanyaan 4: recursion call n + 1 (SALAH) ===");
        try {
            System.out.println(faktorialRekursifSalah(5));
        } catch (StackOverflowError e) {
            System.out.println("Terjadi StackOverflowError!");
        }
        System.out.println("Setelah diperbaiki (n - 1): " + faktorialRekursif(5));
    }
}
