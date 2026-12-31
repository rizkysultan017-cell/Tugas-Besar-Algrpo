# Tugas Besar Algoritma dan Pemrograman (ALPRO B) — Kelompok 11

**Implementasi dan Analisis Perbandingan Algoritma Sorting dan Searching pada Studi Kasus Reservasi Hotel**

Repository ini berisi kode sumber Java (7 kelas modular), dataset hasil eksperimen (CSV), grafik perbandingan, dan laporan untuk Tugas Besar Algoritma dan Pemrograman (ALPRO B) Kelompok 11.

---

## Identitas Kelompok

| Keterangan | Isi |
| :--- | :--- |
| **Kelompok / Kelas** | Kelompok 11 / ALPRO B |
| **Anggota** | 1. Bintang Zura Mahendra Sultan Rizky Afka 202510370110247 Muhammad Ammar Davibya  202510370110320   |
| **Studi Kasus** | Kasus 5: Reservasi Hotel (atribut **Total Harga**, Rp200.000 – Rp5.000.000) |
| **Algoritma Sorting** | Selection Sort, Quick Sort (*ascending*) |
| **Algoritma Searching** | Line Rizkyar Search, Fibonacci Search |
| **Video Demo (maks. 5 menit)** | `[ISI: Link Video Demo]` |
| **Laporan PDF** | [`docs/Laporan_TugasBesar_Kelompok11.pdf`](docs/Laporan_TugasBesar_Kelompok11.pdf) |

---

## Struktur Direktori

```text
.
├── docs/
│   └── Laporan_TugasBesar_Kelompok11.pdf
├── results/
│   ├── hasil_sorting.csv
│   ├── hasil_searching.csv
│   └── grafik/
│       ├── 01_waktu_sorting_random.png
│       ├── 02_perbandingan_sorting_random.png
│       ├── 03_waktu_searching_tidak_ditemukan.png
│       ├── 04_perbandingan_searching_tidak_ditemukan.png
│       └── 05_waktu_sorting_asc_desc.png
├── src/
│   ├── DataGenerator.java
│   ├── FibonacciSearch.java
│   ├── LinearSearch.java
│   ├── Main.java
│   ├── QuickSort.java
│   ├── SearchResult.java
│   └── SelectionSort.java
├── .gitignore
└── README.md
```

### Peran Setiap Kelas Java (`src/`)

| File | Baris | Peran |
| :--- | :---: | :--- |
| [`src/Main.java`](src/Main.java) | 272 | Menu interaktif CLI, *JVM warmup*, validasi hasil urut (`isSortedAscending`), benchmark 5× pengulangan, dan ekspor CSV |
| [`src/DataGenerator.java`](src/DataGenerator.java) | 82 | Pembangkit 10.000 data acak (`Random(42L)`), `slice`, `copyAscending`, `copyDescending`, dan ringkasan statistik (bisa dijalankan langsung) |
| [`src/SelectionSort.java`](src/SelectionSort.java) | 22 | Selection Sort *ascending* *in-place* dengan penghitung perbandingan |
| [`src/QuickSort.java`](src/QuickSort.java) | 48 | Quick Sort *ascending* partisi Lomuto (`pivot = arr[high]`) dengan *tail-call elimination* |
| [`src/LinearSearch.java`](src/LinearSearch.java) | 12 | Linear Search sekuensial dari indeks `0` hingga target ditemukan atau array habis |
| [`src/FibonacciSearch.java`](src/FibonacciSearch.java) | 51 | Fibonacci Search iteratif untuk array terurut *ascending* dengan *early exit* di indeks `n - 1` |
| [`src/SearchResult.java`](src/SearchResult.java) | 9 | Kelas penyimpan hasil pencarian (`index` dan `comparisons`) |

---

## Cara Menjalankan Program

Seluruh kelas berada di *default package* dan hanya menggunakan pustaka standar Java (**tanpa dependency eksternal**). Pastikan **JDK** sudah terpasang, lalu jalankan dari root folder repository:

```bash
# 1. Kompilasi seluruh file Java di src/
javac src/*.java

# 2. (Opsional) Demo pembangkitan data & ringkasan min/max saja
java -cp src DataGenerator

# 3. Jalankan program utama
java -cp src Main
```

