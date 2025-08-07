package dji.thirdparty.rx.internal.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class SynchronizedQueue implements Queue {
    private final LinkedList list;
    private final int size;

    public SynchronizedQueue() {
    }

    public SynchronizedQueue(int v) {
        this.list = new LinkedList();
        this.size = v;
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
    public Object clone() {
    }

    @Override
    public boolean contains(Object object0) {
    }

    @Override
    public boolean containsAll(Collection collection0) {
    }

    @Override
    public Object element() {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(this.getClass() != object0.getClass()) {
            return false;
        }
        LinkedList linkedList0 = this.list;
        return linkedList0 == null ? ((SynchronizedQueue)object0).list == null : linkedList0.equals(((SynchronizedQueue)object0).list);
    }

    @Override
    public int hashCode() {
    }

    @Override
    public boolean isEmpty() {
    }

    @Override
    public Iterator iterator() {
        Iterator iterator0;
        synchronized(this) {
            iterator0 = this.list.iterator();
        }
        return iterator0;
    }

    @Override
    public boolean offer(Object object0) {
    }

    @Override
    public Object peek() {
    }

    @Override
    public Object poll() {
        Object object0;
        synchronized(this) {
            object0 = this.list.poll();
        }
        return object0;
    }

    @Override
    public Object remove() {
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

    @Override
    public String toString() {
    }
}

