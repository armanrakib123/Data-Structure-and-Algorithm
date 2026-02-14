import java.util.LinkedList;

// হ্যাশ টেবিলের প্রতিটি নোডের গঠন
class HashNode<K, V> {
    K key;
    V value;
    HashNode<K, V> next;

    public HashNode(K key, V value) {
        this.key = key;
        this.value = value;
    }
}

// আমাদের নিজেদের হ্যাশম্যাপ ক্লাস
class MyHashMap<K, V> {
    private LinkedList<HashNode<K, V>>[] buckets;
    private int capacity; // মোট বাকেটের সংখ্যা
    private int size;     // মোট উপাদানের সংখ্যা

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        this.capacity = 10; // ডিফল্ট সাইজ ১০
        this.buckets = new LinkedList[capacity];
        this.size = 0;
        // প্রতিটি বাকেটের জন্য একটি খালি লিংকড লিস্ট তৈরি করা
        for (int i = 0; i < capacity; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    // একটি Key থেকে বাকেট ইনডেক্স বের করার জন্য হ্যাশ ফাংশন
    private int getBucketIndex(K key) {
        int hashCode = key.hashCode();
        return Math.abs(hashCode % capacity);
    }

    // নতুন Key-Value পেয়ার যোগ করার মেথড (put)
    public void put(K key, V value) {
        int bucketIndex = getBucketIndex(key);
        LinkedList<HashNode<K, V>> chain = buckets[bucketIndex];

        // Key আগে থেকেই আছে কি না তা পরীক্ষা করা
        for (HashNode<K, V> node : chain) {
            if (node.key.equals(key)) {
                node.value = value; // থাকলে ভ্যালু আপডেট করে দাও
                return;
            }
        }

        // Key না থাকলে নতুন নোড যোগ করো
        size++;
        HashNode<K, V> newNode = new HashNode<>(key, value);
        chain.add(newNode);
    }

    // Key দিয়ে Value খুঁজে বের করার মেথড (get)
    public V get(K key) {
        int bucketIndex = getBucketIndex(key);
        LinkedList<HashNode<K, V>> chain = buckets[bucketIndex];

        for (HashNode<K, V> node : chain) {
            if (node.key.equals(key)) {
                return node.value;
            }
        }
        return null; // Key খুঁজে পাওয়া না গেলে
    }

    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("One", 1);
        map.put("Two", 2);
        map.put("Three", 3);

        System.out.println("Value for key 'Two': " + map.get("Two"));   // আউটপুট: 2
        System.out.println("Value for key 'Four': " + map.get("Four")); // আউটপুট: null
    }
}