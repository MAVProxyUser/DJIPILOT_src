package com.lmax.disruptor.util;

import com.lmax.disruptor.EventProcessor;
import com.lmax.disruptor.Sequence;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

public final class Util {
    private static final Unsafe THE_UNSAFE;

    static {
    }

    public static int ceilingNextPowerOfTwo(int v) {
    }

    public static long getAddressFromDirectByteBuffer(ByteBuffer byteBuffer0) {
    }

    public static long getMinimumSequence(Sequence[] arr_sequence) {
    }

    public static long getMinimumSequence(Sequence[] arr_sequence, long v) {
    }

    public static Sequence[] getSequencesFor(EventProcessor[] arr_eventProcessor) {
    }

    public static Unsafe getUnsafe() {
        return Util.THE_UNSAFE;
    }

    public static int log2(int v) {
    }

    final class com.lmax.disruptor.util.Util.1 implements PrivilegedExceptionAction {
        @Override
        public Object run() throws Exception {
            return this.run();
        }

        public Unsafe run() throws Exception {
            Field field0 = Unsafe.class.getDeclaredField("theUnsafe");
            field0.setAccessible(true);
            return (Unsafe)field0.get(null);
        }
    }

}

