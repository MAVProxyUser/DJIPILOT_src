package org.msgpack.core.buffer;

import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import sun.misc.Unsafe;

public class MessageBuffer {
    static final boolean $assertionsDisabled;
    static final int ARRAY_BYTE_BASE_OFFSET;
    private static final String BIGENDIAN_MESSAGE_BUFFER;
    private static final String DEFAULT_MESSAGE_BUFFER;
    private static final String UNIVERSAL_MESSAGE_BUFFER;
    protected final long address;
    protected final Object base;
    static final boolean isUniversalBuffer;
    private static final Constructor mbArrConstructor;
    protected final int size;
    static final Unsafe unsafe;

    static {
    }

    protected MessageBuffer(Object object0, long v, int v1) {
    }

    MessageBuffer(byte[] arr_b, int v, int v1) {
    }

    public static MessageBuffer allocate(int v) {
    }

    public byte[] array() {
    }

    public int arrayOffset() {
    }

    public void copyTo(int v, MessageBuffer messageBuffer0, int v1, int v2) {
    }

    public boolean getBoolean(int v) {
    }

    public byte getByte(int v) {
    }

    public void getBytes(int v, int v1, ByteBuffer byteBuffer0) {
    }

    public void getBytes(int v, byte[] arr_b, int v1, int v2) {
    }

    public double getDouble(int v) {
    }

    public float getFloat(int v) {
    }

    public int getInt(int v) {
    }

    public long getLong(int v) {
    }

    public short getShort(int v) {
    }

    private static MessageBuffer newMessageBuffer(byte[] arr_b, int v, int v1) {
    }

    public void putBoolean(int v, boolean z) {
        MessageBuffer.unsafe.putBoolean(this.base, this.address + ((long)v), z);
    }

    public void putByte(int v, byte b) {
    }

    public void putByteBuffer(int v, ByteBuffer byteBuffer0, int v1) {
    }

    public void putBytes(int v, byte[] arr_b, int v1, int v2) {
    }

    public void putDouble(int v, double f) {
        this.putLong(v, Double.doubleToRawLongBits(f));
    }

    public void putFloat(int v, float f) {
    }

    public void putInt(int v, int v1) {
        MessageBuffer.unsafe.putInt(this.base, this.address + ((long)v), Integer.reverseBytes(v1));
    }

    public void putLong(int v, long v1) {
    }

    public void putShort(int v, short v1) {
    }

    public static void releaseBuffer(MessageBuffer messageBuffer0) {
    }

    public int size() {
    }

    public MessageBuffer slice(int v, int v1) {
    }

    public ByteBuffer sliceAsByteBuffer() {
    }

    public ByteBuffer sliceAsByteBuffer(int v, int v1) {
        return ByteBuffer.wrap(((byte[])this.base), ((int)(this.address - ((long)MessageBuffer.ARRAY_BYTE_BASE_OFFSET) + ((long)v))), v1);
    }

    public byte[] toByteArray() {
        byte[] arr_b = new byte[this.size()];
        MessageBuffer.unsafe.copyMemory(this.base, this.address, arr_b, ((long)MessageBuffer.ARRAY_BYTE_BASE_OFFSET), ((long)this.size()));
        return arr_b;
    }

    public String toHexString(int v, int v1) {
    }

    public static MessageBuffer wrap(byte[] arr_b) {
        return MessageBuffer.newMessageBuffer(arr_b, 0, arr_b.length);
    }

    public static MessageBuffer wrap(byte[] arr_b, int v, int v1) {
    }
}

