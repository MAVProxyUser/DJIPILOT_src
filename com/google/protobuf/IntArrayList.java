package com.google.protobuf;

import java.util.Collection;
import java.util.RandomAccess;

final class IntArrayList extends AbstractProtobufList implements IntList, PrimitiveNonBoxingCollection, RandomAccess {
    private static final IntArrayList EMPTY_LIST;
    private int[] array;
    private int size;

    static {
        IntArrayList.EMPTY_LIST = new IntArrayList(new int[0], 0);
        IntArrayList.EMPTY_LIST.makeImmutable();
    }

    IntArrayList() {
        this(new int[10], 0);
    }

    private IntArrayList(int[] arr_v, int v) {
    }

    public void add(int v, Integer integer0) {
        this.addInt(v, integer0.intValue());
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public void add(int v, Object object0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean addAll(Collection collection0) {
    }

    private void addInt(int v, int v1) {
    }

    @Override  // com.google.protobuf.Internal$IntList
    public void addInt(int v) {
    }

    public static IntArrayList emptyList() {
    }

    private void ensureIndexInRange(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean equals(Object object0) {
    }

    public Integer get(int v) {
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    @Override  // com.google.protobuf.Internal$IntList
    public int getInt(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public int hashCode() {
        int v = 1;
        for(int v1 = 0; v1 < this.size; ++v1) {
            v = v * 0x1F + this.array[v1];
        }
        return v;
    }

    private String makeOutOfBoundsExceptionMessage(int v) {
        return "Index:" + v + ", Size:" + this.size;
    }

    @Override  // com.google.protobuf.Internal$IntList
    public IntList mutableCopyWithCapacity(int v) {
    }

    @Override  // com.google.protobuf.Internal$ProtobufList
    public ProtobufList mutableCopyWithCapacity(int v) {
    }

    public Integer remove(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object remove(int v) {
        return this.remove(v);
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean remove(Object object0) {
    }

    @Override
    protected void removeRange(int v, int v1) {
    }

    public Integer set(int v, Integer integer0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object set(int v, Object object0) {
    }

    @Override  // com.google.protobuf.Internal$IntList
    public int setInt(int v, int v1) {
    }

    @Override
    public int size() {
        return this.size;
    }
}