Pilihan menu pada `Main.java`:
* **`1` — Mode Demo Interaktif:** menampilkan ringkasan dataset utama, menerima jumlah data demo (`1`–`10.000`), mencetak data sebelum/sesudah *sorting* beserta validasi, menampilkan contoh target *Awal*, *Tengah*, *Akhir*, dan *Tidak ditemukan* (`9.999.999`), lalu membandingkan Linear Search dan Fibonacci Search pada target pilihan.
* **`2` — Jalankan Eksperimen Lengkap + Simpan CSV:** menjalankan pemanasan JVM (3 putaran pada 200 data), menguji seluruh 24 skenario *sorting* dan 32 skenario *searching* (masing-masing dirata-ratakan dari 5 pengulangan), lalu menyimpan `hasil_sorting.csv` dan `hasil_searching.csv` (format desimal titik / `Locale.US`).
* **`0` — Keluar.**

> **Catatan path CSV:** saat menu `2` dijalankan dari root repository, file `hasil_sorting.csv` dan `hasil_searching.csv` ditulis ke direktori kerja aktif (root repo). Arsip data yang digunakan laporan tersimpan di folder `results/`.

---

## Studi Kasus & Metode Pengujian

* **Pembangkitan data:** `DataGenerator.java` membangkitkan `10.000` nilai `int` dalam array satu dimensi menggunakan `new Random(42L)` (reproducible; duplikasi diperbolehkan):
  ```java
  data[i] = NILAI_MIN + rand.nextInt(NILAI_MAX - NILAI_MIN + 1); // 200_000 s.d. 5_000_000
  ```
* **Statistik dataset utama:** nilai minimum **Rp200.046**, nilai maksimum **Rp4.999.531**.
* **Ukuran uji:** `100`, `1.000`, `5.000`, dan `10.000` elemen (awalan array utama `data[0]` s.d. `data[n - 1]`).
* **Skenario eksperimen:**
  * **Sorting (24 skenario):** 2 algoritma × 4 ukuran × 3 kondisi (`Random`, `Ascending`, `Descending`). Array dikembalikan ke kondisi awal (`base.clone()`) sebelum setiap pengulangan.
  * **Searching (32 skenario):** 2 algoritma × 4 ukuran × 4 posisi target (`Awal` di indeks `0`, `Tengah` di indeks `(n - 1) / 2`, `Akhir` di indeks `n - 1`, dan `Tidak ditemukan` dengan nilai `9.999.999`). Keduanya diuji pada array terurut *ascending* dengan target identik.
* **Pengukuran kinerja:** waktu diukur menggunakan `System.nanoTime()` tanpa menyertakan proses pencetakan/I/O, diawali pemanasan JVM (3 putaran pada 200 data), dan dirata-ratakan dari **5 pengulangan**.

---

## Analisis Kompleksitas (Big-O)

| Algoritma | Best Case | Average Case | Worst Case | Ruang Tambahan |
| :--- | :---: | :---: | :---: | :---: |
| **Selection Sort** | `O(n²)` | `O(n²)` | `O(n²)` | `O(1)` |
| **Quick Sort** | `O(n log n)` | `O(n log n)` | `O(n²)` | `O(log n)`* |
| **Linear Search** | `O(1)` | `O(n)` | `O(n)` | `O(1)` |
| **Fibonacci Search** | `O(1)` | `O(log n)` | `O(log n)` | `O(1)` |

*\*Implementasi `QuickSort.java` menggunakan **tail-call elimination** (rekursi hanya pada partisi lebih kecil, partisi lebih besar diproses dengan loop `while`), sehingga kedalaman tumpukan rekursi paling buruk tetap `O(log n)` bahkan pada data terurut/terbalik.*

---

## Ringkasan Hasil Eksperimen

### Sorting (`n = 10.000`)

| Algoritma | Kondisi | Rata-rata Waktu (ns) | Perbandingan |
| :--- | :--- | ---: | ---: |
| Selection Sort | Random | 25.933.840,00 | 49.995.000 |
| Quick Sort | Random | 782.760,00 | 154.786 |
| Selection Sort | Ascending | 26.426.680,00 | 49.995.000 |
| Quick Sort | Ascending | 57.404.020,00 | 49.909.677 |
| Selection Sort | Descending | 36.223.700,00 | 49.995.000 |
| Quick Sort | Descending | 44.615.880,00 | 49.944.539 |

