package net.tsz.afinal.core;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayDeque extends AbstractCollection implements Serializable, Cloneable, Deque {
    class DeqIterator implements Iterator {
        private int cursor;
        private int fence;
        private int lastRet;
        final ArrayDeque nJK;

        private DeqIterator(ArrayDeque arrayDeque0) {
        }

        DeqIterator(DeqIterator arrayDeque$DeqIterator0) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
            if(this.cursor != this.fence) {
                Object object0 = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nJK)[this.cursor];
                if(ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nJK) == this.fence && object0 != null) {
                    this.lastRet = this.cursor;
                    this.cursor = this.cursor + 1 & ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nJK).length - 1;
                    return object0;
                }
                throw new ConcurrentModificationException();
            }
            throw new NoSuchElementException();
        }

        @Override
        public void remove() {
            int v = this.lastRet;
            if(v >= 0) {
                if(ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nJK, v)) {
                    this.cursor = this.cursor - 1 & ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nJK).length - 1;
                    this.fence = ArrayDeque.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nJK);
                }
                this.lastRet = -1;
                return;
            }
            throw new IllegalStateException();
        }
    }

    class DescendingIterator implements Iterator {
        private int cursor;
        private int fence;
        private int lastRet;
        final ArrayDeque nJK;

        private DescendingIterator(ArrayDeque arrayDeque0) {
        }

        DescendingIterator(DescendingIterator arrayDeque$DescendingIterator0) {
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

    static final boolean $assertionsDisabled;
    private static final int MIN_INITIAL_CAPACITY;
    private transient Object[] elements;
    private transient int head;
    private static final long serialVersionUID;
    private transient int tail;

    static {
    }

    public ArrayDeque() {
    }

    public ArrayDeque(int v) {
        this.allocateElements(v);
    }

    public ArrayDeque(Collection collection0) {
    }

    static Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque arrayDeque0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque arrayDeque0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque arrayDeque0) {
        return arrayDeque0.head;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayDeque arrayDeque0, int v) {
    }

    @Override  // net.tsz.afinal.core.AbstractCollection, net.tsz.afinal.core.Deque
    public boolean add(Object object0) {
    }

    @Override  // net.tsz.afinal.core.Deque
    public void addFirst(Object object0) {
    }

    @Override  // net.tsz.afinal.core.Deque
    public void addLast(Object object0) {
    }

    private void allocateElements(int v) {
    }

    private void checkInvariants() {
    }

    @Override  // net.tsz.afinal.core.AbstractCollection
    public void clear() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public ArrayDeque clone() {
    }

    @Override  // net.tsz.afinal.core.AbstractCollection, net.tsz.afinal.core.Deque
    public boolean contains(Object object0) {
        if(object0 == null) {
            return false;
        }
        int v = this.elements.length - 1;
        for(int v1 = this.head; true; v1 = v1 + 1 & v) {
            Object object1 = this.elements[v1];
            if(object1 == null) {
                return false;
            }
            if(object0.equals(object1)) {
                return true;
            }
        }
    }

    private Object[] copyElements(Object[] arr_object) {
        int v = this.head;
        int v1 = this.tail;
        if(v < v1) {
            System.arraycopy(this.elements, v, arr_object, 0, this.size());
            return arr_object;
        }
        if(v > v1) {
            int v2 = this.elements.length - v;
            System.arraycopy(this.elements, v, arr_object, 0, v2);
            System.arraycopy(this.elements, 0, arr_object, v2, this.tail);
        }
        return arr_object;
    }

    private boolean delete(int v) {
    }

    @Override  // net.tsz.afinal.core.Deque
    public Iterator descendingIterator() {
        return new DescendingIterator(this, null);
    }

    private void doubleCapacity() {
        int v = this.head;
        Object[] arr_object = this.elements;
        int v1 = arr_object.length - v;
        int v2 = arr_object.length << 1;
        if(v2 >= 0) {
            Object[] arr_object1 = new Object[v2];
            System.arraycopy(arr_object, v, arr_object1, 0, v1);
            System.arraycopy(this.elements, 0, arr_object1, v1, v);
            this.elements = arr_object1;
            this.head = 0;
            this.tail = arr_object.length;
            return;
        }
        throw new IllegalStateException("Sorry, deque too big");
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object element() {
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object getFirst() {
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object getLast() {
    }

    @Override  // net.tsz.afinal.core.AbstractCollection
    public boolean isEmpty() {
    }

    @Override  // net.tsz.afinal.core.AbstractCollection, net.tsz.afinal.core.Deque
    public Iterator iterator() {
    }

    @Override  // net.tsz.afinal.core.Deque
    public boolean offer(Object object0) {
        return this.offerLast(object0);
    }

    @Override  // net.tsz.afinal.core.Deque
    public boolean offerFirst(Object object0) {
        this.addFirst(object0);
        return true;
    }

    @Override  // net.tsz.afinal.core.Deque
    public boolean offerLast(Object object0) {
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object peek() {
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object peekFirst() {
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object peekLast() {
        return this.elements[this.tail - 1 & this.elements.length - 1];
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object poll() {
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object pollFirst() {
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object pollLast() {
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object pop() {
        return this.removeFirst();
    }

    @Override  // net.tsz.afinal.core.Deque
    public void push(Object object0) {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object remove() {
    }

    @Override  // net.tsz.afinal.core.AbstractCollection, net.tsz.afinal.core.Deque
    public boolean remove(Object object0) {
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object removeFirst() {
    }

    @Override  // net.tsz.afinal.core.Deque
    public boolean removeFirstOccurrence(Object object0) {
    }

    @Override  // net.tsz.afinal.core.Deque
    public Object removeLast() {
        Object object0 = this.pollLast();
        if(object0 != null) {
            return object0;
        }
        throw new NoSuchElementException();
    }

    @Override  // net.tsz.afinal.core.Deque
    public boolean removeLastOccurrence(Object object0) {
    }

    @Override  // net.tsz.afinal.core.AbstractCollection, net.tsz.afinal.core.Deque
    public int size() {
    }

    @Override  // net.tsz.afinal.core.AbstractCollection
    public Object[] toArray() {
    }

    @Override  // net.tsz.afinal.core.AbstractCollection
    public Object[] toArray(Object[] arr_object) {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

