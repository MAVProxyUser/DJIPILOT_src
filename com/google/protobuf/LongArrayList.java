package com.google.protobuf;

import java.util.Collection;
import java.util.RandomAccess;

final class LongArrayList extends AbstractProtobufList implements LongList, PrimitiveNonBoxingCollection, RandomAccess {
    private static final LongArrayList EMPTY_LIST;
    private long[] array;
    private int size;

    static {
    }

    LongArrayList() {
        this(new long[10], 0);
    }

    private LongArrayList(long[] arr_v, int v) {
        this.array = arr_v;
        this.size = v;
    }

    public void add(int v, Long long0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public void add(int v, Object object0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean addAll(Collection collection0) {
    }

    private void addLong(int v, long v1) {
    }

    @Override  // com.google.protobuf.Internal$LongList
    public void addLong(long v) {
    }

    public static LongArrayList emptyList() {
        return LongArrayList.EMPTY_LIST;
    }

    private void ensureIndexInRange(int v) {
        if(v >= 0 && v < this.size) {
            return;
        }
        throw new IndexOutOfBoundsException(this.makeOutOfBoundsExceptionMessage(v));
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean equals(Object object0) {
    }

    public Long get(int v) {
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    @Override  // com.google.protobuf.Internal$LongList
    public long getLong(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public int hashCode() {
        int v = 1;
        for(int v1 = 0; v1 < this.size; ++v1) {
            v = v * 0x1F + Internal.hashLong(this.array[v1]);
        }
        return v;
    }

    private String makeOutOfBoundsExceptionMessage(int v) {
        return "Index:" + v + ", Size:" + this.size;
    }

    @Override  // com.google.protobuf.Internal$LongList
    public LongList mutableCopyWithCapacity(int v) {
    }

    @Override  // com.google.protobuf.Internal$ProtobufList
    public ProtobufList mutableCopyWithCapacity(int v) {
        return this.mutableCopyWithCapacity(v);
    }

    public Long remove(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object remove(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean remove(Object object0) {
    }

    @Override
    protected void removeRange(int v, int v1) {
    }

    public Long set(int v, Long long0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object set(int v, Object object0) {
        return this.set(v, ((Long)object0));
    }

    @Override  // com.google.protobuf.Internal$LongList
    public long setLong(int v, long v1) {
        this.ensureIsMutable();
        this.ensureIndexInRange(v);
        long[] arr_v = this.array;
        long v2 = arr_v[v];
        arr_v[v] = v1;
        return v2;
    }

    @Override
    public int size() {
        return this.size;
    }
}