* **Data Random:** pada `n = 100`, Quick Sort `2,3×` lebih cepat (`4.060 ns` vs `9.300 ns`). Pada `n = 10.000`, selisihnya melebar menjadi **`33,1×` lebih cepat** (`0,78 ms` vs `25,93 ms`) dengan **`323×` lebih sedikit perbandingan**.
* **Data Terurut (Worst Case Quick Sort):** pada `n = 10.000`, pivot elemen terakhir (`arr[high]`) membuat Quick Sort `73,3×` lebih lambat pada *Ascending* (`57,40 ms`) dan `57,0×` lebih lambat pada *Descending* (`44,62 ms`) dibandingkan data *Random* — sekaligus `2,17×` dan `1,23×` lebih lambat dari Selection Sort. Pada *Ascending*, syarat `arr[j] < pivot` hampir selalu benar sehingga `i++` dan pemanggilan `swap(arr, i, j)` dijalankan hampir di setiap iterasi (meski `if (i != j)` di dalam `swap` mencegah penukaran ketika `i == j`).
* **Selection Sort & efek duplikasi:** jumlah perbandingan Selection Sort selalu tepat `n(n - 1) / 2` pada semua kondisi (`4.950`, `499.500`, `12.497.500`, `49.995.000`). Pada Quick Sort *Ascending* dan *Descending* di `n = 10.000`, nilai yang duplikat sedikit menggeser titik partisi sehingga jumlah perbandingannya sedikit di bawah `49.995.000` (selisih `85.323` pada *Ascending* dan `50.461` pada *Descending*).

### Searching (`n = 10.000`)

| Algoritma | Posisi Target | Target (Rp) | Indeks | Rata-rata Waktu (ns) | Perbandingan |
| :--- | :--- | ---: | :---: | ---: | ---: |
| Linear Search | Awal | 200.046 | 0 | 280,00 | 1 |
| Fibonacci Search | Awal | 200.046 | 0 | 480,00 | 10 |
| Linear Search | Tengah | 2.594.499 | 4.999 | 42.480,00 | 5.000 |
| Fibonacci Search | Tengah | 2.594.499 | 4.999 | 420,00 | 13 |
| Linear Search | Akhir | 4.999.531 | 9.999 | 74.100,00 | 10.000 |
| Fibonacci Search | Akhir | 4.999.531 | 9.999 | 360,00 | 6 |
| Linear Search | Tidak ditemukan | 9.999.999 | -1 | 69.980,00 | 10.000 |
| Fibonacci Search | Tidak ditemukan | 9.999.999 | -1 | 320,00 | 6 |

* **Data besar:** pada `n = 10.000`, Fibonacci Search **`101,1×`** lebih cepat (Tengah), **`205,8×`** lebih cepat (Akhir), dan **`218,7×`** lebih cepat (Tidak ditemukan).
* **Target awal & data kecil:** Linear Search mencapai *best case* (`1` perbandingan, `280 ns` vs `480 ns` di `n = 10.000`) dan lebih cepat pada `n = 100` (`580–840 ns` vs `1.740–2.920 ns`).
* **Jumlah perbandingan 3 dan 6:** pada skenario *Akhir* dan *Tidak ditemukan*, pola lompatan Fibonacci ditambah *early exit* (`if (i == n - 1)`) langsung menyentuh indeks akhir hanya dalam `3` perbandingan (`n = 100, 1.000, 5.000`) dan `6` perbandingan (`n = 10.000`).

### Kesesuaian Hasil dengan Teori Big-O (`n = 1.000 → 10.000`)

| Metrik Perbandingan | Prediksi Teori | Hasil Eksperimen |
| :--- | :---: | :---: |
| Selection Sort | ~100× (`n²`) | 100,1× |
| Quick Sort (Random) | ~13,3× (`n log n`) | 13,9× |
| Quick Sort (Ascending) | ~100× (`n²`) | 99,9× |
| Linear Search (Tidak ditemukan) | 10× (`n`) | 10,0× |

<details>
<summary><b>Lihat Tabel Lengkap Seluruh Skenario (24 Sorting & 32 Searching)</b></summary>

