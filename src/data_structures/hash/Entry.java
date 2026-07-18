package data_structures.hash;

import java.util.Objects;

public class Entry<K, V> {

    private final K key;
    private V value;
    private boolean removed;

    public Entry(K key, V value) {
        this.key = key;
        this.value = value;
        this.removed = false;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

    public boolean isRemoved() {
        return removed;
    }

    public void setRemoved(boolean removed) {
        this.removed = removed;
    }

    @Override
    public boolean equals(Object otherObject) {

        if (this == otherObject) {
            return true;
        }

        if (otherObject == null || getClass() != otherObject.getClass()) {
            return false;
        }

        Entry<?, ?> otherEntry = (Entry<?, ?>) otherObject;
        return otherEntry.getKey().equals(this.key);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key);
    }

    @Override
    public String toString() {
        return key + "\n" + value;
    }
}