package algorithms.searching;

import java.util.Comparator;

public class BinarySearch<T> implements Search<T> {

    private long comparisons;
    private long startTime;
    private long endTime;

    private final T[] data;
    private final Comparator<T> comparator;

    public BinarySearch(T[] data, Comparator<T> comparator) {
        this.data = data;
        this.comparator = comparator;
    }

    @Override
    public long getComparisons() {
        return comparisons;
    }

    @Override
    public double getExecutionTime() {
        if (startTime == 0) {
            throw new IllegalStateException("No search has been performed.");
        }

        return (endTime - startTime) / 1_000_000.0;
    }

    @Override
    public T search(T target) {
        comparisons = 0;

        startTime = System.nanoTime();
        T result = binarySearch(target, 0, data.length - 1);
        endTime = System.nanoTime();

        return result;
    }

    private T binarySearch(T target, int left, int right) {
        if (right < left) {
            return null;
        }

        int middle = (left + right) / 2;

        comparisons++;
        if (data[middle].equals(target)) {
            return data[middle];
        }

        comparisons++;
        if (comparator.compare(data[middle], target) < 0) {
            return binarySearch(target, middle + 1, right);
        }

        return binarySearch(target, left, middle - 1);
    }
}