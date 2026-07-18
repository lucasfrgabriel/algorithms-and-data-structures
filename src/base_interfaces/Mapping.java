package base_interfaces;

public interface Mapping<K, V> extends Measurable {

    int put(K key, V value);

    V get(K key);

    V remove(K key);

    int size();

    String traverse();
}