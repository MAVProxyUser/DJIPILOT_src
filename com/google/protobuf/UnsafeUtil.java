package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Logger;
import sun.misc.Unsafe;

final class UnsafeUtil {
    static final class JvmMemoryAccessor extends MemoryAccessor {
        JvmMemoryAccessor(Unsafe unsafe0) {
            super(unsafe0);
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public void copyMemory(long v, byte[] arr_b, long v1, long v2) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public void copyMemory(byte[] arr_b, long v, long v1, long v2) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public boolean getBoolean(Object object0, long v) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public byte getByte(long v) {
            return this.unsafe.getByte(v);
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public byte getByte(Object object0, long v) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public double getDouble(Object object0, long v) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public float getFloat(Object object0, long v) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public int getInt(long v) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public long getLong(long v) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public Object getStaticObject(Field field0) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public void putBoolean(Object object0, long v, boolean z) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public void putByte(long v, byte b) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public void putByte(Object object0, long v, byte b) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public void putDouble(Object object0, long v, double f) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public void putFloat(Object object0, long v, float f) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public void putInt(long v, int v1) {
        }

        @Override  // com.google.protobuf.UnsafeUtil$MemoryAccessor
        public void putLong(long v, long v1) {
        }
    }

    static abstract class MemoryAccessor {
        Unsafe unsafe;

        MemoryAccessor(Unsafe unsafe0) {
        }

        public final int arrayBaseOffset(Class class0) {
        }

        public final int arrayIndexScale(Class class0) {
        }

        public abstract void copyMemory(long arg1, byte[] arg2, long arg3, long arg4);

        public abstract void copyMemory(byte[] arg1, long arg2, long arg3, long arg4);

        public abstract boolean getBoolean(Object arg1, long arg2);

        public abstract byte getByte(long arg1);

        public abstract byte getByte(Object arg1, long arg2);

        public abstract double getDouble(Object arg1, long arg2);

        public abstract float getFloat(Object arg1, long arg2);

        public abstract int getInt(long arg1);

        public final int getInt(Object object0, long v) {
        }

        public abstract long getLong(long arg1);

        public final long getLong(Object object0, long v) {
        }

        public final Object getObject(Object object0, long v) {
            return this.unsafe.getObject(object0, v);
        }

        public abstract Object getStaticObject(Field arg1);

        public final long objectFieldOffset(Field field0) {
            return this.unsafe.objectFieldOffset(field0);
        }

        public abstract void putBoolean(Object arg1, long arg2, boolean arg3);

        public abstract void putByte(long arg1, byte arg2);

        public abstract void putByte(Object arg1, long arg2, byte arg3);

        public abstract void putDouble(Object arg1, long arg2, double arg3);

        public abstract void putFloat(Object arg1, long arg2, float arg3);

        public abstract void putInt(long arg1, int arg2);

        public final void putInt(Object object0, long v, int v1) {
        }

        public abstract void putLong(long arg1, long arg2);

        public final void putLong(Object object0, long v, long v1) {
            this.unsafe.putLong(object0, v, v1);
        }

        public final void putObject(Object object0, long v, Object object1) {
        }
    }

    private static final long BOOLEAN_ARRAY_BASE_OFFSET;
    private static final long BOOLEAN_ARRAY_INDEX_SCALE;
    private static final long BUFFER_ADDRESS_OFFSET;
    private static final int BYTE_ARRAY_ALIGNMENT;
    static final long BYTE_ARRAY_BASE_OFFSET;
    private static final long DOUBLE_ARRAY_BASE_OFFSET;
    private static final long DOUBLE_ARRAY_INDEX_SCALE;
    private static final long FLOAT_ARRAY_BASE_OFFSET;
    private static final long FLOAT_ARRAY_INDEX_SCALE;
    private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS;
    private static final boolean HAS_UNSAFE_BYTEBUFFER_OPERATIONS;
    private static final long INT_ARRAY_BASE_OFFSET;
    private static final long INT_ARRAY_INDEX_SCALE;
    static final boolean IS_BIG_ENDIAN;
    private static final long LONG_ARRAY_BASE_OFFSET;
    private static final long LONG_ARRAY_INDEX_SCALE;
    private static final MemoryAccessor MEMORY_ACCESSOR;
    private static final long OBJECT_ARRAY_BASE_OFFSET;
    private static final long OBJECT_ARRAY_INDEX_SCALE;
    private static final int STRIDE;
    private static final int STRIDE_ALIGNMENT_MASK;
    private static final Unsafe UNSAFE;
    private static final Logger logger;

    static {
    }

    static long addressOffset(ByteBuffer byteBuffer0) {
    }

    static Object allocateInstance(Class class0) {
    }

    private static int arrayBaseOffset(Class class0) {
    }

    private static int arrayIndexScale(Class class0) {
    }

    private static Field bufferAddressField() {
        Field field0 = UnsafeUtil.field(Buffer.class, "address");
        return field0 != null && field0.getType() == Long.TYPE ? field0 : null;
    }

    static void copyMemory(long v, byte[] arr_b, long v1, long v2) {
    }

    static void copyMemory(byte[] arr_b, long v, long v1, long v2) {
    }

    static void copyMemory(byte[] arr_b, long v, byte[] arr_b1, long v1, long v2) {
    }

    private static Field field(Class class0, String s) {
    }

    private static long fieldOffset(Field field0) {
    }

    private static int firstDifferingByteIndexNativeEndian(long v, long v1) {
    }

    static boolean getBoolean(Object object0, long v) {
    }

    static boolean getBoolean(boolean[] arr_z, long v) {
        return UnsafeUtil.MEMORY_ACCESSOR.getBoolean(arr_z, UnsafeUtil.BOOLEAN_ARRAY_BASE_OFFSET + v * UnsafeUtil.BOOLEAN_ARRAY_INDEX_SCALE);
    }

    static byte getByte(long v) {
        return UnsafeUtil.MEMORY_ACCESSOR.getByte(v);
    }

    static byte getByte(Object object0, long v) {
    }

    static byte getByte(byte[] arr_b, long v) {
    }

    static double getDouble(Object object0, long v) {
    }

    static double getDouble(double[] arr_f, long v) {
    }

    static float getFloat(Object object0, long v) {
    }

    static float getFloat(float[] arr_f, long v) {
    }

    static int getInt(long v) {
    }

    static int getInt(Object object0, long v) {
    }

    static int getInt(int[] arr_v, long v) {
    }

    static long getLong(long v) {
        return UnsafeUtil.MEMORY_ACCESSOR.getLong(v);
    }

    static long getLong(Object object0, long v) {
        return UnsafeUtil.MEMORY_ACCESSOR.getLong(object0, v);
    }

    static long getLong(long[] arr_v, long v) {
    }

    private static MemoryAccessor getMemoryAccessor() {
    }

    static Object getObject(Object object0, long v) {
    }

    static Object getObject(Object[] arr_object, long v) {
    }

    static Object getStaticObject(Field field0) {
    }

    static Unsafe getUnsafe() {

        final class com.google.protobuf.UnsafeUtil.1 implements PrivilegedExceptionAction {
            @Override
            public Object run() throws Exception {
                return this.run();
            }

            public Unsafe run() throws Exception {
            }
        }

    }

    static boolean hasUnsafeArrayOperations() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static boolean hasUnsafeByteBufferOperations() {
    }

    static int mismatch(byte[] arr_b, int v, byte[] arr_b1, int v1, int v2) {
    }

    static long objectFieldOffset(Field field0) {
    }

    static void putBoolean(Object object0, long v, boolean z) {
        UnsafeUtil.MEMORY_ACCESSOR.putBoolean(object0, v, z);
    }

    static void putBoolean(boolean[] arr_z, long v, boolean z) {
    }

    static void putByte(long v, byte b) {
    }

    static void putByte(Object object0, long v, byte b) {
    }

    static void putByte(byte[] arr_b, long v, byte b) {
    }

    static void putDouble(Object object0, long v, double f) {
    }

    static void putDouble(double[] arr_f, long v, double f) {
    }

    static void putFloat(Object object0, long v, float f) {
    }

    static void putFloat(float[] arr_f, long v, float f) {
    }

    static void putInt(long v, int v1) {
    }

    static void putInt(Object object0, long v, int v1) {
    }

    static void putInt(int[] arr_v, long v, int v1) {
    }

    static void putLong(long v, long v1) {
    }

    static void putLong(Object object0, long v, long v1) {
    }

    static void putLong(long[] arr_v, long v, long v1) {
    }

    static void putObject(Object object0, long v, Object object1) {
    }

    static void putObject(Object[] arr_object, long v, Object object0) {
    }

    private static boolean supportsUnsafeArrayOperations() {
    }

    private static boolean supportsUnsafeByteBufferOperations() {
    }
}

