package com.google.android.exoplayer.util.extensions;

public abstract class Buffer {
    public static final int FLAG_DECODE_ONLY;
    public static final int FLAG_END_OF_STREAM;
    public static final int FLAG_RESET;
    private int flags;

    public final boolean getFlag(int v) {
        return (this.flags & v) == v;
    }

    public void reset() {
    }

    public final void setFlag(int v) {
    }
}

