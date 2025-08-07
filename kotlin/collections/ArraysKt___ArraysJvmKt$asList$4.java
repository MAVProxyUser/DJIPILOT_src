package kotlin.collections;

import java.util.RandomAccess;

public final class ArraysKt___ArraysJvmKt.asList.4 extends AbstractList implements RandomAccess {
    final long[] nwv;

    ArraysKt___ArraysJvmKt.asList.4(long[] arr_v) {
        this.nwv = arr_v;
        super();
    }

    public boolean Illlllllllllllllllllllllllll(long v) {
        return ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nwv, v);
    }

    public int bF(long v) {
    }

    public int bG(long v) {
    }

    @Override  // kotlin.collections.AbstractCollection
    public final boolean contains(Object object0) {
        return (object0 instanceof Long) ? this.Illlllllllllllllllllllllllll(((Number)object0).longValue()) : false;
    }

    public Long get(int v) {
    }

    @Override  // kotlin.collections.AbstractList
    public Object get(int v) {
    }

    @Override  // kotlin.collections.AbstractList
    public int getSize() {
    }

    @Override  // kotlin.collections.AbstractList
    public final int indexOf(Object object0) {
    }

    @Override  // kotlin.collections.AbstractCollection
    public boolean isEmpty() {
    }

    @Override  // kotlin.collections.AbstractList
    public final int lastIndexOf(Object object0) {
        return (object0 instanceof Long) ? this.bG(((Number)object0).longValue()) : -1;
    }
}

