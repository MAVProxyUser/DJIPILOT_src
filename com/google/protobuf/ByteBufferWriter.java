package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;

final class ByteBufferWriter {
    private static final ThreadLocal BUFFER;
    private static final float BUFFER_REALLOCATION_THRESHOLD;
    private static final long CHANNEL_FIELD_OFFSET;
    private static final Class FILE_OUTPUT_STREAM_CLASS;
    private static final int MAX_CACHED_BUFFER_SIZE;
    private static final int MIN_CACHED_BUFFER_SIZE;

    static {
        ByteBufferWriter.BUFFER = new ThreadLocal();
        ByteBufferWriter.FILE_OUTPUT_STREAM_CLASS = ByteBufferWriter.safeGetClass("java.io.FileOutputStream");
        ByteBufferWriter.CHANNEL_FIELD_OFFSET = ByteBufferWriter.getChannelFieldOffset(ByteBufferWriter.FILE_OUTPUT_STREAM_CLASS);
    }

    static void clearCachedBuffer() {
    }

    private static byte[] getBuffer() {
        SoftReference softReference0 = (SoftReference)ByteBufferWriter.BUFFER.get();
        return softReference0 == null ? null : ((byte[])softReference0.get());
    }

    private static long getChannelFieldOffset(Class class0) {
    }

    private static byte[] getOrCreateBuffer(int v) {
        int v1 = Math.max(v, 0x400);
        byte[] arr_b = ByteBufferWriter.getBuffer();
        if(arr_b == null || (ByteBufferWriter.needToReallocate(v1, arr_b.length))) {
            arr_b = new byte[v1];
            if(v1 <= 0x4000) {
                ByteBufferWriter.setBuffer(arr_b);
            }
        }
        return arr_b;
    }

    private static boolean needToReallocate(int v, int v1) {
        return v1 < v && ((((float)v1) < ((float)v) * 0.5f));
    }

    private static Class safeGetClass(String s) {
    }

    private static void setBuffer(byte[] arr_b) {
    }

    static void write(ByteBuffer byteBuffer0, OutputStream outputStream0) throws IOException {
    }

    private static boolean writeToChannel(ByteBuffer byteBuffer0, OutputStream outputStream0) throws IOException {
    }
}

