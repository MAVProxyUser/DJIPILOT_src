package com.lmax.disruptor;

import sun.misc.Unsafe;

abstract class RingBufferFields extends RingBufferPad {
    private static final int BUFFER_PAD;
    private static final long REF_ARRAY_BASE;
    private static final int REF_ELEMENT_SHIFT;
    private static final Unsafe UNSAFE;
    protected final int bufferSize;
    private final Object[] entries;
    private final long indexMask;
    protected final Sequencer sequencer;

    static {
    }

    RingBufferFields(EventFactory eventFactory0, Sequencer sequencer0) {
    }

    protected final Object elementAt(long v) {
    }

    private void fill(EventFactory eventFactory0) {
    }
}

