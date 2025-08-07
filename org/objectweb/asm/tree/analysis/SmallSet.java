package org.objectweb.asm.tree.analysis;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;

class SmallSet extends AbstractSet implements Iterator {
    Object e1;
    Object e2;

    SmallSet(Object object0, Object object1) {
    }

    static final Set emptySet() {
    }

    @Override
    public boolean hasNext() {
        return this.e1 != null;
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public Object next() {
    }

    @Override
    public void remove() {
    }

    @Override
    public int size() {
    }

    Set union(SmallSet smallSet0) {
    }
}

