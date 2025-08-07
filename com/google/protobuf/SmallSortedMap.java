package com.google.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

class SmallSortedMap extends AbstractMap {
    class DescendingEntryIterator implements Iterator {
        private Iterator lazyOverflowIterator;
        private int pos;

        private DescendingEntryIterator(SmallSortedMap smallSortedMap0) {
        }

        DescendingEntryIterator(SmallSortedMap smallSortedMap0, com.google.protobuf.SmallSortedMap.1 smallSortedMap$10) {
        }

        private Iterator getOverflowIterator() {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        public Map.Entry next() {
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    class DescendingEntrySet extends EntrySet {
        private DescendingEntrySet() {
            super(smallSortedMap0, null);
        }

        DescendingEntrySet(SmallSortedMap smallSortedMap0, com.google.protobuf.SmallSortedMap.1 smallSortedMap$10) {
        }

        @Override  // com.google.protobuf.SmallSortedMap$EntrySet
        public Iterator iterator() {
        }
    }

    static class EmptySet {
        private static final Iterable ITERABLE;
        private static final Iterator ITERATOR;

        static {
            EmptySet.ITERATOR = new Iterator() {
                @Override
                public boolean hasNext() {
                }

                @Override
                public Object next() {
                }

                @Override
                public void remove() {
                }
            };
            EmptySet.ITERABLE = new Iterable() {
                @Override
                public Iterator iterator() {
                }
            };
        }

        static Iterator access$1000() {
        }

        static Iterable iterable() {
            return EmptySet.ITERABLE;
        }
    }

    class Entry implements Comparable, Map.Entry {
        private final Comparable key;
        private Object value;

        Entry(Comparable comparable0, Object object0) {
            this.key = comparable0;
            this.value = object0;
        }

        Entry(Map.Entry map$Entry0) {
            this(((Comparable)map$Entry0.getKey()), map$Entry0.getValue());
        }

        public int compareTo(Entry smallSortedMap$Entry0) {
            return this.getKey().compareTo(smallSortedMap$Entry0.getKey());
        }

        @Override
        public int compareTo(Object object0) {
            return this.compareTo(((Entry)object0));
        }

        private boolean equals(Object object0, Object object1) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public Comparable getKey() {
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
            return this.key + "=" + this.value;
        }
    }

    class EntryIterator implements Iterator {
        private Iterator lazyOverflowIterator;
        private boolean nextCalledBeforeRemove;
        private int pos;

        private EntryIterator(SmallSortedMap smallSortedMap0) {
        }

        EntryIterator(SmallSortedMap smallSortedMap0, com.google.protobuf.SmallSortedMap.1 smallSortedMap$10) {
        }

        private Iterator getOverflowIterator() {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
            return this.next();
        }

        public Map.Entry next() {
        }

        @Override
        public void remove() {
            if(this.nextCalledBeforeRemove) {
                this.nextCalledBeforeRemove = false;
                SmallSortedMap.access$300(SmallSortedMap.this);
                if(this.pos < SmallSortedMap.access$600(SmallSortedMap.this).size()) {
                    int v = this.pos;
                    this.pos = v - 1;
                    SmallSortedMap.access$800(SmallSortedMap.this, v);
                    return;
                }
                this.getOverflowIterator().remove();
                return;
            }
            throw new IllegalStateException("remove() was called before next()");
        }
    }

    class EntrySet extends AbstractSet {
        private EntrySet(SmallSortedMap smallSortedMap0) {
        }

        EntrySet(SmallSortedMap smallSortedMap0, com.google.protobuf.SmallSortedMap.1 smallSortedMap$10) {
        }

        @Override
        public boolean add(Object object0) {
        }

        public boolean add(Map.Entry map$Entry0) {
        }

        @Override
        public void clear() {
        }

        @Override
        public boolean contains(Object object0) {
            Object object1 = ((Map.Entry)object0).getKey();
            Object object2 = SmallSortedMap.this.get(object1);
            Object object3 = ((Map.Entry)object0).getValue();
            return object2 == object3 || object2 != null && (object2.equals(object3));
        }

        @Override
        public Iterator iterator() {
        }

        @Override
        public boolean remove(Object object0) {
        }

        @Override
        public int size() {
        }
    }

    private List entryList;
    private boolean isImmutable;
    private volatile DescendingEntrySet lazyDescendingEntrySet;
    private volatile EntrySet lazyEntrySet;
    private final int maxArraySize;
    private Map overflowEntries;
    private Map overflowEntriesDescending;

    private SmallSortedMap(int v) {
    }

    SmallSortedMap(int v, com.google.protobuf.SmallSortedMap.1 smallSortedMap$10) {
    }

    static void access$300(SmallSortedMap smallSortedMap0) {
        smallSortedMap0.checkMutable();
    }

    static List access$600(SmallSortedMap smallSortedMap0) {
    }

    static Map access$700(SmallSortedMap smallSortedMap0) {
    }

    static Object access$800(SmallSortedMap smallSortedMap0, int v) {
    }

    static Map access$900(SmallSortedMap smallSortedMap0) {
    }

    private int binarySearchInArray(Comparable comparable0) {
    }

    private void checkMutable() {
        if(!this.isImmutable) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean containsKey(Object object0) {
    }

    Set descendingEntrySet() {
    }

    private void ensureEntryArrayMutable() {
    }

    @Override
    public Set entrySet() {
        if(this.lazyEntrySet == null) {
            this.lazyEntrySet = new EntrySet(this, null);
        }
        return this.lazyEntrySet;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public Object get(Object object0) {
    }

    public Map.Entry getArrayEntryAt(int v) {
    }

    public int getNumArrayEntries() {
    }

    public int getNumOverflowEntries() {
    }

    public Iterable getOverflowEntries() {
    }

    Iterable getOverflowEntriesDescending() {
    }

    private SortedMap getOverflowEntriesMutable() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isImmutable() {
    }

    public void makeImmutable() {
    }

    static SmallSortedMap newFieldMap(int v) {

        final class com.google.protobuf.SmallSortedMap.1 extends SmallSortedMap {
            com.google.protobuf.SmallSortedMap.1(int v) {
            }

            @Override  // com.google.protobuf.SmallSortedMap
            public void makeImmutable() {
            }

            @Override  // com.google.protobuf.SmallSortedMap
            public Object put(Object object0, Object object1) {
            }
        }

    }

    static SmallSortedMap newInstanceForTest(int v) {
        return new SmallSortedMap(v);
    }

    public Object put(Comparable comparable0, Object object0) {
        this.checkMutable();
        int v = this.binarySearchInArray(comparable0);
        if(v >= 0) {
            return ((Entry)this.entryList.get(v)).setValue(object0);
        }
        this.ensureEntryArrayMutable();
        if(-(v + 1) >= this.maxArraySize) {
            return this.getOverflowEntriesMutable().put(comparable0, object0);
        }
        int v1 = this.maxArraySize;
        if(this.entryList.size() == v1) {
            Entry smallSortedMap$Entry0 = (Entry)this.entryList.remove(v1 - 1);
            this.getOverflowEntriesMutable().put(smallSortedMap$Entry0.getKey(), smallSortedMap$Entry0.getValue());
        }
        this.entryList.add(-(v + 1), new Entry(this, comparable0, object0));
        return null;
    }

    @Override
    public Object put(Object object0, Object object1) {
    }

    @Override
    public Object remove(Object object0) {
        this.checkMutable();
        int v = this.binarySearchInArray(((Comparable)object0));
        if(v >= 0) {
            return this.removeArrayEntryAt(v);
        }
        return this.overflowEntries.isEmpty() ? null : this.overflowEntries.remove(((Comparable)object0));
    }

    private Object removeArrayEntryAt(int v) {
    }

    @Override
    public int size() {
    }
}

