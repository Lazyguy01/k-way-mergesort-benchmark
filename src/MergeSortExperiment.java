import java.util.Random;

public class MergeSortExperiment {
    private static final int WARMUPS = 8;
    private static final int RUNS = 24;

    public static void main(String[] args) {
        int[] sizes = {50000, 100000, 200000, 400000, 800000, 1600000};

        System.out.println("Input Size\tTwo-Way (ms)\tThree-Way (ms)\tFour-Way (ms)");

        for (int n : sizes) {
            int[] base = generateRandomArray(n);

            double t2 = measureTwoWay(base);
            double t3 = measureThreeWay(base);
            double t4 = measureFourWay(base);

            System.out.printf("%d\t\t%.3f\t\t%.3f\t\t%.3f%n", n, t2, t3, t4);
        }
    }

    private static double measureTwoWay(int[] base) {
        for (int i = 0; i < WARMUPS; i++) {
            int[] a = base.clone();
            TwoWayMergeSort.mergeSort(a);
        }
        long total = 0;
        for (int i = 0; i < RUNS; i++) {
            int[] a = base.clone();
            long start = System.nanoTime();
            TwoWayMergeSort.mergeSort(a);
            total += (System.nanoTime() - start);
        }
        return (total / (double) RUNS) / 1_000_000.0;
    }

    private static double measureThreeWay(int[] base) {
        for (int i = 0; i < WARMUPS; i++) {
            int[] a = base.clone();
            ThreeWayMergeSort.mergeSort(a);
        }
        long total = 0;
        for (int i = 0; i < RUNS; i++) {
            int[] a = base.clone();
            long start = System.nanoTime();
            ThreeWayMergeSort.mergeSort(a);
            total += (System.nanoTime() - start);
        }
        return (total / (double) RUNS) / 1_000_000.0;
    }

    private static double measureFourWay(int[] base) {
        for (int i = 0; i < WARMUPS; i++) {
            int[] a = base.clone();
            FourWayMergeSort.mergeSort(a);
        }
        long total = 0;
        for (int i = 0; i < RUNS; i++) {
            int[] a = base.clone();
            long start = System.nanoTime();
            FourWayMergeSort.mergeSort(a);
            total += (System.nanoTime() - start);
        }
        return (total / (double) RUNS) / 1_000_000.0;
    }

    private static int[] generateRandomArray(int n) {
        Random rand = new Random(42);
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = rand.nextInt();
        return arr;
    }
}