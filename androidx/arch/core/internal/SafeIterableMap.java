package androidx.arch.core.internal;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.WeakHashMap;

public class SafeIterableMap implements Iterable {
    static class AscendingIterator extends ListIterator {
        AscendingIterator(Entry safeIterableMap$Entry0, Entry safeIterableMap$Entry1) {
        }

        @Override  // androidx.arch.core.internal.SafeIterableMap$ListIterator
        Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry safeIterableMap$Entry0) {
        }

        @Override  // androidx.arch.core.internal.SafeIterableMap$ListIterator
        Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry safeIterableMap$Entry0) {
        }
    }

    static class DescendingIterator extends ListIterator {
        DescendingIterator(Entry safeIterableMap$Entry0, Entry safeIterableMap$Entry1) {
        }

        @Override  // androidx.arch.core.internal.SafeIterableMap$ListIterator
        Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry safeIterableMap$Entry0) {
        }

        @Override  // androidx.arch.core.internal.SafeIterableMap$ListIterator
        Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry safeIterableMap$Entry0) {
        }
    }

    static class Entry implements Map.Entry {
        final Object mValue;
        final Object uJ;
        Entry uK;
        Entry uL;

        Entry(Object object0, Object object1) {
        }

        @Override
        public boolean equals(Object object0) {
            if(object0 == this) {
                return true;
            }
            return !(object0 instanceof Entry) ? false : (this.uJ.equals(((Entry)object0).uJ)) && (this.mValue.equals(((Entry)object0).mValue));
        }

        @Override
        public Object getKey() {
        }

        @Override
        public Object getValue() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public Object setValue(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    public class IteratorWithAdditions implements SupportRemove, Iterator {
        private Entry uM;
        private boolean uN;
        final SafeIterableMap uO;

        IteratorWithAdditions(SafeIterableMap safeIterableMap0) {
        }

        @Override  // androidx.arch.core.internal.SafeIterableMap$SupportRemove
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry safeIterableMap$Entry0) {
            Entry safeIterableMap$Entry1 = this.uM;
            if(safeIterableMap$Entry0 == safeIterableMap$Entry1) {
                this.uM = safeIterableMap$Entry1.uL;
                this.uN = this.uM == null;
            }
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        public Map.Entry next() {
        }
    }

    static abstract class ListIterator implements SupportRemove, Iterator {
        Entry uK;
        Entry uP;

        ListIterator(Entry safeIterableMap$Entry0, Entry safeIterableMap$Entry1) {
            this.uP = safeIterableMap$Entry1;
            this.uK = safeIterableMap$Entry0;
        }

        @Override  // androidx.arch.core.internal.SafeIterableMap$SupportRemove
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry safeIterableMap$Entry0) {
        }

        abstract Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry arg1);

        abstract Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry arg1);

        private Entry aK() {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        public Map.Entry next() {
            Map.Entry map$Entry0 = this.uK;
            this.uK = this.aK();
            return map$Entry0;
        }
    }

    interface SupportRemove {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Entry arg1);
    }

    private int mSize;
    Entry uG;
    private Entry uH;
    private WeakHashMap uI;

    protected Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
    }

    protected Entry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
    }

    public IteratorWithAdditions aH() {
    }

    public Map.Entry aI() {
    }

    public Map.Entry aJ() {
    }

    public Iterator descendingIterator() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public Iterator iterator() {
    }

    public Object putIfAbsent(Object object0, Object object1) {
    }

    public Object remove(Object object0) {
    }

    public int size() {
        return this.mSize;
    }

    @Override
    public String toString() {
    }
}

