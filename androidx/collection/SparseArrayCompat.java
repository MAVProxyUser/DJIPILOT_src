package androidx.collection;

public class SparseArrayCompat implements Cloneable {
    private int mSize;
    private static final Object vU;
    private boolean vV;
    private Object[] vX;
    private int[] wk;

    static {
    }

    public SparseArrayCompat() {
    }

    public SparseArrayCompat(int v) {
    }

    public boolean IIllllllll(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArrayCompat sparseArrayCompat0) {
    }

    public void append(int v, Object object0) {
    }

    public SparseArrayCompat be() {
    }

    public void clear() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public boolean containsValue(Object object0) {
    }

    public void delete(int v) {
    }

    private void gc() {
    }

    public Object get(int v) {
        return this.get(v, null);
    }

    public Object get(int v, Object object0) {
    }

    public int indexOfKey(int v) {
        if(this.vV) {
            this.gc();
        }
        return ContainerHelpers.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.wk, this.mSize, v);
    }

    public int indexOfValue(Object object0) {
    }

    public boolean isEmpty() {
    }

    public int keyAt(int v) {
        if(this.vV) {
            this.gc();
        }
        return this.wk[v];
    }

    public void put(int v, Object object0) {
        int v1 = ContainerHelpers.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.wk, this.mSize, v);
        if(v1 >= 0) {
            this.vX[v1] = object0;
            return;
        }
        int v2 = ~v1;
        if(v2 < this.mSize) {
            Object[] arr_object = this.vX;
            if(arr_object[v2] == SparseArrayCompat.vU) {
                this.wk[v2] = v;
                arr_object[v2] = object0;
                return;
            }
        }
        if((this.vV) && this.mSize >= this.wk.length) {
            this.gc();
            v2 = ~ContainerHelpers.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.wk, this.mSize, v);
        }
        int v3 = this.mSize;
        if(v3 >= this.wk.length) {
            int v4 = ContainerHelpers.Illl(v3 + 1);
            int[] arr_v = new int[v4];
            Object[] arr_object1 = new Object[v4];
            System.arraycopy(this.wk, 0, arr_v, 0, this.wk.length);
            System.arraycopy(this.vX, 0, arr_object1, 0, this.vX.length);
            this.wk = arr_v;
            this.vX = arr_object1;
        }
        int v5 = this.mSize;
        if(v5 - v2 != 0) {
            System.arraycopy(this.wk, v2, this.wk, v2 + 1, v5 - v2);
            System.arraycopy(this.vX, v2, this.vX, v2 + 1, this.mSize - v2);
        }
        this.wk[v2] = v;
        this.vX[v2] = object0;
        ++this.mSize;
    }

    public void remove(int v) {
        this.delete(v);
    }

    public void removeAt(int v) {
    }

    public void removeAtRange(int v, int v1) {
    }

    public void setValueAt(int v, Object object0) {
    }

    public int size() {
    }

    @Override
    public String toString() {
    }

    public Object valueAt(int v) {
    }
}

