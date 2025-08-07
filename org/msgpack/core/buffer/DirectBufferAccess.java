package org.msgpack.core.buffer;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

class DirectBufferAccess {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class DirectBufferConstructorType extends Enum {
        private static final DirectBufferConstructorType[] $VALUES;
        public static final enum DirectBufferConstructorType ARGS_INT_INT;
        public static final enum DirectBufferConstructorType ARGS_LONG_INT;
        public static final enum DirectBufferConstructorType ARGS_LONG_INT_REF;
        public static final enum DirectBufferConstructorType ARGS_MB_INT_INT;

        static {
        }

        private DirectBufferConstructorType(String s, int v) {
        }

        public static DirectBufferConstructorType valueOf(String s) {
        }

        public static DirectBufferConstructorType[] values() {
        }
    }

    static Constructor byteBufferConstructor;
    static DirectBufferConstructorType directBufferConstructorType;
    static Class directByteBufferClass;
    static Method mClean;
    static Method mCleaner;
    static Method mGetAddress;
    static Method memoryBlockWrapFromJni;

    static {
        DirectBufferConstructorType directBufferAccess$DirectBufferConstructorType0;
        Constructor constructor0;
        try {
            DirectBufferAccess.directByteBufferClass = ClassLoader.getSystemClassLoader().loadClass("java.nio.DirectByteBuffer");
            Method method0 = null;
            try {
                constructor0 = DirectBufferAccess.directByteBufferClass.getDeclaredConstructor(Long.TYPE, Integer.TYPE, Object.class);
                directBufferAccess$DirectBufferConstructorType0 = DirectBufferConstructorType.ARGS_LONG_INT_REF;
            }
            catch(NoSuchMethodException unused_ex) {
                try {
                    constructor0 = DirectBufferAccess.directByteBufferClass.getDeclaredConstructor(Long.TYPE, Integer.TYPE);
                    directBufferAccess$DirectBufferConstructorType0 = DirectBufferConstructorType.ARGS_LONG_INT;
                }
                catch(NoSuchMethodException unused_ex) {
                    try {
                        constructor0 = DirectBufferAccess.directByteBufferClass.getDeclaredConstructor(Integer.TYPE, Integer.TYPE);
                        directBufferAccess$DirectBufferConstructorType0 = DirectBufferConstructorType.ARGS_INT_INT;
                    }
                    catch(NoSuchMethodException unused_ex) {
                        Class class0 = Class.forName("java.nio.MemoryBlock");
                        Method method1 = class0.getDeclaredMethod("wrapFromJni", Integer.TYPE, Long.TYPE);
                        method1.setAccessible(true);
                        Constructor constructor1 = DirectBufferAccess.directByteBufferClass.getDeclaredConstructor(class0, Integer.TYPE, Integer.TYPE);
                        directBufferAccess$DirectBufferConstructorType0 = DirectBufferConstructorType.ARGS_MB_INT_INT;
                        constructor0 = constructor1;
                        method0 = method1;
                    }
                }
            }
            DirectBufferAccess.byteBufferConstructor = constructor0;
            DirectBufferAccess.directBufferConstructorType = directBufferAccess$DirectBufferConstructorType0;
            DirectBufferAccess.memoryBlockWrapFromJni = method0;
            if(DirectBufferAccess.byteBufferConstructor != null) {
                DirectBufferAccess.byteBufferConstructor.setAccessible(true);
                DirectBufferAccess.mGetAddress = DirectBufferAccess.directByteBufferClass.getDeclaredMethod("address");
                DirectBufferAccess.mGetAddress.setAccessible(true);
                DirectBufferAccess.mCleaner = DirectBufferAccess.directByteBufferClass.getDeclaredMethod("cleaner");
                DirectBufferAccess.mCleaner.setAccessible(true);
                DirectBufferAccess.mClean = DirectBufferAccess.mCleaner.getReturnType().getDeclaredMethod("clean");
                DirectBufferAccess.mClean.setAccessible(true);
                return;
            }
            throw new RuntimeException("Constructor of DirectByteBuffer is not found");
        }
        catch(Exception exception0) {
            throw new RuntimeException(exception0);
        }
    }

    static void clean(Object object0) {
    }

    static long getAddress(Object object0) {
    }

    static boolean isDirectByteBufferInstance(Object object0) {
    }

    static ByteBuffer newByteBuffer(long v, int v1, int v2, ByteBuffer byteBuffer0) {
    }

    class org.msgpack.core.buffer.DirectBufferAccess.1 {
        static final int[] $SwitchMap$org$msgpack$core$buffer$DirectBufferAccess$DirectBufferConstructorType;

        static {
        }
    }

}

