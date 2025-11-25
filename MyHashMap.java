import java.util.LinkedList;

public class MyHashMap<K, V> implements MyMap<K, V> {

    // Default initial capacity = 4
    private static int DEFAULT_INITIAL_CAPACITY = 4;

    // Max capacity = 2^30
    private static int MAXIMUM_CAPACITY = 1 << 30;

    // Current hash table capacity (power of 2)
    private int capacity;

    // Default load factor threshold
    private static float DEFAULT_MAX_LOAD_FACTOR = 0.75f;

    // Load factor threshold
    private float loadFactorThreshold;

    // Number of entries in the map
    private int size = 0;

    // Hash table: array of buckets
    LinkedList<MyMap.Entry<K,V>>[] table;

    /** Construct a map with default capacity and load-factor threshold */
    public MyHashMap() {
        this(DEFAULT_INITIAL_CAPACITY, DEFAULT_MAX_LOAD_FACTOR);
    }

    /** Construct a map with specified initial capacity */
    public MyHashMap(int initialCapacity) {
        this(initialCapacity, DEFAULT_MAX_LOAD_FACTOR);
    }

    /** Construct a map with specified initial capacity and load factor */
    public MyHashMap(int initialCapacity, float loadFactorThreshold) {
        if (initialCapacity > MAXIMUM_CAPACITY)
            this.capacity = MAXIMUM_CAPACITY;
        else
            // Find next power of 2
            this.capacity = trimToPowerOf2(initialCapacity);

        this.loadFactorThreshold = loadFactorThreshold;
        table = new LinkedList[capacity];
    }

    @Override
    public void clear() {
        size = 0;
        removeEntries();
    }

    @Override
    public boolean containsKey(K key) {
        if (get(key) != null) return true;
        return false;
    }

    @Override
    public boolean containsValue(V value) {
        for (int i = 0; i < capacity; i++) {
            if (table[i] != null)
                for (Entry<K,V> entry : table[i])
                    if (entry.getValue().equals(value))
                        return true;
        }
        return false;
    }

    @Override
    public Set<MyMap.Entry<K, V>> entrySet() {
        Set<MyMap.Entry<K, V>> set = new HashSet<>();

        for (int i = 0; i < capacity; i++) {
            if (table[i] != null)
                for (Entry<K,V> entry : table[i])
                    set.add(entry);
        }
        return set;
    }

    @Override
    public V get(K key) {
        int bucketIndex = hash(key.hashCode());

        if (table[bucketIndex] != null) {
            for (Entry<K,V> entry : table[bucketIndex]) {
                if (entry.getKey().equals(key))
                    return entry.getValue();
            }
        }
        return null;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public Set<K> keySet() {
        Set<K> set = new HashSet<>();

        for (int i = 0; i < capacity; i++) {
            if (table[i] != null)
                for (Entry<K,V> entry : table[i])
                    set.add(entry.getKey());
        }
        return set;
    }

    @Override
    public V put(K key, V value) {
        if (get(key) != null) {
            int bucketIndex = hash(key.hashCode());
            for (Entry<K,V> entry : table[bucketIndex]) {
                if (entry.getKey().equals(key)) {
                    V oldValue = entry.getValue();
                    entry.value = value;
                    return oldValue;
                }
            }
        }

        // If load factor exceeded → rehash
        if (size >= capacity * loadFactorThreshold)
            rehash();

        int bucketIndex = hash(key.hashCode());

        if (table[bucketIndex] == null)
            table[bucketIndex] = new LinkedList<>();

        table[bucketIndex].add(new Entry<>(key, value));
        size++;

        return value;
    }

    @Override
    public V remove(K key) {
        int bucketIndex = hash(key.hashCode());

        if (table[bucketIndex] != null) {
            for (Entry<K,V> entry : table[bucketIndex]) {
                if (entry.getKey().equals(key)) {
                    V value = entry.getValue();
                    table[bucketIndex].remove(entry);
                    size--;
                    return value;
                }
            }
        }
        return null;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Set<V> values() {
        Set<V> set = new HashSet<>();

        for (int i = 0; i < capacity; i++) {
            if (table[i] != null)
                for (Entry<K,V> entry : table[i])
                    set.add(entry.getValue());
        }
        return set;
    }

    /** Hash function */
    private int hash(int hashCode) {
        return supplementalHash(hashCode) & (capacity - 1);
    }

    private static int supplementalHash(int h) {
        h ^= (h >>> 20) ^ (h >>> 12);
        return h ^ (h >>> 7) ^ (h >>> 4);
    }

    /** Remove all entries from table */
    private void removeEntries() {
        for (int i = 0; i < capacity; i++)
            if (table[i] != null)
                table[i].clear();
    }

    /** Rehashing */
    private void rehash() {
        Set<Entry<K,V>> set = entrySet();
        capacity <<= 1;   // Double capacity
        table = new LinkedList[capacity];
        size = 0;

        for (Entry<K,V> entry : set)
            put(entry.getKey(), entry.getValue());
    }

    /** Return next power of 2 */
    private int trimToPowerOf2(int initialCapacity) {
        int capacity = 1;
        while (capacity < initialCapacity)
            capacity <<= 1;
        return capacity;
    }
}