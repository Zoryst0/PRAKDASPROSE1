# Jobsheet Latihan (Pertemuan 15) — Array 1D, Array 2D, dan Function

**Nama:** Elia Beril  **NIM:** 264107020027  **No. Presensi:** 13
**Mata kuliah:** Dasar Pemrograman 2026 — Politeknik Negeri Malang

Kode lengkap: [Internet13](Jobsheet15latihan/assignment/Internet13.java) · [Pegawai_13](Jobsheet15latihan/assignment/Pegawai_13.java) · [NilaiMhs13](Jobsheet15latihan/assignment/NilaiMhs13.java)

---

## Tugas 1 — Evaluasi Kecepatan Internet (`Internet13.java`)

- Array 1 dimensi `double[5]` karena data satu pelanggan dengan 5 uji berurutan.
- `hitungRataRata(double[] hasilUji, int jumlahGagal)` menjumlahkan semua nilai (uji gagal bernilai 0 sehingga tidak mengubah total), lalu membagi dengan `jumlahBerhasil = panjang array - jumlahGagal`. Jika semua gagal, mengembalikan 0 (mencegah pembagian dengan nol).
- `tentukanStatus(double rataRata)` mengembalikan `LAYAK` bila rata-rata ≥ 20, selain itu `TIDAK LAYAK`.

Uji dengan data contoh (25, 0, 30, 20, 0):
```
Jumlah uji gagal   : 2
Rata-rata berhasil : 25.0 Mbps
Status             : LAYAK
```
Sesuai contoh soal: (25+30+20)/3 = 25,0 sehingga LAYAK.

## Tugas 2 — Rekap Jam Kerja Pegawai (`Pegawai_13.java`)

- Array 2 dimensi `int[jumlahPegawai][5]` untuk jam kerja (baris = pegawai, kolom = hari), plus `String[] nama` untuk nama pegawai.
- Validasi jam 0–12 memakai `while`: bila tidak valid tampil "Jam tidak valid, ulangi!" dan hari yang sama diminta ulang.
- `cariJamTerbanyak(int[] jamKerja)` mengembalikan nilai maksimum satu pegawai; `tentukanStatusLembur(int totalJam)` mengembalikan `LEMBUR` bila total > 40.
- Total per hari dijumlahkan ke `totalPerHari[5]` selama input, lalu hari tertinggi dicari dengan membandingkan elemen array.

Uji dengan data contoh (Sari: 8 9 10 8 9, Joko: 7 8 8 6 8, plus satu input tidak valid 15):
```
Hasil Sari: total 44, terbanyak 10, LEMBUR
Jam tidak valid, ulangi!
Hasil Joko: total 37, terbanyak 8, TIDAK LEMBUR

Hari 1: 15
Hari 2: 17
Hari 3: 18
Hari 4: 14
Hari 5: 17
Hari dengan total jam kerja tertinggi: hari 3 (18 jam)
```
Sesuai contoh soal.

## Tugas 3 — Rekap Nilai Mahasiswa (`NilaiMhs13.java`)

- Jumlah mahasiswa tidak tentu sehingga memakai `do-while` yang bertanya "Tambah mahasiswa? (y/t):".
- Fungsi bantu `bacaNilai` membaca nilai dan mengulang selama di luar 0–100.
- `hitungNilaiAkhir(kuis, uts, uas, rataTugas)` = 35% Kuis + 15% UTS + 30% UAS + 20% rata-rata Tugas. `tentukanStatus(na)` mengembalikan `LULUS` bila NA > 50.
- Di akhir ditampilkan jumlah mahasiswa, lulus, dan tidak lulus.

Contoh uji (Budi: semua nilai 80 kecuali UTS 70 dan UAS 90, Ani: nilai rendah, dengan satu input tidak valid 150):
```
Nilai Akhir Budi = 81.50 -> LULUS
Nilai tidak valid (harus 0-100), ulangi!
Nilai Akhir Ani = 31.50 -> TIDAK LULUS

=== Rekap ===
Jumlah mahasiswa : 2
Jumlah lulus     : 1
Jumlah tidak lulus: 1
```
