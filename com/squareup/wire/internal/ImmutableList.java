package com.squareup.wire.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

final class ImmutableList extends AbstractList implements Serializable, RandomAccess {
    private final ArrayList list;

    ImmutableList(List list0) {
        this.list = new ArrayList(list0);
    }

    @Override
    public Object get(int v) {
        return this.list.get(v);
    }

    @Override
    public int size() {
        return this.list.size();
    }

    @Override
    public Object[] toArray() {
    }

    private Object writeReplace() throws ObjectStreamException {
        return Collections.unmodifiableList(this.list);
    }
}

