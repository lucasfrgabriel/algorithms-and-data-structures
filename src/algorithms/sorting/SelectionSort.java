package algorithms.sorting;

import java.util.Arrays;
import java.util.Comparator;

public class SelectionSort<T extends Comparable<T>> implements Sorter<T> {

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

        int size = sortedData.length;

        for (int i = 0; i < size - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < size; j++) {

                comparisons++;

                if (comparator.compare(sortedData[minIndex], sortedData[j]) > 0) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                swap(i, minIndex, sortedData);
            }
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

    private void swap(int first, int second, T[] array) {

        T temp = array[first];
        array[first] = array[second];
        array[second] = temp;

        movements += 3;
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