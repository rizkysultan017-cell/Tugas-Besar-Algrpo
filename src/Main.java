import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final int[] SIZES = {100, 1000, 5000, 10000};
    private static final int REPETITIONS = 5;
    private static final int TARGET_NOT_FOUND = 9_999_999;

    public static void main(String[] args) {
        int[] masterData = DataGenerator.generateData(DataGenerator.JUMLAH_DATA_UTAMA);
        Scanner scanner = new Scanner(System.in);

        int pilihan;
        do {
            System.out.println("\n==========================================================");
            System.out.println("  TUGAS BESAR ALPRO B - KELOMPOK 11 (RESERVASI HOTEL)");
            System.out.println("  Sorting   : Selection Sort & Quick Sort (Ascending)");
            System.out.println("  Searching : Linear Search & Fibonacci Search");
            System.out.println("==========================================================");
            System.out.println("1. Mode Demo Interaktif (untuk Video Demonstrasi)");
            System.out.println("2. Jalankan Eksperimen Lengkap + Simpan CSV");
            System.out.println("0. Keluar");

            pilihan = readInt(scanner, "Pilih menu (0-2): ");
            switch (pilihan) {
                case 1:
                    runInteractiveDemo(scanner, masterData);
                    break;
                case 2:
                    warmupJVM(masterData);
                    runFullExperiments(masterData);
                    break;
                case 0:
                    System.out.println("Program selesai. Semangat presentasi!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        scanner.close();
    }

    private static void runInteractiveDemo(Scanner scanner, int[] masterData) {
        System.out.println("\n--- RINGKASAN DATA UTAMA ---");
        DataGenerator.printSummary(masterData);

        System.out.println("\n--- DEMO INTERAKTIF: RESERVASI HOTEL ---");
        int n = readInt(scanner, "Masukkan jumlah data demo (misal 15 atau 100, maks 10000): ");
        if (n < 1 || n > DataGenerator.JUMLAH_DATA_UTAMA) {
            System.out.println("Jumlah data harus antara 1 sampai " + DataGenerator.JUMLAH_DATA_UTAMA + ".");
            return;
        }

        int[] sample = DataGenerator.slice(masterData, n);
        System.out.println("\nData awal (sebelum sorting):");
        DataGenerator.printSample(sample, 20);

        int[] arrSel = sample.clone();
        long startSel = System.nanoTime();
        long compSel = SelectionSort.sort(arrSel);
        long timeSel = System.nanoTime() - startSel;

        int[] arrQck = sample.clone();
        long startQck = System.nanoTime();
        long compQck = QuickSort.sort(arrQck);
        long timeQck = System.nanoTime() - startQck;

        System.out.println("\nData setelah sorting ascending (Selection Sort):");
        DataGenerator.printSample(arrSel, 20);
        System.out.printf("Selection Sort -> Waktu: %d ns | Perbandingan: %d | Valid: %s%n",
                timeSel, compSel, isSortedAscending(arrSel) ? "YA" : "TIDAK");

        System.out.println("\nData setelah sorting ascending (Quick Sort):");
        DataGenerator.printSample(arrQck, 20);
        System.out.printf("Quick Sort     -> Waktu: %d ns | Perbandingan: %d | Valid: %s%n",
                timeQck, compQck, isSortedAscending(arrQck) ? "YA" : "TIDAK");

        System.out.println("\nContoh target uji pada data terurut:");
        System.out.println("- Awal            : " + arrQck[0]);
        System.out.println("- Tengah          : " + arrQck[(n - 1) / 2]);
        System.out.println("- Akhir           : " + arrQck[n - 1]);
        System.out.println("- Tidak ditemukan : " + TARGET_NOT_FOUND);

        int target = readInt(scanner, "\nMasukkan total harga target yang dicari (Rp): ");

        long startLin = System.nanoTime();
        SearchResult resLin = LinearSearch.search(arrQck, target);
        long timeLin = System.nanoTime() - startLin;

        long startFib = System.nanoTime();
        SearchResult resFib = FibonacciSearch.search(arrQck, target);
        long timeFib = System.nanoTime() - startFib;

        System.out.println("\nHasil Pencarian (pada array terurut ascending yang sama):");
        printSearchOutcome("Linear Search   ", resLin, timeLin, arrQck, target);
        printSearchOutcome("Fibonacci Search", resFib, timeFib, arrQck, target);
    }

    private static void printSearchOutcome(String algo, SearchResult res, long timeNs, int[] arr, int target) {
        if (res.index != -1 && arr[res.index] == target) {
            System.out.printf("%s -> DITEMUKAN di indeks %d | Waktu: %d ns | Perbandingan: %d%n",
                    algo, res.index, timeNs, res.comparisons);
        } else {
            System.out.printf("%s -> TIDAK DITEMUKAN | Waktu: %d ns | Perbandingan: %d%n",
                    algo, timeNs, res.comparisons);
        }
    }

    private static void warmupJVM(int[] masterData) {
        int[] warmBase = DataGenerator.slice(masterData, 200);
        for (int i = 0; i < 3; i++) {
            int[] c1 = warmBase.clone();
            SelectionSort.sort(c1);
            int[] c2 = warmBase.clone();
            QuickSort.sort(c2);
            LinearSearch.search(c2, c2[c2.length / 2]);
            FibonacciSearch.search(c2, c2[c2.length / 2]);
        }
    }

    private static void runFullExperiments(int[] masterData) {
        String sortingFile = "hasil_sorting.csv";
        String searchingFile = "hasil_searching.csv";

        System.out.println("\nMenjalankan eksperimen lengkap (" + REPETITIONS + "x pengulangan per skenario)...");

        runSortingExperiment(masterData, sortingFile);
        runSearchingExperiment(masterData, searchingFile);

        System.out.println("\nSelesai! File CSV tersimpan di:");
        System.out.println("- " + new File(sortingFile).getAbsolutePath());
        System.out.println("- " + new File(searchingFile).getAbsolutePath());
        System.out.println("Impor kedua CSV ke Excel/Google Sheets untuk membuat 4 grafik wajib.");
    }

    private static void runSortingExperiment(int[] masterData, String csvPath) {
        System.out.println("\n=== TABEL HASIL EKSPERIMEN SORTING ===");
        System.out.printf("%-16s | %-7s | %-11s | %-18s | %-15s | %-5s%n",
                "Algoritma", "Ukuran", "Kondisi", "Rata-rata (ns)", "Perbandingan", "Valid");
        System.out.println("----------------------------------------------------------------------------------");

        try (PrintWriter pw = new PrintWriter(new FileWriter(csvPath))) {
            pw.println("Algoritma,Ukuran,Kondisi,RataRataWaktuNs,Perbandingan");

            String[] kondisiList = {"Random", "Ascending", "Descending"};
            for (int size : SIZES) {
                int[] baseRandom = DataGenerator.slice(masterData, size);
                int[] baseAsc = DataGenerator.copyAscending(baseRandom);
                int[] baseDesc = DataGenerator.copyDescending(baseRandom);
                int[][] datasets = {baseRandom, baseAsc, baseDesc};

                for (int k = 0; k < kondisiList.length; k++) {
                    String kondisi = kondisiList[k];
                    int[] base = datasets[k];

                    measureSorting("Selection Sort", size, kondisi, base, pw);
                    measureSorting("Quick Sort", size, kondisi, base, pw);
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan " + csvPath + ": " + e.getMessage());
        }
    }

    private static void measureSorting(String algoName, int size, String kondisi, int[] base, PrintWriter pw) {
        long totalTime = 0;
        long totalComp = 0;
        boolean allValid = true;

        for (int r = 0; r < REPETITIONS; r++) {
            int[] arr = base.clone();
            long start = System.nanoTime();
            long comps = algoName.equals("Selection Sort") ? SelectionSort.sort(arr) : QuickSort.sort(arr);
            long end = System.nanoTime();

            totalTime += (end - start);
            totalComp += comps;
            if (!isSortedAscending(arr)) {
                allValid = false;
            }
        }

        double avgTime = (double) totalTime / REPETITIONS;
        double avgComp = (double) totalComp / REPETITIONS;

        System.out.printf(Locale.US, "%-16s | %-7d | %-11s | %-18.2f | %-15.0f | %-5s%n",
                algoName, size, kondisi, avgTime, avgComp, allValid ? "YA" : "TIDAK");
        pw.printf(Locale.US, "%s,%d,%s,%.2f,%.0f%n", algoName, size, kondisi, avgTime, avgComp);
    }

    private static void runSearchingExperiment(int[] masterData, String csvPath) {
        System.out.println("\n=== TABEL HASIL EKSPERIMEN SEARCHING ===");
        System.out.printf("%-18s | %-7s | %-16s | %-10s | %-10s | %-15s | %-12s%n",
                "Algoritma", "Ukuran", "Posisi Target", "Target", "Indeks", "Rata-rata (ns)", "Perbandingan");
        System.out.println("------------------------------------------------------------------------------------------------------");

        try (PrintWriter pw = new PrintWriter(new FileWriter(csvPath))) {
            pw.println("Algoritma,Ukuran,PosisiTarget,Target,Indeks,RataRataWaktuNs,Perbandingan");

            String[] posisiList = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};
            for (int size : SIZES) {
                int[] sortedData = DataGenerator.copyAscending(DataGenerator.slice(masterData, size));
                int[] targets = {
                        sortedData[0],
                        sortedData[(size - 1) / 2],
                        sortedData[size - 1],
                        TARGET_NOT_FOUND
                };

                for (int t = 0; t < posisiList.length; t++) {
                    measureSearching("Linear Search", size, posisiList[t], sortedData, targets[t], pw);
                    measureSearching("Fibonacci Search", size, posisiList[t], sortedData, targets[t], pw);
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan " + csvPath + ": " + e.getMessage());
        }
    }

    private static void measureSearching(String algoName, int size, String posisi,
                                         int[] sortedData, int target, PrintWriter pw) {
        long totalTime = 0;
        long totalComp = 0;
        int foundIndex = -1;

        for (int r = 0; r < REPETITIONS; r++) {
            long start = System.nanoTime();
            SearchResult res = algoName.equals("Linear Search")
                    ? LinearSearch.search(sortedData, target)
                    : FibonacciSearch.search(sortedData, target);
            long end = System.nanoTime();

            totalTime += (end - start);
            totalComp += res.comparisons;
            foundIndex = res.index;
        }

        double avgTime = (double) totalTime / REPETITIONS;
        double avgComp = (double) totalComp / REPETITIONS;

        System.out.printf(Locale.US, "%-18s | %-7d | %-16s | %-10d | %-10d | %-15.2f | %-12.0f%n",
                algoName, size, posisi, target, foundIndex, avgTime, avgComp);
        pw.printf(Locale.US, "%s,%d,%s,%d,%d,%.2f,%.0f%n",
                algoName, size, posisi, target, foundIndex, avgTime, avgComp);
    }

    private static boolean isSortedAscending(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat. Coba lagi.");
            }
        }
    }
}