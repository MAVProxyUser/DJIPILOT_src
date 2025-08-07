package org.dom4j.tree;

import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class FilterIterator implements Iterator {
    private boolean first;
    private Object next;
    protected Iterator proxy;

    public FilterIterator(Iterator iterator0) {
        this.first = true;
        this.proxy = iterator0;
    }

    protected Object findNext() {
    }

    @Override
    public boolean hasNext() {
    }

    protected abstract boolean matches(Object arg1);

    @Override
    public Object next() throws NoSuchElementException {
    }

    @Override
    public void remove() {
    }
}

