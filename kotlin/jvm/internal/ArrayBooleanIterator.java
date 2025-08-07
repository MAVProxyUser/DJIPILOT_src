package kotlin.jvm.internal;

import kotlin.collections.BooleanIterator;

final class ArrayBooleanIterator extends BooleanIterator {
    private final boolean[] array;
    private int index;

    public ArrayBooleanIterator(boolean[] arr_z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_z, "array");
        this.array = arr_z;
    }

    @Override
    public boolean hasNext() {
    }

    @Override  // kotlin.collections.BooleanIterator
    public boolean nextBoolean() {
    }
}

