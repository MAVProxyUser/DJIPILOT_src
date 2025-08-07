package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

abstract class MapCollections {
    final class ArrayIterator implements Iterator {
        int mIndex;
        int mSize;
        final int wb;
        boolean wc;
        final MapCollections wd;

        ArrayIterator(MapCollections mapCollections0, int v) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        @Override
        public void remove() {
        }
    }

    final class EntrySet implements Set {
        final MapCollections wd;

        @Override
        public boolean add(Object object0) {
        }

        public boolean add(Map.Entry map$Entry0) {
        }

        @Override
        public boolean addAll(Collection collection0) {
            int v = MapCollections.this.aS();
            for(Object object0: collection0) {
                Object object1 = ((Map.Entry)object0).getKey();
                Object object2 = ((Map.Entry)object0).getValue();
                MapCollections.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object1, object2);
            }
            return v != MapCollections.this.aS();
        }

        @Override
        public void clear() {
        }

        @Override
        public boolean contains(Object object0) {
        }

        @Override
        public boolean containsAll(Collection collection0) {
            for(Object object0: collection0) {
                if(this.contains(object0)) {
                    continue;
                }
                return false;
            }
            return true;
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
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
            throw new UnsupportedOperationException();
        }

        @Override
        public boolean retainAll(Collection collection0) {
            throw new UnsupportedOperationException();
        }

        @Override
        public int size() {
            return MapCollections.this.aS();
        }

        @Override
        public Object[] toArray() {
        }

        @Override
        public Object[] toArray(Object[] arr_object) {
        }
    }

    final class KeySet implements Set {
        final MapCollections wd;

        KeySet(MapCollections mapCollections0) {
        }

        @Override
        public boolean add(Object object0) {
        }

        @Override
        public boolean addAll(Collection collection0) {
        }

        @Override
        public void clear() {
            this.wd.aU();
        }

        @Override
        public boolean contains(Object object0) {
        }

        @Override
        public boolean containsAll(Collection collection0) {
        }

        @Override
        public boolean equals(Object object0) {
            return MapCollections.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, object0);
        }

        @Override
        public int hashCode() {
        }

        @Override
        public boolean isEmpty() {
        }

        @Override
        public Iterator iterator() {
            return new ArrayIterator(this.wd, 0);
        }

        @Override
        public boolean remove(Object object0) {
            int v = this.wd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0);
            if(v >= 0) {
                this.wd.Illlllllll(v);
                return true;
            }
            return false;
        }

        @Override
        public boolean removeAll(Collection collection0) {
            return MapCollections.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.wd.aT(), collection0);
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
            return this.wd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_object, 0);
        }
    }

    final class MapIterator implements Iterator, Map.Entry {
        int mIndex;
        int qa;
        final MapCollections wd;
        boolean we;

        MapIterator(MapCollections mapCollections0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public Object getKey() {
        }

        @Override
        public Object getValue() {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public Object next() {
        }

        public Map.Entry next() {
        }

        @Override
        public void remove() {
            if(this.we) {
                this.wd.Illlllllll(this.mIndex);
                --this.mIndex;
                --this.qa;
                this.we = false;
                return;
            }
            throw new IllegalStateException();
        }

        @Override
        public Object setValue(Object object0) {
            if(this.we) {
                return this.wd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mIndex, object0);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override
        public String toString() {
            return this.getKey() + "=" + this.getValue();
        }
    }

    final class ValuesCollection implements Collection {
        final MapCollections wd;

        ValuesCollection(MapCollections mapCollections0) {
        }

        @Override
        public boolean add(Object object0) {
        }

        @Override
        public boolean addAll(Collection collection0) {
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
        }
    }

    EntrySet vY;
    KeySet vZ;
    ValuesCollection wa;

    public Object[] IIlllllllll(int v) {
        int v1 = this.aS();
        Object[] arr_object = new Object[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_object[v2] = this.Wwwwwwwwwwwwwwwwww(v2, v);
        }
        return arr_object;
    }

    protected abstract void Illlllllll(int arg1);

    protected abstract Object Wwwwwwwwwwwwwwwwww(int arg1, int arg2);

    protected abstract int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1);

    protected abstract int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1);

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Collection collection0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Collection collection0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Object arg2);

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Collection collection0) {
        for(Object object0: collection0) {
            if(map0.containsKey(object0)) {
                continue;
            }
            return false;
        }
        return true;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Set set0, Object object0) {
    }

    protected abstract Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Object arg2);

    public Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v) {
    }

    protected abstract int aS();

    protected abstract Map aT();

    protected abstract void aU();

    public Set bb() {
    }

    public Set bc() {
        if(this.vZ == null) {
            this.vZ = new KeySet(this);
        }
        return this.vZ;
    }

    public Collection bd() {
    }
}

