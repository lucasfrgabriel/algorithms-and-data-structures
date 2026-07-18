package algorithms.searching;

public class LinearSearch<T> implements Search<T> {

    private long comparisons;
    private long startTime;
    private long endTime;

    private final T[] data;

    public LinearSearch(T[] data) {
        this.data = data;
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

        T result = null;
        int index = 0;

        while (index < data.length && result == null) {
            comparisons++;

            if (data[index].equals(target)) {
                result = data[index];
            }

            index++;
        }

        endTime = System.nanoTime();
        return result;
    }
}