package dji.thirdparty.io.reactivex.internal.util;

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
        this(v, 0.75f);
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
    }

    boolean removeEntry(int v, Object[] arr_object, int v1) {
        int v3;
        int v2;
        --this.size;
    alab1:
        while(true) {
            v2 = v + 1;
            while(true) {
            label_2:
                v3 = v2 & v1;
                Object object0 = arr_object[v3];
                if(object0 == null) {
                    arr_object[v] = null;
                    return true;
                }
                int v4 = OpenHashSet.mix(object0.hashCode()) & v1;
                if(v <= v3) {
                    if(v < v4 && v4 <= v3) {
                        break alab1;
                    }
                }
                else if(v < v4 || v4 <= v3) {
                    break alab1;
                }
                arr_object[v] = object0;
                v = v3;
                break;
            }
        }
        v2 = v3 + 1;
        goto label_2;
    }

    public int size() {
    }
}

