package datastructures;

import models.EmergencyRequest;
import java.util.*;


public class HashTable {
    private static final int DEFAULT_CAPACITY = 101; 
    private static final double LOAD_FACTOR = 0.75;

    private LinkedList<Entry>[] table;
    private int size;
    private int capacity;

    @SuppressWarnings("unchecked")
    public HashTable() {
        this.capacity = DEFAULT_CAPACITY;
        this.table = new LinkedList[capacity];
        this.size = 0;

        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }
    }

    
    private int hash(String requestId) {
        int hash = 0;
        for (int i = 0; i < requestId.length(); i++) {
            hash = (hash * 31 + requestId.charAt(i)) % capacity;
        }
        return Math.abs(hash);
    }

    
    public void insert(String requestId, EmergencyRequest request) {
        
        if ((double) size / capacity >= LOAD_FACTOR) {
            rehash();
        }

        int index = hash(requestId);
        LinkedList<Entry> bucket = table[index];

        
        for (Entry entry : bucket) {
            if (entry.key.equals(requestId)) {
                entry.value = request; 
                return;
            }
        }

        
        bucket.add(new Entry(requestId, request));
        size++;
    }

    
    public EmergencyRequest search(String requestId) {
        int index = hash(requestId);
        LinkedList<Entry> bucket = table[index];

        for (Entry entry : bucket) {
            if (entry.key.equals(requestId)) {
                return entry.value;
            }
        }

        return null; 
    }

    
    public boolean delete(String requestId) {
        int index = hash(requestId);
        LinkedList<Entry> bucket = table[index];

        Iterator<Entry> iterator = bucket.iterator();
        while (iterator.hasNext()) {
            Entry entry = iterator.next();
            if (entry.key.equals(requestId)) {
                iterator.remove();
                size--;
                return true;
            }
        }

        return false; 
    }

    
    @SuppressWarnings("unchecked")
    private void rehash() {
        int oldCapacity = capacity;
        LinkedList<Entry>[] oldTable = table;

        capacity = capacity * 2 + 1; 
        table = new LinkedList[capacity];
        size = 0;

        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }

    
        for (int i = 0; i < oldCapacity; i++) {
            for (Entry entry : oldTable[i]) {
                insert(entry.key, entry.value);
            }
        }
    }


    public List<EmergencyRequest> getAllRequests() {
        List<EmergencyRequest> requests = new ArrayList<>();

        for (LinkedList<Entry> bucket : table) {
            for (Entry entry : bucket) {
                requests.add(entry.value);
            }
        }

        return requests;
    }

   
    public int getSize() {
        return size;
    }

    
    public boolean isEmpty() {
        return size == 0;
    }

    
    public String getStatistics() {
        int maxChainLength = 0;
        int nonEmptyBuckets = 0;

        for (LinkedList<Entry> bucket : table) {
            if (!bucket.isEmpty()) {
                nonEmptyBuckets++;
                maxChainLength = Math.max(maxChainLength, bucket.size());
            }
        }

        return String.format("Capacity: %d, Size: %d, Load Factor: %.2f, Non-empty Buckets: %d, Max Chain: %d",
                capacity, size, (double) size / capacity, nonEmptyBuckets, maxChainLength);
    }

    
    private static class Entry {
        String key;
        EmergencyRequest value;

        Entry(String key, EmergencyRequest value) {
            this.key = key;
            this.value = value;
        }
    }
}
