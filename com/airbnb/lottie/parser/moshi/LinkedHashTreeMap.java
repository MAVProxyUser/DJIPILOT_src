package com.airbnb.lottie.parser.moshi;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

final class LinkedHashTreeMap extends AbstractMap implements Serializable {
    static final class AvlBuilder {
        private Node bjY;
        private int leavesSkipped;
        private int leavesToSkip;
        private int size;

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node linkedHashTreeMap$Node0) {
        }

        void reset(int v) {
            this.leavesToSkip = Integer.highestOneBit(v) * 2 - 1 - v;
            this.size = 0;
            this.leavesSkipped = 0;
            this.bjY = null;
        }

        Node wE() {
        }
    }

    static class AvlIterator {
        private Node bjZ;

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node linkedHashTreeMap$Node0) {
        }

        public Node wF() {
        }
    }

    final class EntrySet extends AbstractSet {
        final LinkedHashTreeMap bka;

        EntrySet(LinkedHashTreeMap linkedHashTreeMap0) {
        }

        @Override
        public void clear() {
        }

        @Override
        public boolean contains(Object object0) {
        }

        @Override
        public Iterator iterator() {

            class com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.EntrySet.1 extends LinkedTreeMapIterator {
                final EntrySet bkb;

                com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.EntrySet.1() {
                    EntrySet.this = linkedHashTreeMap$EntrySet0;
                    super(linkedHashTreeMap$EntrySet0.bka);
                }

                @Override
                public Object next() {
                }

                public Map.Entry next() {
                }
            }

        }

        @Override
        public boolean remove(Object object0) {
            if(!(object0 instanceof Map.Entry)) {
                return false;
            }
            Node linkedHashTreeMap$Node0 = this.bka.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Map.Entry)object0));
            if(linkedHashTreeMap$Node0 == null) {
                return false;
            }
            this.bka.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linkedHashTreeMap$Node0, true);
            return true;
        }

        @Override
        public int size() {
        }
    }

    final class KeySet extends AbstractSet {
        final LinkedHashTreeMap bka;

        KeySet(LinkedHashTreeMap linkedHashTreeMap0) {
        }

        @Override
        public void clear() {
        }

        @Override
        public boolean contains(Object object0) {
        }

        @Override
        public Iterator iterator() {
            return new LinkedTreeMapIterator() {
                final KeySet bkc;

                {
                    KeySet.this = linkedHashTreeMap$KeySet0;
                    super(linkedHashTreeMap$KeySet0.bka);
                }

                @Override
                public Object next() {
                }
            };
        }

        @Override
        public boolean remove(Object object0) {
        }

        @Override
        public int size() {
        }
    }

    abstract class LinkedTreeMapIterator implements Iterator {
        final LinkedHashTreeMap bka;
        Node bkd;
        Node bke;
        int expectedModCount;

        LinkedTreeMapIterator(LinkedHashTreeMap linkedHashTreeMap0) {
        }

        @Override
        public final boolean hasNext() {
        }

        @Override
        public final void remove() {
        }

        final Node wG() {
        }
    }

    static final class Node implements Map.Entry {
        Node bkd;
        Node bkf;
        Node bkg;
        Node bkh;
        Node bki;
        final int hash;
        int height;
        final Object key;
        Object value;

        Node() {
        }

        Node(Node linkedHashTreeMap$Node0, Object object0, int v, Node linkedHashTreeMap$Node1, Node linkedHashTreeMap$Node2) {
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
        public int hashCode() {
        }

        @Override
        public Object setValue(Object object0) {
        }

        @Override
        public String toString() {
        }

        public Node wH() {
        }

        public Node wI() {
        }
    }

    static final boolean $assertionsDisabled;
    private static final Comparator NATURAL_ORDER;
    Comparator comparator;
    private EntrySet entrySet;
    final Node header;
    private KeySet keySet;
    int modCount;
    int size;
    Node[] table;
    int threshold;

    static {
    }

    LinkedHashTreeMap() {
    }

    LinkedHashTreeMap(Comparator comparator0) {
    }

    Node Kk(Object object0) {
    }

    Node Kkk(Object object0) {
    }

    Node Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node linkedHashTreeMap$Node0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node linkedHashTreeMap$Node0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node linkedHashTreeMap$Node0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node linkedHashTreeMap$Node0, Node linkedHashTreeMap$Node1) {
    }

    static Node[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node[] arr_linkedHashTreeMap$Node) {
    }

    Node Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map.Entry map$Entry0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node linkedHashTreeMap$Node0, boolean z) {
    }

    @Override
    public void clear() {
        Arrays.fill(this.table, null);
        this.size = 0;
        ++this.modCount;
        Node linkedHashTreeMap$Node0 = this.header;
        for(Node linkedHashTreeMap$Node1 = linkedHashTreeMap$Node0.bkd; linkedHashTreeMap$Node1 != linkedHashTreeMap$Node0; linkedHashTreeMap$Node1 = linkedHashTreeMap$Node2) {
            Node linkedHashTreeMap$Node2 = linkedHashTreeMap$Node1.bkd;
            linkedHashTreeMap$Node1.bki = null;
            linkedHashTreeMap$Node1.bkd = null;
        }
        linkedHashTreeMap$Node0.bki = linkedHashTreeMap$Node0;
        linkedHashTreeMap$Node0.bkd = linkedHashTreeMap$Node0;
    }

    @Override
    public boolean containsKey(Object object0) {
    }

    private void doubleCapacity() {
    }

    @Override
    public Set entrySet() {
    }

    private boolean equal(Object object0, Object object1) {
    }

    @Override
    public Object get(Object object0) {
    }

    @Override
    public Set keySet() {
    }

    @Override
    public Object put(Object object0, Object object1) {
        if(object0 != null) {
            Node linkedHashTreeMap$Node0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, true);
            Object object2 = linkedHashTreeMap$Node0.value;
            linkedHashTreeMap$Node0.value = object1;
            return object2;
        }
        throw new NullPointerException("key == null");
    }

    @Override
    public Object remove(Object object0) {
    }

    private static int secondaryHash(int v) {
    }

    @Override
    public int size() {
    }

    private Object writeReplace() throws ObjectStreamException {
    }

    class com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.1 implements Comparator {
        public int compare(Comparable comparable0, Comparable comparable1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
            return this.compare(((Comparable)object0), ((Comparable)object1));
        }
    }

}