#### Seluruh Hasil Sorting ([`results/hasil_sorting.csv`](results/hasil_sorting.csv))

| Algoritma | Ukuran (`n`) | Kondisi | Rata-rata Waktu (ns) | Perbandingan |
| :--- | :---: | :---: | ---: | ---: |
| Selection Sort | 100 | Random | 9.300,00 | 4.950 |
| Quick Sort | 100 | Random | 4.060,00 | 677 |
| Selection Sort | 100 | Ascending | 6.200,00 | 4.950 |
| Quick Sort | 100 | Ascending | 12.180,00 | 4.950 |
| Selection Sort | 100 | Descending | 6.420,00 | 4.950 |
| Quick Sort | 100 | Descending | 9.740,00 | 4.950 |
| Selection Sort | 1.000 | Random | 516.380,00 | 499.500 |
| Quick Sort | 1.000 | Random | 50.460,00 | 11.139 |
| Selection Sort | 1.000 | Ascending | 367.900,00 | 499.500 |
| Quick Sort | 1.000 | Ascending | 557.960,00 | 499.500 |
| Selection Sort | 1.000 | Descending | 757.220,00 | 499.500 |
| Quick Sort | 1.000 | Descending | 692.560,00 | 499.500 |
| Selection Sort | 5.000 | Random | 8.680.000,00 | 12.497.500 |
| Quick Sort | 5.000 | Random | 350.160,00 | 68.199 |
| Selection Sort | 5.000 | Ascending | 6.448.060,00 | 12.497.500 |
| Quick Sort | 5.000 | Ascending | 13.245.140,00 | 12.489.822 |
| Selection Sort | 5.000 | Descending | 8.966.840,00 | 12.497.500 |
| Quick Sort | 5.000 | Descending | 11.238.780,00 | 12.493.295 |
| Selection Sort | 10.000 | Random | 25.933.840,00 | 49.995.000 |
| Quick Sort | 10.000 | Random | 782.760,00 | 154.786 |
| Selection Sort | 10.000 | Ascending | 26.426.680,00 | 49.995.000 |
| Quick Sort | 10.000 | Ascending | 57.404.020,00 | 49.909.677 |
| Selection Sort | 10.000 | Descending | 36.223.700,00 | 49.995.000 |
| Quick Sort | 10.000 | Descending | 44.615.880,00 | 49.944.539 |

#### Seluruh Hasil Searching ([`results/hasil_searching.csv`](results/hasil_searching.csv))

