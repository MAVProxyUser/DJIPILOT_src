package com.google.protobuf;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

final class DoubleArrayList extends AbstractProtobufList implements DoubleList, PrimitiveNonBoxingCollection, RandomAccess {
    private static final DoubleArrayList EMPTY_LIST;
    private double[] array;
    private int size;

    static {
        DoubleArrayList.EMPTY_LIST = new DoubleArrayList(new double[0], 0);
        DoubleArrayList.EMPTY_LIST.makeImmutable();
    }

    DoubleArrayList() {
    }

    private DoubleArrayList(double[] arr_f, int v) {
        this.array = arr_f;
        this.size = v;
    }

    public void add(int v, Double double0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public void add(int v, Object object0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean addAll(Collection collection0) {
        this.ensureIsMutable();
        Internal.checkNotNull(collection0);
        if(!(collection0 instanceof DoubleArrayList)) {
            return super.addAll(collection0);
        }
        int v = ((DoubleArrayList)collection0).size;
        if(v == 0) {
            return false;
        }
        int v1 = this.size;
        if(0x7FFFFFFF - v1 >= v) {
            int v2 = v1 + v;
            double[] arr_f = this.array;
            if(v2 > arr_f.length) {
                this.array = Arrays.copyOf(arr_f, v2);
            }
            System.arraycopy(((DoubleArrayList)collection0).array, 0, this.array, this.size, ((DoubleArrayList)collection0).size);
            this.size = v2;
            ++this.modCount;
            return true;
        }
        throw new OutOfMemoryError();
    }

    private void addDouble(int v, double f) {
    }

    @Override  // com.google.protobuf.Internal$DoubleList
    public void addDouble(double f) {
    }

    public static DoubleArrayList emptyList() {
    }

    private void ensureIndexInRange(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean equals(Object object0) {
    }

    public Double get(int v) {
    }

    @Override
    public Object get(int v) {
    }

    @Override  // com.google.protobuf.Internal$DoubleList
    public double getDouble(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public int hashCode() {
    }

    private String makeOutOfBoundsExceptionMessage(int v) {
    }

    @Override  // com.google.protobuf.Internal$DoubleList
    public DoubleList mutableCopyWithCapacity(int v) {
    }

    @Override  // com.google.protobuf.Internal$ProtobufList
    public ProtobufList mutableCopyWithCapacity(int v) {
    }

    public Double remove(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object remove(int v) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public boolean remove(Object object0) {
        this.ensureIsMutable();
        for(int v = 0; v < this.size; ++v) {
            if(object0.equals(Double.valueOf(this.array[v]))) {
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

    public Double set(int v, Double double0) {
    }

    @Override  // com.google.protobuf.AbstractProtobufList
    public Object set(int v, Object object0) {
    }

    @Override  // com.google.protobuf.Internal$DoubleList
    public double setDouble(int v, double f) {
    }

    @Override
    public int size() {
    }
}

