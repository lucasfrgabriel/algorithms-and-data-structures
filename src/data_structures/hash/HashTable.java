package data_structures.hash;

import java.util.NoSuchElementException;

import base_interfaces.Mapping;

public class HashTable<K, V> implements Mapping<K, V> {

    private Entry<K, V>[] table;

    private int capacity;

    private int comparisons;
    private long startTime;
    private long endTime;

    /**
     * Creates a hash table that uses open addressing and linear probing.
     *
     * @param capacity the size of the hash table.
     */
    @SuppressWarnings("unchecked")
    public HashTable(int capacity) {

        this.capacity = capacity;
        table = (Entry<K, V>[]) new Entry[this.capacity];

        for (int i = 0; i < this.capacity; i++) {
            table[i] = null;
        }
    }

    /**
     * Computes the hash index for the specified key.
     *
     * @param key the key to hash.
     * @param attempts the current probing attempt.
     * @return the computed table index.
     */
    private int hash(K key, int attempts) {
        return Math.abs(key.hashCode() + attempts) % capacity;
    }

    @Override
    public int put(K key, V value) {

        int attempts = 0;
        int index = hash(key, attempts);
        boolean inserted = false;

        while (attempts < capacity && !inserted) {

            if (table[index] == null || table[index].isRemoved()) {

                table[index] = new Entry<>(key, value);
                inserted = true;

            } else if (table[index].getKey().equals(key) && !table[index].isRemoved()) {

                throw new IllegalArgumentException("The key already exists in the hash table.");

            } else {

                attempts++;
                index = hash(key, attempts);

            }
        }

        if (inserted) {
            return index;
        }

        throw new IllegalStateException("Hash table is full.");
    }

    @Override
    public V get(K key) {

        int attempts = 0;
        int index = hash(key, attempts);

        while (attempts < capacity) {

            if (table[index] == null) {
                throw new NoSuchElementException("Item not found.");
            }

            if (table[index].getKey().equals(key) && !table[index].isRemoved()) {
                return table[index].getValue();
            }

            attempts++;
            index = hash(key, attempts);
        }

        throw new NoSuchElementException("Item not found.");
    }

    @Override
    public V remove(K key) {

        int attempts = 0;
        int index = hash(key, attempts);

        while (attempts < capacity) {

            if (table[index] == null) {
                throw new NoSuchElementException("Item not found.");
            }

            if (table[index].getKey().equals(key) && !table[index].isRemoved()) {

                table[index].setRemoved(true);
                return table[index].getValue();

            }

            attempts++;
            index = hash(key, attempts);
        }

        throw new NoSuchElementException("Item not found.");
    }

    @Override
    public String toString() {
        return traverse();
    }

    @Override
    public String traverse() {
        StringBuilder content = new StringBuilder();

        for (int i = 0; i < capacity; i++) {

            content.append("Position[").append(i).append("]: ");

            if (table[i] == null || table[i].isRemoved()) {
                content.append("empty\n");
            } else {
                content.append(table[i]).append('\n');
            }
        }

        return content.toString();
    }

    @Override
    public int size() {

        int size = 0;

        for (int i = 0; i < capacity; i++) {
            if (table[i] != null && !table[i].isRemoved()) {
                size++;
            }
        }

        return size;
    }

    @Override
    public long getComparisons() {
        return comparisons;
    }

    @Override
    public double getExecutionTime() {
        return (endTime - startTime) / 1_000_000.0;
    }
}