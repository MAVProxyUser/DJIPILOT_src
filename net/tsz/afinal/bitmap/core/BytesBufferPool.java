package net.tsz.afinal.bitmap.core;

import java.util.ArrayList;

public class BytesBufferPool {
    public static class BytesBuffer {
        public byte[] data;
        public int length;
        public int offset;

        private BytesBuffer(int v) {
        }

        BytesBuffer(int v, BytesBuffer bytesBufferPool$BytesBuffer0) {
        }
    }

    private final int mBufferSize;
    private final ArrayList mList;
    private final int mPoolSize;

    public BytesBufferPool(int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesBuffer bytesBufferPool$BytesBuffer0) {
    }

    public void clear() {
        synchronized(this) {
            this.mList.clear();
        }
    }

    public BytesBuffer ewF() {
    }
}

