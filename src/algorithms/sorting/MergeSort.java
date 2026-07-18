package algorithms.sorting;

import java.util.Arrays;
import java.util.Comparator;

public class MergeSort<T extends Comparable<T>> implements Sorter<T> {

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

        mergeSort(sortedData, 0, sortedData.length - 1, comparator);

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

    private void mergeSort(T[] array, int left, int right, Comparator<T> comparator) {

        if (left < right) {

            int middle = (left + right) / 2;

            mergeSort(array, left, middle, comparator);
            mergeSort(array, middle + 1, right, comparator);

            merge(array, left, middle, right, comparator);
        }
    }

    private void merge(T[] array, int left, int middle, int right,
                       Comparator<T> comparator) {

        int leftSize = middle - left + 1;
        int rightSize = right - middle;

        T[] leftArray = Arrays.copyOfRange(array, left, middle + 1);
        T[] rightArray = Arrays.copyOfRange(array, middle + 1, right + 1);

        int i = 0;
        int j = 0;
        int k = left;

        while (i < leftSize && j < rightSize) {

            comparisons++;

            if (comparator.compare(leftArray[i], rightArray[j]) <= 0) {
                array[k++] = leftArray[i++];
            } else {
                array[k++] = rightArray[j++];
            }

            movements++;
        }

        while (i < leftSize) {
            array[k++] = leftArray[i++];
            movements++;
        }

        while (j < rightSize) {
            array[k++] = rightArray[j++];
            movements++;
        }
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