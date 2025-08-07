package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

class IterableByteBufferInputStream extends InputStream {
    private long currentAddress;
    private byte[] currentArray;
    private int currentArrayOffset;
    private ByteBuffer currentByteBuffer;
    private int currentByteBufferPos;
    private int currentIndex;
    private int dataSize;
    private boolean hasArray;
    private Iterator iterator;

    IterableByteBufferInputStream(Iterable iterable0) {
    }

    private boolean getNextByteBuffer() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
        if(this.currentIndex == this.dataSize) {
            return -1;
        }
        int v2 = this.currentByteBuffer.limit() - this.currentByteBufferPos;
        if(v1 > v2) {
            v1 = v2;
        }
        if(this.hasArray) {
            System.arraycopy(this.currentArray, this.currentByteBufferPos + this.currentArrayOffset, arr_b, v, v1);
            this.updateCurrentByteBufferPos(v1);
            return v1;
        }
        int v3 = this.currentByteBuffer.position();
        this.currentByteBuffer.position(this.currentByteBufferPos);
        this.currentByteBuffer.get(arr_b, v, v1);
        this.currentByteBuffer.position(v3);
        this.updateCurrentByteBufferPos(v1);
        return v1;
    }

    private void updateCurrentByteBufferPos(int v) {
    }
}

