package androidx.collection;

public class LongSparseArray implements Cloneable {
    private int mSize;
    private static final Object vU;
    private boolean vV;
    private long[] vW;
    private Object[] vX;

    static {
        LongSparseArray.vU = new Object();
    }

    public LongSparseArray() {
    }

    public LongSparseArray(int v) {
        this.vV = false;
        if(v == 0) {
            this.vW = ContainerHelpers.EMPTY_LONGS;
            this.vX = ContainerHelpers.vT;
        }
        else {
            int v1 = ContainerHelpers.Ill(v);
            this.vW = new long[v1];
            this.vX = new Object[v1];
        }
        this.mSize = 0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongSparseArray longSparseArray0) {
        int v = longSparseArray0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            this.put(longSparseArray0.keyAt(v1), longSparseArray0.valueAt(v1));
        }
    }

    public void append(long v, Object object0) {
    }

    public LongSparseArray ba() {
    }

    public void clear() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public boolean containsKey(long v) {
        return this.indexOfKey(v) >= 0;
    }

    public boolean containsValue(Object object0) {
    }

    public void delete(long v) {
    }

    private void gc() {
        int v = this.mSize;
        long[] arr_v = this.vW;
        Object[] arr_object = this.vX;
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = arr_object[v1];
            if(object0 != LongSparseArray.vU) {
                if(v1 != v2) {
                    arr_v[v2] = arr_v[v1];
                    arr_object[v2] = object0;
                    arr_object[v1] = null;
                }
                ++v2;
            }
        }
        this.vV = false;
        this.mSize = v2;
    }

    public Object get(long v) {
    }

    public Object get(long v, Object object0) {
        int v1 = ContainerHelpers.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.vW, this.mSize, v);
        if(v1 >= 0) {
            return this.vX[v1] == LongSparseArray.vU ? object0 : this.vX[v1];
        }
        return object0;
    }

    public int indexOfKey(long v) {
        if(this.vV) {
            this.gc();
        }
        return ContainerHelpers.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.vW, this.mSize, v);
    }

    public int indexOfValue(Object object0) {
    }

    public boolean isEmpty() {
    }

    public long keyAt(int v) {
    }

    public void put(long v, Object object0) {
    }

    public void remove(long v) {
    }

    public void removeAt(int v) {
    }

    public void setValueAt(int v, Object object0) {
        if(this.vV) {
            this.gc();
        }
        this.vX[v] = object0;
    }

    public int size() {
    }

    @Override
    public String toString() {
    }

    public Object valueAt(int v) {
    }
}

