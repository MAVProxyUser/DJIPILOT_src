package com.squareup.wire.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

final class MutableOnWriteList extends AbstractList implements Serializable, RandomAccess {
    private final List immutableList;
    List mutableList;

    MutableOnWriteList(List list0) {
    }

    @Override
    public void add(int v, Object object0) {
    }

    @Override
    public Object get(int v) {
    }

    @Override
    public Object remove(int v) {
    }

    @Override
    public Object set(int v, Object object0) {
        List list0 = this.immutableList;
        if(this.mutableList == list0) {
            this.mutableList = new ArrayList(list0);
        }
        return this.mutableList.set(v, object0);
    }

    @Override
    public int size() {
    }

    private Object writeReplace() throws ObjectStreamException {
    }
}

