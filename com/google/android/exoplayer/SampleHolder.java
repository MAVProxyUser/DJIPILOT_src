package com.google.android.exoplayer;

import java.nio.ByteBuffer;

public final class SampleHolder {
    public static final int BUFFER_REPLACEMENT_MODE_DIRECT;
    public static final int BUFFER_REPLACEMENT_MODE_DISABLED;
    public static final int BUFFER_REPLACEMENT_MODE_NORMAL;
    private final int bufferReplacementMode;
    public final CryptoInfo cryptoInfo;
    public ByteBuffer data;
    public int flags;
    public int size;
    public long timeUs;

    public SampleHolder(int v) {
    }

    public void clearData() {
    }

    private ByteBuffer createReplacementBuffer(int v) {
        int v1 = this.bufferReplacementMode;
        if(v1 == 1) {
            return ByteBuffer.allocate(v);
        }
        if(v1 == 2) {
            return ByteBuffer.allocateDirect(v);
        }
        throw new IllegalStateException("Buffer too small (" + (this.data == null ? 0 : this.data.capacity()) + " < " + v + ")");
    }

    public void ensureSpaceForWrite(int v) throws IllegalStateException {
    }

    public boolean isDecodeOnly() {
        return (this.flags & 0x8000000) != 0;
    }

    public boolean isEncrypted() {
    }

    public boolean isSyncFrame() {
    }
}

