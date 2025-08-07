package com.google.gson.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.NoSuchElementException;
import java.util.Set;

public final class LinkedTreeMap extends AbstractMap implements Serializable {
    class EntrySet extends AbstractSet {
        EntrySet(LinkedTreeMap linkedTreeMap0) {
        }

        @Override
        public void clear() {
        }

        @Override
        public boolean contains(Object object0) {
        }

        @Override
        public Iterator iterator() {

            class com.google.gson.internal.LinkedTreeMap.EntrySet.1 extends LinkedTreeMapIterator {
                com.google.gson.internal.LinkedTreeMap.EntrySet.1(EntrySet linkedTreeMap$EntrySet0) {
                }

                @Override
                public Object next() {
                    return this.next();
                }

                public Map.Entry next() {
                    return this.nextNode();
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
        KeySet(LinkedTreeMap linkedTreeMap0) {
        }

        @Override
        public void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override
        public boolean contains(Object object0) {
        }

        @Override
        public Iterator iterator() {

            class com.google.gson.internal.LinkedTreeMap.KeySet.1 extends LinkedTreeMapIterator {
                com.google.gson.internal.LinkedTreeMap.KeySet.1(KeySet linkedTreeMap$KeySet0) {
                }

                @Override
                public Object next() {
                }
            }

        }

        @Override
        public boolean remove(Object object0) {
            return LinkedTreeMap.this.removeInternalByKey(object0) != null;
        }

        @Override
        public int size() {
        }
    }

    abstract class LinkedTreeMapIterator implements Iterator {
        int expectedModCount;
        Node lastReturned;
        Node next;

        LinkedTreeMapIterator(LinkedTreeMap linkedTreeMap0) {
        }

        @Override
        public final boolean hasNext() {
        }

        final Node nextNode() {
            Node linkedTreeMap$Node0 = this.next;
            if(linkedTreeMap$Node0 != LinkedTreeMap.this.header) {
                if(LinkedTreeMap.this.modCount == this.expectedModCount) {
                    this.next = linkedTreeMap$Node0.next;
                    this.lastReturned = linkedTreeMap$Node0;
                    return linkedTreeMap$Node0;
                }
                throw new ConcurrentModificationException();
            }
            throw new NoSuchElementException();
        }

        @Override
        public final void remove() {
            Node linkedTreeMap$Node0 = this.lastReturned;
            if(linkedTreeMap$Node0 != null) {
                LinkedTreeMap.this.removeInternal(linkedTreeMap$Node0, true);
                this.lastReturned = null;
                this.expectedModCount = LinkedTreeMap.this.modCount;
                return;
            }
            throw new IllegalStateException();
        }
    }

    static final class Node implements Map.Entry {
        int height;
        final Object key;
        Node left;
        Node next;
        Node parent;
        Node prev;
        Node right;
        Object value;

        Node() {
        }

        Node(Node linkedTreeMap$Node0, Object object0, Node linkedTreeMap$Node1, Node linkedTreeMap$Node2) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public Node first() {
        }

        @Override
        public Object getKey() {
            return this.key;
        }

        @Override
        public Object getValue() {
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
        }
    }

    static final boolean $assertionsDisabled;
    private static final Comparator NATURAL_ORDER;
    Comparator comparator;
    private EntrySet entrySet;
    final Node header;
    private KeySet keySet;
    int modCount;
    Node root;
    int size;

    static {
    }

    public LinkedTreeMap() {
    }

    public LinkedTreeMap(Comparator comparator0) {
    }

    @Override
    public void clear() {
    }

    @Override
    public boolean containsKey(Object object0) {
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
        Node linkedTreeMap$Node0 = null;
        if(object0 != null) {
            try {
                linkedTreeMap$Node0 = this.find(object0, false);
            }
            catch(ClassCastException unused_ex) {
            }
        }
        return linkedTreeMap$Node0;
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
            Node linkedTreeMap$Node0 = this.find(object0, true);
            Object object2 = linkedTreeMap$Node0.value;
            linkedTreeMap$Node0.value = object1;
            return object2;
        }
        throw new NullPointerException("key == null");
    }

    private void rebalance(Node linkedTreeMap$Node0, boolean z) {
        while(linkedTreeMap$Node0 != null) {
            Node linkedTreeMap$Node1 = linkedTreeMap$Node0.left;
            Node linkedTreeMap$Node2 = linkedTreeMap$Node0.right;
            int v = 0;
            int v1 = linkedTreeMap$Node1 == null ? 0 : linkedTreeMap$Node1.height;
            int v2 = linkedTreeMap$Node2 == null ? 0 : linkedTreeMap$Node2.height;
            int v3 = v1 - v2;
            if(v3 == -2) {
                Node linkedTreeMap$Node3 = linkedTreeMap$Node2.left;
                int v4 = linkedTreeMap$Node2.right == null ? 0 : linkedTreeMap$Node2.right.height;
                if(linkedTreeMap$Node3 != null) {
                    v = linkedTreeMap$Node3.height;
                }
                switch(v - v4) {
                    case -1: {
                        this.rotateLeft(linkedTreeMap$Node0);
                        break;
                    }
                    case 0: {
                        if(z) {
                            this.rotateRight(linkedTreeMap$Node2);
                            this.rotateLeft(linkedTreeMap$Node0);
                            break;
                        }
                        this.rotateLeft(linkedTreeMap$Node0);
                        break;
                    }
                    default: {
                        this.rotateRight(linkedTreeMap$Node2);
                        this.rotateLeft(linkedTreeMap$Node0);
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
                linkedTreeMap$Node0.height = Math.max(v1, v2) + 1;
                if(!z) {
                    return;
                }
                linkedTreeMap$Node0 = linkedTreeMap$Node0.parent;
                continue;
            label_29:
                linkedTreeMap$Node0.height = v1 + 1;
                if(z) {
                    return;
                label_32:
                    Node linkedTreeMap$Node4 = linkedTreeMap$Node1.left;
                    int v5 = linkedTreeMap$Node1.right == null ? 0 : linkedTreeMap$Node1.right.height;
                    if(linkedTreeMap$Node4 != null) {
                        v = linkedTreeMap$Node4.height;
                    }
                    switch(v - v5) {
                        case 0: {
                            if(z) {
                                this.rotateLeft(linkedTreeMap$Node1);
                                this.rotateRight(linkedTreeMap$Node0);
                                break;
                            }
                            this.rotateRight(linkedTreeMap$Node0);
                            break;
                        }
                        case 1: {
                            this.rotateRight(linkedTreeMap$Node0);
                            break;
                        }
                        default: {
                            this.rotateLeft(linkedTreeMap$Node1);
                            this.rotateRight(linkedTreeMap$Node0);
                            break;
                        }
                    }
                    if(z) {
                        return;
                    }
                }
            }
            linkedTreeMap$Node0 = linkedTreeMap$Node0.parent;
            continue;
        }
    }

    @Override
    public Object remove(Object object0) {
        Node linkedTreeMap$Node0 = this.removeInternalByKey(object0);
        return linkedTreeMap$Node0 == null ? null : linkedTreeMap$Node0.value;
    }

    void removeInternal(Node linkedTreeMap$Node0, boolean z) {
    }

    Node removeInternalByKey(Object object0) {
    }

    private void replaceInParent(Node linkedTreeMap$Node0, Node linkedTreeMap$Node1) {
    }

    private void rotateLeft(Node linkedTreeMap$Node0) {
    }

    private void rotateRight(Node linkedTreeMap$Node0) {
    }

    @Override
    public int size() {
        return this.size;
    }

    private Object writeReplace() throws ObjectStreamException {
    }

    class com.google.gson.internal.LinkedTreeMap.1 implements Comparator {
        public int compare(Comparable comparable0, Comparable comparable1) {
            return comparable0.compareTo(comparable1);
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

}

