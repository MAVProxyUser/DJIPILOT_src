package io.rx_cache2.internal.cache.memory.apache;

abstract class AbstractEmptyIterator {
    public void add(Object object0) {
        throw new UnsupportedOperationException("addOrUpdate() not supported for empty Iterator");
    }

    public boolean hasNext() {
    }

    public boolean hasPrevious() {
    }

    public Object next() {
    }

    public int nextIndex() {
    }

    public Object previous() {
    }

    public int previousIndex() {
    }

    public void remove() {
    }

    public void reset() {
    }

    public void set(Object object0) {
    }
}

