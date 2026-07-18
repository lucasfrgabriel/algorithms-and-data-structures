package algorithms.sorting;

import java.util.Arrays;
import java.util.Comparator;

public class HeapSort<T extends Comparable<T>> implements Sorter<T> {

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

        this.comparator = comparator;

        T[] sortedData = Arrays.copyOf(data, data.length);

        @SuppressWarnings("unchecked")
        T[] heap = (T[]) new Comparable[sortedData.length + 1];

        for (int i = 0; i < sortedData.length; i++) {
            heap[i + 1] = sortedData[i];
            movements++;
        }

        for (int heapSize = (heap.length - 1) / 2; heapSize >= 1; heapSize--) {
            heapify(heap, heapSize, heap.length - 1);
        }

        int heapSize = heap.length - 1;

        while (heapSize > 1) {
            swap(heap, 1, heapSize--);
            heapify(heap, 1, heapSize);
        }

        for (int i = 0; i < sortedData.length; i++) {
            sortedData[i] = heap[i + 1];
            movements++;
        }

        finish();

        return sortedData;
    }

    private void heapify(T[] heap, int root, int heapSize) {

        int largest = root;
        int child = largestChild(heap, root, heapSize);

        comparisons++;

        if (comparator.compare(heap[root], heap[child]) < 0) {
            largest = child;
        }

        if (largest != root) {
            swap(heap, root, largest);

            if (largest <= heapSize / 2) {
                heapify(heap, largest, heapSize);
            }
        }
    }

    private int largestChild(T[] heap, int root, int heapSize) {

        if (2 * root == heapSize) {
            return 2 * root;
        }

        comparisons++;

        if (comparator.compare(heap[2 * root], heap[2 * root + 1]) > 0) {
            return 2 * root;
        }

        return 2 * root + 1;
    }

    private void swap(T[] array, int first, int second) {

        T temp = array[first];
        array[first] = array[second];
        array[second] = temp;

        movements += 3;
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