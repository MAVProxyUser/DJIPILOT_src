package io.rx_cache2.internal.cache.memory.apache;

import java.util.Iterator;

public interface MapIterator extends Iterator {
    Object getKey();

    Object getValue();

    @Override
    boolean hasNext();

    @Override
    Object next();

    @Override
    void remove();

    Object setValue(Object arg1);
}

