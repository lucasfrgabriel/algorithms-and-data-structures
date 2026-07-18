package algorithms.sorting;

import java.util.Arrays;
import java.util.Comparator;

public class InsertionSort<T extends Comparable<T>> implements Sorter<T> {

    private long comparisons;
    private long movements;
    private double sortingTime;
    private double startTime;

    private Comparator<T> comparator;

    private static final double NANO_TO_MILLI = 1.0 / 1_000_000;

    @Override
    public void setComparator(Comparator<T> comparator) {
        this.comparator = comparator;
    }

    @Override
    public T[] sort(T[] data) {

        if (comparator != null) {
            return sort(data, comparator);
        }

        return sort(data, T::compareTo);
    }

    @Override
    public T[] sort(T[] data, Comparator<T> comparator) {

        initialize();

        T[] sortedData = Arrays.copyOf(data, data.length);

        for (int i = 1; i < sortedData.length; i++) {

            T key = sortedData[i];
            int j = i - 1;

            while (j >= 0) {

                comparisons++;

                if (comparator.compare(sortedData[j], key) <= 0) {
                    break;
                }

                sortedData[j + 1] = sortedData[j];
                movements++;
                j--;
            }

            sortedData[j + 1] = key;
            movements++;
        }

        finish();

        return sortedData;
    }

    private void initialize() {
        comparisons = 0;
        movements = 0;
        startTime = System.nanoTime();
    }

    private void finish() {
        sortingTime = (System.nanoTime() - startTime) * NANO_TO_MILLI;
    }

    @Override
    public long getComparisons() {
        return comparisons;
    }

    @Override
    public long getMovements() {
        return movements;
    }

    @Override
    public double getSortingTime() {
        return sortingTime;
    }
}