| Algoritma | Ukuran (`n`) | Posisi Target | Target (Rp) | Indeks | Rata-rata Waktu (ns) | Perbandingan |
| :--- | :---: | :---: | ---: | :---: | ---: | ---: |
| Linear Search | 100 | Awal | 225.682 | 0 | 580,00 | 1 |
| Fibonacci Search | 100 | Awal | 225.682 | 0 | 2.280,00 | 5 |
| Linear Search | 100 | Tengah | 2.499.568 | 49 | 620,00 | 50 |
| Fibonacci Search | 100 | Tengah | 2.499.568 | 49 | 2.120,00 | 6 |
| Linear Search | 100 | Akhir | 4.955.112 | 99 | 780,00 | 100 |
| Fibonacci Search | 100 | Akhir | 4.955.112 | 99 | 1.740,00 | 3 |
| Linear Search | 100 | Tidak ditemukan | 9.999.999 | -1 | 840,00 | 100 |
| Fibonacci Search | 100 | Tidak ditemukan | 9.999.999 | -1 | 2.920,00 | 3 |
| Linear Search | 1.000 | Awal | 201.206 | 0 | 320,00 | 1 |
| Fibonacci Search | 1.000 | Awal | 201.206 | 0 | 540,00 | 8 |
| Linear Search | 1.000 | Tengah | 2.673.132 | 499 | 2.800,00 | 500 |
| Fibonacci Search | 1.000 | Tengah | 2.673.132 | 499 | 540,00 | 7 |
| Linear Search | 1.000 | Akhir | 4.997.879 | 999 | 24.880,00 | 1.000 |
| Fibonacci Search | 1.000 | Akhir | 4.997.879 | 999 | 440,00 | 3 |
| Linear Search | 1.000 | Tidak ditemukan | 9.999.999 | -1 | 21.840,00 | 1.000 |
| Fibonacci Search | 1.000 | Tidak ditemukan | 9.999.999 | -1 | 400,00 | 3 |
| Linear Search | 5.000 | Awal | 201.206 | 0 | 320,00 | 1 |
| Fibonacci Search | 5.000 | Awal | 201.206 | 0 | 360,00 | 9 |
| Linear Search | 5.000 | Tengah | 2.605.460 | 2.499 | 22.540,00 | 2.500 |
| Fibonacci Search | 5.000 | Tengah | 2.605.460 | 2.499 | 440,00 | 11 |
| Linear Search | 5.000 | Akhir | 4.999.531 | 4.999 | 47.840,00 | 5.000 |
| Fibonacci Search | 5.000 | Akhir | 4.999.531 | 4.999 | 280,00 | 3 |
| Linear Search | 5.000 | Tidak ditemukan | 9.999.999 | -1 | 32.140,00 | 5.000 |
| Fibonacci Search | 5.000 | Tidak ditemukan | 9.999.999 | -1 | 260,00 | 3 |
| Linear Search | 10.000 | Awal | 200.046 | 0 | 280,00 | 1 |
| Fibonacci Search | 10.000 | Awal | 200.046 | 0 | 480,00 | 10 |
| Linear Search | 10.000 | Tengah | 2.594.499 | 4.999 | 42.480,00 | 5.000 |
| Fibonacci Search | 10.000 | Tengah | 2.594.499 | 4.999 | 420,00 | 13 |
| Linear Search | 10.000 | Akhir | 4.999.531 | 9.999 | 74.100,00 | 10.000 |
| Fibonacci Search | 10.000 | Akhir | 4.999.531 | 9.999 | 360,00 | 6 |
| Linear Search | 10.000 | Tidak ditemukan | 9.999.999 | -1 | 69.980,00 | 10.000 |
| Fibonacci Search | 10.000 | Tidak ditemukan | 9.999.999 | -1 | 320,00 | 6 |

</details>

---

## Grafik Perbandingan

1. **Waktu eksekusi sorting (data Random)**
   ![Waktu Eksekusi Sorting Random](results/grafik/01_waktu_sorting_random.png)
2. **Jumlah perbandingan sorting (data Random)**
   ![Jumlah Perbandingan Sorting Random](results/grafik/02_perbandingan_sorting_random.png)
3. **Waktu eksekusi searching (target tidak ditemukan)**
   ![Waktu Eksekusi Searching Tidak Ditemukan](results/grafik/03_waktu_searching_tidak_ditemukan.png)
4. **Jumlah perbandingan searching (target tidak ditemukan)**
   ![Jumlah Perbandingan Searching Tidak Ditemukan](results/grafik/04_perbandingan_searching_tidak_ditemukan.png)
5. **Waktu eksekusi sorting (data Ascending dan Descending)**
   ![Waktu Eksekusi Sorting Ascending Descending](results/grafik/05_waktu_sorting_asc_desc.png)

---

## Kesimpulan & Keterbatasan

* Pada data acak berukuran besar, **Quick Sort** jauh lebih unggul dibanding Selection Sort (`33,1×` lebih cepat pada `n = 10.000`). Namun, pivot elemen terakhir membuat Quick Sort jatuh ke `O(n²)` sehingga lebih lambat daripada Selection Sort pada data yang sudah terurut (*ascending* maupun *descending*).
* Pada data terurut berukuran besar, **Fibonacci Search** jauh lebih efisien dibanding Linear Search. **Linear Search** tetap berguna untuk data belum terurut, data berukuran kecil, atau target di awal array.
* Dari sisi ruang tambahan, **Selection Sort**, **Linear Search**, dan **Fibonacci Search** memerlukan `O(1)`, sedangkan **Quick Sort** memerlukan `O(log n)` untuk tumpukan rekursi (*tail-call elimination*).
* **Keterbatasan pengujian:** nilai target tidak ditemukan (`9.999.999`) berada di atas seluruh rentang data sehingga tidak mewakili kasus target hilang di tengah rentang; pengukuran waktu ratusan nanodetik juga rentan terhadap fluktuasi sistem dan optimasi JIT JVM.
