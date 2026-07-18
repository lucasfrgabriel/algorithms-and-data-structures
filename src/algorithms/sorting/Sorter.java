package algorithms.sorting;

import java.util.Comparator;

public interface Sorter<T extends Comparable<T>> {

    T[] sort(T[] data);

    T[] sort(T[] data, Comparator<T> comparator);

    void setComparator(Comparator<T> comparator);

    long getComparisons();

    long getMovements();

    double getSortingTime();
}