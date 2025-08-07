package androidx.collection;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class ArraySet implements Collection, Set {
    private static final boolean DEBUG;
    private static final String TAG;
    Object[] mArray;
    int mSize;
    private MapCollections vC;
    private static final int[] vE;
    private static final Object[] vF;
    private static final int vG;
    private static final int vH;
    private static Object[] vI;
    private static int vJ;
    private static Object[] vK;
    private static int vL;
    private int[] vM;

    static {
    }

    public ArraySet() {
    }

    public ArraySet(int v) {
        if(v == 0) {
            this.vM = ArraySet.vE;
            this.mArray = ArraySet.vF;
        }
        else {
            this.Illllllll(v);
        }
        this.mSize = 0;
    }

    public ArraySet(ArraySet arraySet0) {
    }

    public ArraySet(Collection collection0) {
    }

    private void Illllllll(int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArraySet arraySet0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Object[] arr_object, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArraySet arraySet0) {
    }

    private MapCollections aR() {

        class androidx.collection.ArraySet.1 extends MapCollections {
            final ArraySet vN;

            androidx.collection.ArraySet.1() {
                ArraySet.this = arraySet0;
                super();
            }

            @Override  // androidx.collection.MapCollections
            protected void Illlllllll(int v) {
            }

            @Override  // androidx.collection.MapCollections
            protected Object Wwwwwwwwwwwwwwwwww(int v, int v1) {
            }

            @Override  // androidx.collection.MapCollections
            protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
            }

            @Override  // androidx.collection.MapCollections
            protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
            }

            @Override  // androidx.collection.MapCollections
            protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
            }

            @Override  // androidx.collection.MapCollections
            protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
                throw new UnsupportedOperationException("not a map");
            }

            @Override  // androidx.collection.MapCollections
            protected int aS() {
                return ArraySet.this.mSize;
            }

            @Override  // androidx.collection.MapCollections
            protected Map aT() {
            }

            @Override  // androidx.collection.MapCollections
            protected void aU() {
                ArraySet.this.clear();
            }
        }

    }

    private int aV() {
        int v = this.mSize;
        if(v == 0) {
            return -1;
        }
        int v1 = ContainerHelpers.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.vM, v, 0);
        if(v1 < 0) {
            return v1;
        }
        if(this.mArray[v1] == null) {
            return v1;
        }
        int v2;
        for(v2 = v1 + 1; v2 < v && this.vM[v2] == 0; ++v2) {
            if(this.mArray[v2] == null) {
                return v2;
            }
        }
        for(int v3 = v1 - 1; v3 >= 0 && this.vM[v3] == 0; --v3) {
            if(this.mArray[v3] == null) {
                return v3;
            }
        }
        return ~v2;
    }

    @Override
    public boolean add(Object object0) {
        int v1;
        int v;
        if(object0 == null) {
            v = this.aV();
            v1 = 0;
        }
        else {
            int v2 = object0.hashCode();
            v1 = v2;
            v = this.indexOf(object0, v2);
        }
        if(v >= 0) {
            return false;
        }
        int v3 = this.mSize;
        if(v3 >= this.vM.length) {
            int v4 = 4;
            if(v3 >= 8) {
                v4 = (v3 >> 1) + v3;
            }
            else if(v3 >= 4) {
                v4 = 8;
            }
            int[] arr_v = this.vM;
            Object[] arr_object = this.mArray;
            this.Illllllll(v4);
            int[] arr_v1 = this.vM;
            if(arr_v1.length > 0) {
                System.arraycopy(arr_v, 0, arr_v1, 0, arr_v.length);
                System.arraycopy(arr_object, 0, this.mArray, 0, arr_object.length);
            }
            ArraySet.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, arr_object, this.mSize);
        }
        int v5 = this.mSize;
        if(~v < v5) {
            System.arraycopy(this.vM, ~v, this.vM, -v, v5 - ~v);
            System.arraycopy(this.mArray, ~v, this.mArray, -v, this.mSize - ~v);
        }
        this.vM[~v] = v1;
        this.mArray[~v] = object0;
        ++this.mSize;
        return true;
    }

    @Override
    public boolean addAll(Collection collection0) {
        this.ensureCapacity(this.mSize + collection0.size());
        int v = 0;
        for(Object object0: collection0) {
            v |= this.add(object0);
        }
        return v != 0;
    }

    public void append(Object object0) {
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean contains(Object object0) {
    }

    @Override
    public boolean containsAll(Collection collection0) {
    }

    public void ensureCapacity(int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    private int indexOf(Object object0, int v) {
    }

    public int indexOf(Object object0) {
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public boolean remove(Object object0) {
    }

    @Override
    public boolean removeAll(Collection collection0) {
    }

    public Object removeAt(int v) {
    }

    @Override
    public boolean retainAll(Collection collection0) {
    }

    @Override
    public int size() {
    }

    @Override
    public Object[] toArray() {
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        if(arr_object.length < this.mSize) {
            arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), this.mSize);
        }
        System.arraycopy(this.mArray, 0, arr_object, 0, this.mSize);
        int v = this.mSize;
        if(arr_object.length > v) {
            arr_object[v] = null;
        }
        return arr_object;
    }

    @Override
    public String toString() {
    }

    public Object valueAt(int v) {
    }
}

