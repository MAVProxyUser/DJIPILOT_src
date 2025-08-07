package com.lmax.disruptor;

import com.lmax.disruptor.util.Util;
import java.lang.reflect.Field;
import sun.misc.Unsafe;

public class Sequence extends RhsPadding {
    static final long INITIAL_VALUE;
    private static final Unsafe UNSAFE;
    private static final long VALUE_OFFSET;

    static {
        Sequence.UNSAFE = Util.getUnsafe();
        try {
            Field field0 = Value.class.getDeclaredField("value");
            Sequence.VALUE_OFFSET = Sequence.UNSAFE.objectFieldOffset(field0);
            return;
        }
        catch(Exception exception0) {
            throw new RuntimeException(exception0);
        }
    }

    public Sequence() {
    }

    public Sequence(long v) {
        Sequence.UNSAFE.putOrderedLong(this, Sequence.VALUE_OFFSET, v);
    }

    public long addAndGet(long v) {
    }

    public boolean compareAndSet(long v, long v1) {
    }

    public long get() {
    }

    public long incrementAndGet() {
        return this.addAndGet(1L);
    }

    public void set(long v) {
    }

    public void setVolatile(long v) {
    }

    @Override
    public String toString() {
    }
}

