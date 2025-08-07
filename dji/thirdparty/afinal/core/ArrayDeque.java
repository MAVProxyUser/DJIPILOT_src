package dji.thirdparty.afinal.core;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayDeque extends AbstractCollection implements Deque, Serializable, Cloneable {
    class DeqIterator implements Iterator {
        private int cursor;
        private int fence;
        private int lastRet;

        private DeqIterator(ArrayDeque arrayDeque0) {
        }

        DeqIterator(ArrayDeque arrayDeque0, dji.thirdparty.afinal.core.ArrayDeque.1 arrayDeque$10) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
            if(this.cursor != this.fence) {
                Object object0 = ArrayDeque.access$400(ArrayDeque.this)[this.cursor];
                if(ArrayDeque.access$300(ArrayDeque.this) == this.fence && object0 != null) {
                    this.lastRet = this.cursor;
                    this.cursor = this.cursor + 1 & ArrayDeque.access$400(ArrayDeque.this).length - 1;
                    return object0;
                }
                throw new ConcurrentModificationException();
            }
            throw new NoSuchElementException();
        }

        @Override
        public void remove() {
        }
    }

    class DescendingIterator implements Iterator {
        private int cursor;
        private int fence;
        private int lastRet;

        private DescendingIterator(ArrayDeque arrayDeque0) {
        }

        DescendingIterator(ArrayDeque arrayDeque0, dji.thirdparty.afinal.core.ArrayDeque.1 arrayDeque$10) {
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
    }

    public ArrayDeque(Collection collection0) {
    }

    static int access$200(ArrayDeque arrayDeque0) {
    }

    static int access$300(ArrayDeque arrayDeque0) {
    }

    static Object[] access$400(ArrayDeque arrayDeque0) {
    }

    static boolean access$500(ArrayDeque arrayDeque0, int v) {
    }

    @Override  // dji.thirdparty.afinal.core.AbstractCollection, dji.thirdparty.afinal.core.Deque
    public boolean add(Object object0) {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public void addFirst(Object object0) {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public void addLast(Object object0) {
    }

    private void allocateElements(int v) {
        int v1 = 8;
        if(v >= 8) {
            int v2 = v | v >>> 1;
            int v3 = v2 | v2 >>> 2;
            int v4 = v3 | v3 >>> 4;
            int v5 = v4 | v4 >>> 8;
            v1 = (v5 | v5 >>> 16) + 1;
            if(v1 < 0) {
                v1 >>>= 1;
            }
        }
        this.elements = new Object[v1];
    }

    private void checkInvariants() {
    }

    @Override  // dji.thirdparty.afinal.core.AbstractCollection
    public void clear() {
    }

    public ArrayDeque clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // dji.thirdparty.afinal.core.AbstractCollection, dji.thirdparty.afinal.core.Deque
    public boolean contains(Object object0) {
    }

    private Object[] copyElements(Object[] arr_object) {
    }

    private boolean delete(int v) {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Iterator descendingIterator() {
    }

    private void doubleCapacity() {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object element() {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object getFirst() {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object getLast() {
    }

    @Override  // dji.thirdparty.afinal.core.AbstractCollection
    public boolean isEmpty() {
    }

    @Override  // dji.thirdparty.afinal.core.AbstractCollection, dji.thirdparty.afinal.core.Deque
    public Iterator iterator() {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public boolean offer(Object object0) {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public boolean offerFirst(Object object0) {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public boolean offerLast(Object object0) {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object peek() {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object peekFirst() {
        return this.elements[this.head];
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object peekLast() {
        return this.elements[this.tail - 1 & this.elements.length - 1];
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object poll() {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object pollFirst() {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object pollLast() {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object pop() {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public void push(Object object0) {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object remove() {
    }

    @Override  // dji.thirdparty.afinal.core.AbstractCollection, dji.thirdparty.afinal.core.Deque
    public boolean remove(Object object0) {
        return this.removeFirstOccurrence(object0);
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object removeFirst() {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public boolean removeFirstOccurrence(Object object0) {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public Object removeLast() {
    }

    @Override  // dji.thirdparty.afinal.core.Deque
    public boolean removeLastOccurrence(Object object0) {
    }

    @Override  // dji.thirdparty.afinal.core.AbstractCollection, dji.thirdparty.afinal.core.Deque
    public int size() {
        return this.tail - this.head & this.elements.length - 1;
    }

    @Override  // dji.thirdparty.afinal.core.AbstractCollection
    public Object[] toArray() {
    }

    @Override  // dji.thirdparty.afinal.core.AbstractCollection
    public Object[] toArray(Object[] arr_object) {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }

    class dji.thirdparty.afinal.core.ArrayDeque.1 {
    }

}

