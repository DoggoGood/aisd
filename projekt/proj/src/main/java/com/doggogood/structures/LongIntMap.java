package com.doggogood.structures;

public final class LongIntMap {
    // FIX: Change array sizes after changing hash func
    private long[] keys = new long[1009];
    private int[] values = new int[1009];
    private int size = 0;

    public int get(long key) {
        int i = hash(key);
        while (keys[i] != 0) {
            if (keys[i] == key) {
                return values[i];
            }
            i = (i + 1) % keys.length;
        }
        return -1;
    }

    public void put(long key, int value) {
        if (value < 0) {
            throw new IllegalArgumentException("value must be >= 0");
        }
        // TODO: add resizing
        int i = hash(key);
        while(keys[i] != 0) {
            if (keys[i] == key) {
                values[i] = value;
                return;
            }
            i = (i + 1) % keys.length;
        }
        keys[i] = key;
        values[i] = value;
        size++; 
    } 


    public int size() {
        return size;
    }

    // TODO: Replace with better hash function
    private int hash(long key) {
        return (int)(key % keys.length);
    }
}
