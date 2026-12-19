import java.util.Random;

public class DataGenerator {
    public static final int STUDI_KASUS = 5;
    public static final String NAMA_KASUS = "Reservasi Hotel";
    public static final String ATRIBUT = "Total Harga (Rp)";
    public static final int NILAI_MIN = 200_000;
    public static final int NILAI_MAX = 5_000_000;
    public static final int JUMLAH_DATA_UTAMA = 10_000;
    public static final long SEED = 42L;

    public static int[] generateData(int jumlahData) {
        Random rand = new Random(SEED);
        int[] data = new int[jumlahData];
        for (int i = 0; i < jumlahData; i++) {
            data[i] = NILAI_MIN + rand.nextInt(NILAI_MAX - NILAI_MIN + 1);
        }
        return data;
    }

    public static int[] slice(int[] source, int size) {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = source[i];
        }
        return result;
    }

    public static int[] copyAscending(int[] source) {
        int[] copy = source.clone();
        QuickSort.sort(copy);
        return copy;
    }

    public static int[] copyDescending(int[] source) {
        int[] copy = copyAscending(source);
        int left = 0;
        int right = copy.length - 1;
        while (left < right) {
            int temp = copy[left];
            copy[left] = copy[right];
            copy[right] = temp;
            left++;
            right--;
        }
        return copy;
    }

    public static void printSample(int[] arr, int count) {
        int limit = Math.min(arr.length, count);
        for (int i = 0; i < limit; i++) {
            System.out.print(arr[i] + (i < limit - 1 ? ", " : ""));
        }
        if (arr.length > limit) {
            System.out.print(" ... (total " + arr.length + " data)");
        }
        System.out.println();
    }

    public static void printSummary(int[] data) {
        System.out.println("STUDI KASUS : " + NAMA_KASUS + " (case " + STUDI_KASUS + ")");
        System.out.println("Atribut     : " + ATRIBUT);
        System.out.println("Jumlah data : " + data.length + " | Seed: " + SEED);
        System.out.println("20 data pertama:");
        printSample(data, 20);

        int min = data[0];
        int max = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] < min) min = data[i];
            if (data[i] > max) max = data[i];
        }
        System.out.println("Nilai minimum  : Rp" + min);
        System.out.println("Nilai maksimum : Rp" + max);
    }

    // Dapat dijalankan langsung untuk demo pembangkitan data
    public static void main(String[] args) {
        int[] data = generateData(JUMLAH_DATA_UTAMA);
        printSummary(data);
    }
}