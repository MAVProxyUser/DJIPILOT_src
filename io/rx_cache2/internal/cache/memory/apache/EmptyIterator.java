package io.rx_cache2.internal.cache.memory.apache;

import java.util.Iterator;

public class EmptyIterator extends AbstractEmptyIterator implements ResettableIterator {
    public static final ResettableIterator nsU;
    public static final Iterator nsV;

    static {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public void add(Object object0) {
    }

    public static ResettableIterator emJ() {
        return EmptyIterator.nsU;
    }

    public static Iterator emptyIterator() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public boolean hasNext() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public boolean hasPrevious() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public Object next() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public int nextIndex() {
        return super.nextIndex();
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public Object previous() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public int previousIndex() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public void remove() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator, io.rx_cache2.internal.cache.memory.apache.ResettableIterator
    public void reset() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public void set(Object object0) {
        super.set(object0);
    }
}

