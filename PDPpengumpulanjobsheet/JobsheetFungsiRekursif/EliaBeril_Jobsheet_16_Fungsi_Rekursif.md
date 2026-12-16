# Jobsheet 16 — Fungsi Rekursif

**Nama:** Elia Beril  **NIM:** 264107020027  **No. Presensi:** 13
**Mata kuliah:** Dasar Pemrograman 2026 — Politeknik Negeri Malang

Kode lengkap: [Percobaan 1](Jobsheet16rekursif/experiment/Percobaan1Rekursif13exp.java) · [Percobaan 2](Jobsheet16rekursif/experiment/Percobaan2Rekursif13exp.java) · [Percobaan 3](Jobsheet16rekursif/experiment/Percobaan3Rekursif13exp.java) · [Tugas 1](Jobsheet16rekursif/assignment/Tugas1Rekursif13assign.java) · [Tugas 2](Jobsheet16rekursif/assignment/Tugas2Rekursif13assign.java)

> Catatan: judul PDF tertulis "Jobsheet 14", tetapi file dan pertemuannya Pertemuan 16.

---

## Percobaan 1 — Faktorial Rekursif dan Iteratif

**Pertanyaan 1.** Fungsi rekursif adalah fungsi yang memanggil dirinya sendiri untuk menyelesaikan masalah dengan memecahnya menjadi submasalah yang lebih kecil dan serupa.

| Bagian | Kode | Kegunaan |
|---|---|---|
| Base Case | `if (n == 0) { return 1; }` | Kondisi berhenti. Tanpanya fungsi memanggil dirinya terus-menerus. Juga menjadi nilai awal yang dipakai fase substitusi. |
| Recursion Call | `return n * faktorialRekursif(n - 1);` | Memecah masalah menjadi submasalah lebih kecil (n menjadi n-1) yang bergerak mendekati base case. |

**Pertanyaan 2.** Hasil eksekusi:

| n | Rekursif | Iteratif |
|---|---|---|
| 0 | 1 | 1 |
| 1 | 1 | 1 |
| 5 | 120 | 120 |

Hasilnya sama. Perbedaannya ada di alur eksekusi:
- **Rekursif**: fungsi memanggil dirinya sampai base case (n=0), lalu hasil dikembalikan bertahap ke pemanggil. Setiap pemanggilan menyimpan satu *stack frame* di memori.
- **Iteratif**: satu fungsi dengan perulangan `for` dari n turun ke 1 dan variabel `faktor` diperbarui di tempat. Tidak ada pemanggilan berulang sehingga memori lebih hemat.

**Pertanyaan 3.** Trace `faktorialRekursif(4)`:

*Fase ekspansi* (pemanggilan turun sampai base case):
```
faktorialRekursif(4) = 4 * faktorialRekursif(3)
faktorialRekursif(3) = 3 * faktorialRekursif(2)
faktorialRekursif(2) = 2 * faktorialRekursif(1)
faktorialRekursif(1) = 1 * faktorialRekursif(0)
faktorialRekursif(0) = 1          <- Base Case
```
*Fase substitusi* (nilai dikembalikan naik):
```
faktorialRekursif(1) = 1 * 1  = 1
faktorialRekursif(2) = 2 * 1  = 2
faktorialRekursif(3) = 3 * 2  = 6
faktorialRekursif(4) = 4 * 6  = 24
```
Hasil program: **24** (sesuai trace).

**Pertanyaan 4.** Jika Recursion Call diubah menjadi `faktorialRekursif(n + 1)`, nilai n bergerak 5, 6, 7, ... menjauhi base case `n == 0`, sehingga kondisi berhenti tidak pernah tercapai. Setiap pemanggilan menambah satu frame ke *call stack* sampai kapasitasnya habis dan Java melempar **`StackOverflowError`**.

Perbaikan: kembalikan menjadi `n * faktorialRekursif(n - 1)` supaya n menurun menuju 0. Setelah diperbaiki hasil n = 5 adalah 120.

---

## Percobaan 2 — Perpangkatan Rekursif

```java
static int hitungPangkat(int x, int y) {
    if (y == 0) return 1;                    // Base Case
    else return x * hitungPangkat(x, y - 1); // Recursion Call
}
```

**Pertanyaan 1.** Pemanggilan berhenti ketika `y == 0` (Base Case), yang mengembalikan 1. Recursion Call-nya `x * hitungPangkat(x, y - 1)`: pangkat dikurangi satu setiap kali sehingga pasti mencapai 0.

**Pertanyaan 2.**

| Pemanggilan | Prediksi | Hasil program | Penjelasan |
|---|---|---|---|
| `hitungPangkat(5,0)` | 1 | 1 | y = 0 langsung base case. Bilangan apa pun pangkat 0 bernilai 1. |
| `hitungPangkat(0,5)` | 0 | 0 | 0 * 0 * 0 * 0 * 0 * 1 = 0. |

