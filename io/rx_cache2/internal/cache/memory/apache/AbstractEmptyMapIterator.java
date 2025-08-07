package io.rx_cache2.internal.cache.memory.apache;

public abstract class AbstractEmptyMapIterator extends AbstractEmptyIterator {
    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public void add(Object object0) {
        super.add(object0);
    }

    public Object getKey() {
    }

    public Object getValue() {
        throw new IllegalStateException("Iterator contains no elements");
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public boolean hasNext() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public boolean hasPrevious() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public Object next() {
        return super.next();
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public int nextIndex() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public Object previous() {
        return super.previous();
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public int previousIndex() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public void remove() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public void reset() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractEmptyIterator
    public void set(Object object0) {
    }

    public Object setValue(Object object0) {
    }
}

