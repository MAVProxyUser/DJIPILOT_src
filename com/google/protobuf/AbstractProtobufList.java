package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collection;

abstract class AbstractProtobufList extends AbstractList implements ProtobufList {
    protected static final int DEFAULT_CAPACITY;
    private boolean isMutable;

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

    protected void ensureIsMutable() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.google.protobuf.Internal$ProtobufList
    public boolean isModifiable() {
    }

    @Override  // com.google.protobuf.Internal$ProtobufList
    public final void makeImmutable() {
    }

    @Override
    public Object remove(int v) {
        this.ensureIsMutable();
        return super.remove(v);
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
}