**Pertanyaan 3.** Fungsi `deretPangkat(x, y)` juga rekursif dan mencetak deret. Contoh input 2 dan 5:
```
Rekursif : 32
Deret    : 2x2x2x2x2x1 = 32
Iteratif : 32
```

**Pertanyaan 4.** `hitungPangkatIteratif()` memakai `for` dengan `hasil *= x` sebanyak y kali. Untuk input yang sama (2, 5) hasilnya 32, sama dengan versi rekursif.

---

## Percobaan 3 — Saldo Investasi Rekursif

```java
static double hitungLaba(double saldo, int tahun) {
    if (tahun == 0) return saldo;                    // Base Case
    else return 1.11 * hitungLaba(saldo, tahun - 1); // Recursion Call
}
```

**Pertanyaan 1.**
- **Base Case** `tahun == 0`: belum ada tahun investasi yang dihitung, jadi saldo sama dengan saldo awal. Ini menghentikan rekursi.
- **Recursion Call** `1.11 * hitungLaba(saldo, tahun - 1)`: saldo tahun ke-n adalah 1,11 kali saldo tahun sebelumnya (laba 11% per tahun, bunga majemuk).

**Pertanyaan 2.** Trace `hitungLaba(100000, 3)`:

*Ekspansi:*
```
hitungLaba(100000,3) = 1.11 * hitungLaba(100000,2)
hitungLaba(100000,2) = 1.11 * hitungLaba(100000,1)
hitungLaba(100000,1) = 1.11 * hitungLaba(100000,0)
hitungLaba(100000,0) = 100000      <- Base Case
```
*Substitusi:*
```
hitungLaba(100000,1) = 1.11 * 100000    = 111000
hitungLaba(100000,2) = 1.11 * 111000    = 123210
hitungLaba(100000,3) = 1.11 * 123210    = 136763,1
```
Output program: `136763.10000000003` (selisih di belakang koma berasal dari representasi `double`). Nilai sebenarnya Rp136.763,10.

**Pertanyaan 3.**
- `hitungLaba(100000,0)` = **100000.0**, langsung base case.
- `hitungLaba(100000,1)` = **111000.0** (1,11 × 100000). Output program `111000.00000000001`, kembali karena pembulatan `double`.

**Pertanyaan 4.** Fungsi dimodifikasi menjadi `hitungLaba(double saldo, int tahun, double persen)` dengan recursion call `(1 + persen / 100) * hitungLaba(saldo, tahun - 1, persen)`.

| Saldo awal | Laba | Lama | Saldo akhir |
|---|---|---|---|
| Rp100.000 | 5% | 3 tahun | Rp115.762,50 |
| Rp100.000 | 10% | 3 tahun | Rp133.100,00 |

Dengan laba 10% selisihnya Rp17.337,50 lebih tinggi karena bunga majemuk: laba tahun berikutnya dihitung dari saldo yang sudah bertambah.

---

## Tugas

### Tugas 1 — Jumlah N bilangan (absen 13 = ganjil)

Karena nomor presensi 13 ganjil, yang dihitung adalah penjumlahan N bilangan ganjil pertama.

```java
static int jumlahGanjilRekursif(int n) {
    if (n == 0) return 0;                                    // Base Case
    else return (2 * n - 1) + jumlahGanjilRekursif(n - 1);   // Recursion Call
}
static int jumlahGanjilIteratif(int n) {
    int total = 0;
    for (int i = 1; i <= n; i++) total += 2 * i - 1;
    return total;
}
```

Hasil untuk N = 5:
```
Masukkan N: 5

Rekursif:
1 + 3 + 5 + 7 + 9 = 25

Iteratif:
1 + 3 + 5 + 7 + 9 = 25

Perbandingan: hasil kedua fungsi SAMA
```

### Tugas 2 — Diskon bertingkat 10%

```java
static double hitungDiskon(double harga, int tahap) {
    if (tahap == 0) return harga;                                  // Base Case
    double hargaSekarang = 0.9 * hitungDiskon(harga, tahap - 1);   // Recursion Call
    System.out.println("Harga setelah diskon tahap " + tahap + ": " + rupiah(hargaSekarang));
    return hargaSekarang;
}
```
Pencetakan dilakukan setelah rekursi kembali (fase substitusi), sehingga tahap tercetak berurutan 1, 2, 3.

Hasil:
```
Masukkan harga awal: 100000
Masukkan jumlah tahapan diskon: 3

Harga setelah diskon tahap 1: Rp90000,00
Harga setelah diskon tahap 2: Rp81000,00
Harga setelah diskon tahap 3: Rp72900,00

Harga akhir: Rp72900,00
```
