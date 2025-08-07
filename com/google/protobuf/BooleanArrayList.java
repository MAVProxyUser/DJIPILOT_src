package com.google.protobuf;

import java.util.Collection;
import java.util.RandomAccess;

final class BooleanArrayList extends AbstractProtobufList implements BooleanList, PrimitiveNonBoxingCollection, RandomAccess {
    private static final BooleanArrayList EMPTY_LIST;
    private boolean[] array;
    private int size;

    static {
    }

    BooleanArrayList() {
    }

    private BooleanArrayList(boolean[] arr_z, int v) {
    }

    public void add(int v, Boolean boolean0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public void add(int v, Object object0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean addAll(Collection collection0) {
    }

    private void addBoolean(int v, boolean z) {
    }

    @Override  // com.google.protobuf.Internal$BooleanList
    public void addBoolean(boolean z) {
    }

    public static BooleanArrayList emptyList() {
    }

    private void ensureIndexInRange(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean equals(Object object0) {
    }

    public Boolean get(int v) {
        return Boolean.valueOf(this.getBoolean(v));
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    @Override  // com.google.protobuf.Internal$BooleanList
    public boolean getBoolean(int v) {
        this.ensureIndexInRange(v);
        return this.array[v];
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public int hashCode() {
    }

    private String makeOutOfBoundsExceptionMessage(int v) {
    }

    @Override  // com.google.protobuf.Internal$BooleanList
    public BooleanList mutableCopyWithCapacity(int v) {
    }

    @Override  // com.google.protobuf.Internal$ProtobufList
    public ProtobufList mutableCopyWithCapacity(int v) {
    }

    public Boolean remove(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object remove(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean remove(Object object0) {
    }

    @Override
    protected void removeRange(int v, int v1) {
        this.ensureIsMutable();
        if(v1 >= v) {
            System.arraycopy(this.array, v1, this.array, v, this.size - v1);
            this.size -= v1 - v;
            ++this.modCount;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public Boolean set(int v, Boolean boolean0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object set(int v, Object object0) {
    }

    @Override  // com.google.protobuf.Internal$BooleanList
    public boolean setBoolean(int v, boolean z) {
    }

    @Override
    public int size() {
    }
}

