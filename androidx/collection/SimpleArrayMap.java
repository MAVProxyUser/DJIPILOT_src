package androidx.collection;

public class SimpleArrayMap {
    private static final boolean DEBUG;
    private static final String TAG;
    Object[] mArray;
    int mSize;
    private static final int vG;
    private static final int vH;
    int[] vM;
    private static final boolean wf;
    static Object[] wg;
    static int wh;
    static Object[] wi;
    static int wj;

    public SimpleArrayMap() {
        this.vM = ContainerHelpers.EMPTY_INTS;
        this.mArray = ContainerHelpers.vT;
        this.mSize = 0;
    }

    public SimpleArrayMap(int v) {
    }

    public SimpleArrayMap(SimpleArrayMap simpleArrayMap0) {
        if(simpleArrayMap0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(simpleArrayMap0);
        }
    }

    private void Illllllll(int v) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object[] arr_object, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleArrayMap simpleArrayMap0) {
        int v = simpleArrayMap0.mSize;
        this.ensureCapacity(this.mSize + v);
        if(this.mSize != 0) {
            for(int v1 = 0; v1 < v; ++v1) {
                this.put(simpleArrayMap0.keyAt(v1), simpleArrayMap0.valueAt(v1));
            }
        }
        else if(v > 0) {
            System.arraycopy(simpleArrayMap0.vM, 0, this.vM, 0, v);
            System.arraycopy(simpleArrayMap0.mArray, 0, this.mArray, 0, v << 1);
            this.mSize = v;
            return;
        }
    }

    int aV() {
    }

    public void clear() {
    }

    public boolean containsKey(Object object0) {
    }

    public boolean containsValue(Object object0) {
    }

    public void ensureCapacity(int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Object get(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    int indexOf(Object object0, int v) {
    }

    public int indexOfKey(Object object0) {
    }

    int indexOfValue(Object object0) {
    }

    public boolean isEmpty() {
    }

    public Object keyAt(int v) {
    }

    public Object put(Object object0, Object object1) {
    }

    public Object remove(Object object0) {
    }

    public Object removeAt(int v) {
    }

    public Object setValueAt(int v, Object object0) {
    }

    public int size() {
    }

    @Override
    public String toString() {
    }

    public Object valueAt(int v) {
    }
}

