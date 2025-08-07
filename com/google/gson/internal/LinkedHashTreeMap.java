package com.google.gson.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public final class LinkedHashTreeMap extends AbstractMap implements Serializable {
    static final class AvlBuilder {
        private int leavesSkipped;
        private int leavesToSkip;
        private int size;
        private Node stack;

        void add(Node linkedHashTreeMap$Node0) {
        }

        void reset(int v) {
        }

        Node root() {
        }
    }

    static class AvlIterator {
        private Node stackTop;

        public Node next() {
        }

        void reset(Node linkedHashTreeMap$Node0) {
        }
    }

    final class EntrySet extends AbstractSet {
        EntrySet(LinkedHashTreeMap linkedHashTreeMap0) {
        }

        @Override
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override
        public boolean contains(Object object0) {
        }

        @Override
        public Iterator iterator() {

            class com.google.gson.internal.LinkedHashTreeMap.EntrySet.1 extends LinkedTreeMapIterator {
                com.google.gson.internal.LinkedHashTreeMap.EntrySet.1(EntrySet linkedHashTreeMap$EntrySet0) {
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
        }

        @Override
        public int size() {
        }
    }

    final class KeySet extends AbstractSet {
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

            class com.google.gson.internal.LinkedHashTreeMap.KeySet.1 extends LinkedTreeMapIterator {
                com.google.gson.internal.LinkedHashTreeMap.KeySet.1() {
                    KeySet.this = linkedHashTreeMap$KeySet0;
                    super(LinkedHashTreeMap.this);
                }

                @Override
                public Object next() {
                }
            }

        }

        @Override
        public boolean remove(Object object0) {
        }

        @Override
        public int size() {
        }
    }

    abstract class LinkedTreeMapIterator implements Iterator {
        int expectedModCount;
        Node lastReturned;
        Node next;

        LinkedTreeMapIterator(LinkedHashTreeMap linkedHashTreeMap0) {
        }

        @Override
        public final boolean hasNext() {
        }

        final Node nextNode() {
        }

        @Override
        public final void remove() {
            Node linkedHashTreeMap$Node0 = this.lastReturned;
            if(linkedHashTreeMap$Node0 != null) {
                LinkedHashTreeMap.this.removeInternal(linkedHashTreeMap$Node0, true);
                this.lastReturned = null;
                this.expectedModCount = LinkedHashTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }
    }

    static final class Node implements Map.Entry {
        final int hash;
        int height;
        final Object key;
        Node left;
        Node next;
        Node parent;
        Node prev;
        Node right;
        Object value;

        Node() {
            this.key = null;
            this.hash = -1;
            this.prev = this;
            this.next = this;
        }

        Node(Node linkedHashTreeMap$Node0, Object object0, int v, Node linkedHashTreeMap$Node1, Node linkedHashTreeMap$Node2) {
            this.parent = linkedHashTreeMap$Node0;
            this.key = object0;
            this.hash = v;
            this.height = 1;
            this.next = linkedHashTreeMap$Node1;
            this.prev = linkedHashTreeMap$Node2;
            linkedHashTreeMap$Node2.next = this;
            linkedHashTreeMap$Node1.prev = this;
        }

        @Override
        public boolean equals(Object object0) {
        }

        public Node first() {
            Node linkedHashTreeMap$Node0 = this.left;
            Node linkedHashTreeMap$Node1 = this;
            while(linkedHashTreeMap$Node0 != null) {
                linkedHashTreeMap$Node1 = linkedHashTreeMap$Node0;
                linkedHashTreeMap$Node0 = linkedHashTreeMap$Node0.left;
            }
            return linkedHashTreeMap$Node1;
        }

        @Override
        public Object getKey() {
        }

        @Override
        public Object getValue() {
            return this.value;
        }

        @Override
        public int hashCode() {
        }

        public Node last() {
        }

        @Override
        public Object setValue(Object object0) {
        }

        @Override
        public String toString() {
            return this.key + "=" + this.value;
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
        LinkedHashTreeMap.NATURAL_ORDER = new Comparator() {
            public int compare(Comparable comparable0, Comparable comparable1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        };
    }

    public LinkedHashTreeMap() {
    }

    public LinkedHashTreeMap(Comparator comparator0) {
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.findByObject(object0) != null;
    }

    private void doubleCapacity() {
    }

    static Node[] doubleCapacity(Node[] arr_linkedHashTreeMap$Node) {
    }

    @Override
    public Set entrySet() {
    }

    private boolean equal(Object object0, Object object1) {
    }

    Node find(Object object0, boolean z) {
    }

    Node findByEntry(Map.Entry map$Entry0) {
    }

    Node findByObject(Object object0) {
    }

    @Override
    public Object get(Object object0) {
    }

    @Override
    public Set keySet() {
    }

    @Override
    public Object put(Object object0, Object object1) {
    }

    private void rebalance(Node linkedHashTreeMap$Node0, boolean z) {
        while(linkedHashTreeMap$Node0 != null) {
            Node linkedHashTreeMap$Node1 = linkedHashTreeMap$Node0.left;
            Node linkedHashTreeMap$Node2 = linkedHashTreeMap$Node0.right;
            int v = 0;
            int v1 = linkedHashTreeMap$Node1 == null ? 0 : linkedHashTreeMap$Node1.height;
            int v2 = linkedHashTreeMap$Node2 == null ? 0 : linkedHashTreeMap$Node2.height;
            int v3 = v1 - v2;
            if(v3 == -2) {
                Node linkedHashTreeMap$Node3 = linkedHashTreeMap$Node2.left;
                int v4 = linkedHashTreeMap$Node2.right == null ? 0 : linkedHashTreeMap$Node2.right.height;
                if(linkedHashTreeMap$Node3 != null) {
                    v = linkedHashTreeMap$Node3.height;
                }
                switch(v - v4) {
                    case -1: {
                        this.rotateLeft(linkedHashTreeMap$Node0);
                        break;
                    }
                    case 0: {
                        if(z) {
                            this.rotateRight(linkedHashTreeMap$Node2);
                            this.rotateLeft(linkedHashTreeMap$Node0);
                            break;
                        }
                        this.rotateLeft(linkedHashTreeMap$Node0);
                        break;
                    }
                    default: {
                        this.rotateRight(linkedHashTreeMap$Node2);
                        this.rotateLeft(linkedHashTreeMap$Node0);
                        break;
                    }
                }
                if(z) {
                    return;
                }
            }
            else {
                switch(v3) {
                    case 0: {
                        goto label_29;
                    }
                    case 2: {
                        goto label_32;
                    }
                }
                linkedHashTreeMap$Node0.height = Math.max(v1, v2) + 1;
                if(!z) {
                    return;
                }
                linkedHashTreeMap$Node0 = linkedHashTreeMap$Node0.parent;
                continue;
            label_29:
                linkedHashTreeMap$Node0.height = v1 + 1;
                if(z) {
                    return;
                label_32:
                    Node linkedHashTreeMap$Node4 = linkedHashTreeMap$Node1.left;
                    int v5 = linkedHashTreeMap$Node1.right == null ? 0 : linkedHashTreeMap$Node1.right.height;
                    if(linkedHashTreeMap$Node4 != null) {
                        v = linkedHashTreeMap$Node4.height;
                    }
                    switch(v - v5) {
                        case 0: {
                            if(z) {
                                this.rotateLeft(linkedHashTreeMap$Node1);
                                this.rotateRight(linkedHashTreeMap$Node0);
                                break;
                            }
                            this.rotateRight(linkedHashTreeMap$Node0);
                            break;
                        }
                        case 1: {
                            this.rotateRight(linkedHashTreeMap$Node0);
                            break;
                        }
                        default: {
                            this.rotateLeft(linkedHashTreeMap$Node1);
                            this.rotateRight(linkedHashTreeMap$Node0);
                            break;
                        }
                    }
                    if(z) {
                        return;
                    }
                }
            }
            linkedHashTreeMap$Node0 = linkedHashTreeMap$Node0.parent;
            continue;
        }
    }

    @Override
    public Object remove(Object object0) {
    }

    void removeInternal(Node linkedHashTreeMap$Node0, boolean z) {
    }

    Node removeInternalByKey(Object object0) {
    }

    private void replaceInParent(Node linkedHashTreeMap$Node0, Node linkedHashTreeMap$Node1) {
    }

    private void rotateLeft(Node linkedHashTreeMap$Node0) {
    }

    private void rotateRight(Node linkedHashTreeMap$Node0) {
        Node linkedHashTreeMap$Node1 = linkedHashTreeMap$Node0.left;
        Node linkedHashTreeMap$Node2 = linkedHashTreeMap$Node0.right;
        Node linkedHashTreeMap$Node3 = linkedHashTreeMap$Node1.left;
        Node linkedHashTreeMap$Node4 = linkedHashTreeMap$Node1.right;
        linkedHashTreeMap$Node0.left = linkedHashTreeMap$Node4;
        if(linkedHashTreeMap$Node4 != null) {
            linkedHashTreeMap$Node4.parent = linkedHashTreeMap$Node0;
        }
        this.replaceInParent(linkedHashTreeMap$Node0, linkedHashTreeMap$Node1);
        linkedHashTreeMap$Node1.right = linkedHashTreeMap$Node0;
        linkedHashTreeMap$Node0.parent = linkedHashTreeMap$Node1;
        int v = 0;
        linkedHashTreeMap$Node0.height = Math.max((linkedHashTreeMap$Node2 == null ? 0 : linkedHashTreeMap$Node2.height), (linkedHashTreeMap$Node4 == null ? 0 : linkedHashTreeMap$Node4.height)) + 1;
        int v1 = linkedHashTreeMap$Node0.height;
        if(linkedHashTreeMap$Node3 != null) {
            v = linkedHashTreeMap$Node3.height;
        }
        linkedHashTreeMap$Node1.height = Math.max(v1, v) + 1;
    }

    private static int secondaryHash(int v) {
        int v1 = v ^ (v >>> 20 ^ v >>> 12);
        return v1 >>> 4 ^ (v1 >>> 7 ^ v1);
    }

    @Override
    public int size() {
        return this.size;
    }

    private Object writeReplace() throws ObjectStreamException {
    }
}

