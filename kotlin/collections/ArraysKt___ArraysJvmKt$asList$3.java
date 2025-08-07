package kotlin.collections;

import java.util.RandomAccess;

public final class ArraysKt___ArraysJvmKt.asList.3 extends AbstractList implements RandomAccess {
    final int[] nwu;

    ArraysKt___ArraysJvmKt.asList.3(int[] arr_v) {
    }

    public boolean contains(int v) {
    }

    @Override  // kotlin.collections.AbstractCollection
    public final boolean contains(Object object0) {
    }

    public Integer get(int v) {
        return (int)this.nwu[v];
    }

    @Override  // kotlin.collections.AbstractList
    public Object get(int v) {
    }

    @Override  // kotlin.collections.AbstractList
    public int getSize() {
    }

    public int indexOf(int v) {
        return ArraysKt.Wwwwwwwwwwwwwwwww(this.nwu, v);
    }

    @Override  // kotlin.collections.AbstractList
    public final int indexOf(Object object0) {
    }

    @Override  // kotlin.collections.AbstractCollection
    public boolean isEmpty() {
    }

    public int lastIndexOf(int v) {
    }

    @Override  // kotlin.collections.AbstractList
    public final int lastIndexOf(Object object0) {
        return (object0 instanceof Integer) ? this.lastIndexOf(((Number)object0).intValue()) : -1;
    }
}

