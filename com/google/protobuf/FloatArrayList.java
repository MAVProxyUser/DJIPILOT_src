package com.google.protobuf;

import java.util.Collection;
import java.util.RandomAccess;

final class FloatArrayList extends AbstractProtobufList implements FloatList, PrimitiveNonBoxingCollection, RandomAccess {
    private static final FloatArrayList EMPTY_LIST;
    private float[] array;
    private int size;

    static {
    }

    FloatArrayList() {
    }

    private FloatArrayList(float[] arr_f, int v) {
    }

    public void add(int v, Float float0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public void add(int v, Object object0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean addAll(Collection collection0) {
    }

    private void addFloat(int v, float f) {
    }

    @Override  // com.google.protobuf.Internal$FloatList
    public void addFloat(float f) {
    }

    public static FloatArrayList emptyList() {
    }

    private void ensureIndexInRange(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean equals(Object object0) {
    }

    public Float get(int v) {
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    @Override  // com.google.protobuf.Internal$FloatList
    public float getFloat(int v) {
        this.ensureIndexInRange(v);
        return this.array[v];
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public int hashCode() {
    }

    private String makeOutOfBoundsExceptionMessage(int v) {
    }

    @Override  // com.google.protobuf.Internal$FloatList
    public FloatList mutableCopyWithCapacity(int v) {
    }

    @Override  // com.google.protobuf.Internal$ProtobufList
    public ProtobufList mutableCopyWithCapacity(int v) {
    }

    public Float remove(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object remove(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean remove(Object object0) {
        this.ensureIsMutable();
        for(int v = 0; v < this.size; ++v) {
            if(object0.equals(Float.valueOf(this.array[v]))) {
                System.arraycopy(this.array, v + 1, this.array, v, this.size - v - 1);
                --this.size;
                ++this.modCount;
                return true;
            }
        }
        return false;
    }

    @Override
    protected void removeRange(int v, int v1) {
    }

    public Float set(int v, Float float0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object set(int v, Object object0) {
    }

    @Override  // com.google.protobuf.Internal$FloatList
    public float setFloat(int v, float f) {
    }

    @Override
    public int size() {
    }
}

