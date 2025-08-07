package io.reactivex.internal.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicInteger;

public final class VolatileSizeArrayList extends AtomicInteger implements List, RandomAccess {
    final ArrayList list;
    private static final long serialVersionUID;

    public VolatileSizeArrayList() {
    }

    public VolatileSizeArrayList(int v) {
    }

    @Override
    public void add(int v, Object object0) {
    }

    @Override
    public boolean add(Object object0) {
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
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
    public boolean equals(Object object0) {
    }

    @Override
    public Object get(int v) {
        return this.list.get(v);
    }

    @Override
    public int hashCode() {
    }

    @Override
    public int indexOf(Object object0) {
    }

    @Override
    public boolean isEmpty() {
        return this.get() == 0;
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public int lastIndexOf(Object object0) {
    }

    @Override
    public ListIterator listIterator() {
    }

    @Override
    public ListIterator listIterator(int v) {
    }

    @Override
    public Object remove(int v) {
        Object object0 = this.list.remove(v);
        this.lazySet(this.list.size());
        return object0;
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
    public Object set(int v, Object object0) {
    }

    @Override
    public int size() {
    }

    @Override
    public List subList(int v, int v1) {
    }

    @Override
    public Object[] toArray() {
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
    }

    @Override
    public String toString() {
        return this.list.toString();
    }
}

