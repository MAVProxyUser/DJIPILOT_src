package org.greenrobot.greendao.internal;

import org.greenrobot.greendao.DaoLog;

public final class LongHashMap {
    static final class Entry {
        final long key;
        Entry next;
        Object value;

        Entry(long v, Object object0, Entry longHashMap$Entry0) {
        }
    }

    private int capacity;
    private int size;
    private Entry[] table;
    private int threshold;

    public LongHashMap() {
    }

    public LongHashMap(int v) {
        this.capacity = v;
        this.threshold = v * 4 / 3;
        this.table = new Entry[v];
    }

    public void clear() {
    }

    public boolean containsKey(long v) {
    }

    public Object get(long v) {
        for(Entry longHashMap$Entry0 = this.table[((((int)v) ^ ((int)(v >>> 0x20))) & 0x7FFFFFFF) % this.capacity]; longHashMap$Entry0 != null; longHashMap$Entry0 = longHashMap$Entry0.next) {
            if(longHashMap$Entry0.key == v) {
                return longHashMap$Entry0.value;
            }
        }
        return null;
    }

    public void logStats() {
        Entry[] arr_longHashMap$Entry = this.table;
        int v1 = 0;
        for(int v = 0; v < arr_longHashMap$Entry.length; ++v) {
            for(Entry longHashMap$Entry0 = arr_longHashMap$Entry[v]; longHashMap$Entry0 != null && longHashMap$Entry0.next != null; longHashMap$Entry0 = longHashMap$Entry0.next) {
                ++v1;
            }
        }
        DaoLog.d(("load: " + ((float)this.size) / ((float)this.capacity) + ", size: " + this.size + ", capa: " + this.capacity + ", collisions: " + v1 + ", collision ratio: " + ((float)v1) / ((float)this.size)));
    }

    public Object put(long v, Object object0) {
    }

    public Object remove(long v) {
    }

    public void reserveRoom(int v) {
    }

    public void setCapacity(int v) {
    }

    public int size() {
    }
}

