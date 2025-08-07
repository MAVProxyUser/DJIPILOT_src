package io.reactivex.internal.util;

public final class OpenHashSet {
    private static final int INT_PHI;
    Object[] keys;
    final float loadFactor;
    int mask;
    int maxSize;
    int size;

    public OpenHashSet() {
    }

    public OpenHashSet(int v) {
    }

    public OpenHashSet(int v, float f) {
    }

    public boolean add(Object object0) {
        Object[] arr_object = this.keys;
        int v = this.mask;
        int v1 = OpenHashSet.mix(object0.hashCode()) & v;
        Object object1 = arr_object[v1];
        if(object1 != null) {
            if(object1.equals(object0)) {
                return false;
            }
            do {
                v1 = v1 + 1 & v;
                Object object2 = arr_object[v1];
                if(object2 == null) {
                    goto label_12;
                }
            }
            while(!object2.equals(object0));
            return false;
        }
    label_12:
        arr_object[v1] = object0;
        int v2 = this.size + 1;
        this.size = v2;
        if(v2 >= this.maxSize) {
            this.rehash();
        }
        return true;
    }

    public Object[] keys() {
    }

    static int mix(int v) {
    }

    void rehash() {
    }

    public boolean remove(Object object0) {
        Object[] arr_object = this.keys;
        int v = this.mask;
        int v1 = OpenHashSet.mix(object0.hashCode()) & v;
        Object object1 = arr_object[v1];
        if(object1 == null) {
            return false;
        }
        if(object1.equals(object0)) {
            return this.removeEntry(v1, arr_object, v);
        }
        do {
            v1 = v1 + 1 & v;
            Object object2 = arr_object[v1];
            if(object2 == null) {
                return false;
            }
        }
        while(!object2.equals(object0));
        return this.removeEntry(v1, arr_object, v);
    }

    boolean removeEntry(int v, Object[] arr_object, int v1) {
    }

    public int size() {
        return this.size;
    }
}

