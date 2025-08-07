package androidx.recyclerview.widget;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Comparator;

public class SortedList {
    public static class BatchedCallback extends Callback {
        final Callback aHV;
        private final BatchingListUpdateCallback aHW;

        public BatchedCallback(Callback sortedList$Callback0) {
            this.aHV = sortedList$Callback0;
            this.aHW = new BatchingListUpdateCallback(this.aHV);
        }

        @Override  // androidx.recyclerview.widget.ListUpdateCallback
        public void IIlllllllll(int v, int v1) {
        }

        @Override  // androidx.recyclerview.widget.SortedList$Callback
        public void Illllllllllllll(int v, int v1) {
        }

        @Override  // androidx.recyclerview.widget.ListUpdateCallback
        public void Illlllllllllllll(int v, int v1) {
        }

        @Override  // androidx.recyclerview.widget.ListUpdateCallback
        public void Illllllllllllllll(int v, int v1) {
        }

        @Override  // androidx.recyclerview.widget.SortedList$Callback
        public Object Wwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
            return this.aHV.Wwwwwwwwwwwwwwwwwwwwwwww(object0, object1);
        }

        @Override  // androidx.recyclerview.widget.SortedList$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
        }

        @Override  // androidx.recyclerview.widget.SortedList$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
        }

        @Override  // androidx.recyclerview.widget.SortedList$Callback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
        }

        @Override  // androidx.recyclerview.widget.SortedList$Callback
        public int compare(Object object0, Object object1) {
        }

        public void mM() {
        }
    }

    public static abstract class Callback implements ListUpdateCallback, Comparator {
        public abstract void Illllllllllllll(int arg1, int arg2);

        public Object Wwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
            return null;
        }

        public abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Object arg2);

        public abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Object arg2);

        @Override  // androidx.recyclerview.widget.ListUpdateCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
        }

        @Override
        public abstract int compare(Object arg1, Object arg2);
    }

    public static final int INVALID_POSITION;
    private static final int MIN_CAPACITY;
    private final Class aAn;
    private static final int aHL;
    private static final int aHM;
    private static final int aHN;
    private static final int aHO;
    private Object[] aHP;
    private int aHQ;
    private int aHR;
    private int aHS;
    private Callback aHT;
    private BatchedCallback aHU;
    Object[] mData;
    private int mSize;

    public SortedList(Class class0, Callback sortedList$Callback0) {
    }

    public SortedList(Class class0, Callback sortedList$Callback0, int v) {
    }

    private void Kkkkkkkk(Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwww(int v, boolean z) {
        System.arraycopy(this.mData, v + 1, this.mData, v, this.mSize - v - 1);
        --this.mSize;
        this.mData[this.mSize] = null;
        if(z) {
            this.aHT.Illlllllllllllll(v, 1);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
        int v1 = this.mSize;
        if(v <= v1) {
            Object[] arr_object = this.mData;
            if(v1 == arr_object.length) {
                Object[] arr_object1 = (Object[])Array.newInstance(this.aAn, arr_object.length + 10);
                System.arraycopy(this.mData, 0, arr_object1, 0, v);
                arr_object1[v] = object0;
                System.arraycopy(this.mData, v, arr_object1, v + 1, this.mSize - v);
                this.mData = arr_object1;
            }
            else {
                System.arraycopy(arr_object, v, arr_object, v + 1, v1 - v);
                this.mData[v] = object0;
            }
            ++this.mSize;
            return;
        }
        throw new IndexOutOfBoundsException("cannot add item to " + v + " because size is " + this.mSize);
    }

    private Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, boolean z) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, boolean z) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1, int v2) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object[] arr_object, int v, int v1) {
        while(v < v1) {
            if(this.aHT.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_object[v], object0)) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object[] arr_object, int v, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, boolean z) {
    }

    public int add(Object object0) {
        this.pj();
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, true);
    }

    public void addAll(Collection collection0) {
    }

    public void addAll(Object[] arr_object) {
    }

    public Object by(int v) {
    }

    public void bz(int v) {
    }

    public void clear() {
    }

    public Object get(int v) throws IndexOutOfBoundsException {
    }

    public int indexOf(Object object0) {
    }

    private void pi() {
    }

    private void pj() {
    }

    public void pk() {
    }

    public void pl() {
    }

    public boolean remove(Object object0) {
    }

    public int size() {
    }
}

