package kotlin.jvm.internal;

import kotlin.collections.ByteIterator;

final class ArrayByteIterator extends ByteIterator {
    private int index;
    private final byte[] nvQ;

    public ArrayByteIterator(byte[] arr_b) {
    }

    @Override
    public boolean hasNext() {
        return this.index < this.nvQ.length;
    }

    @Override  // kotlin.collections.ByteIterator
    public byte nextByte() {
    }
}

