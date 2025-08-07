package org.msgpack.core.buffer;

import java.nio.ByteBuffer;
import org.msgpack.core.Preconditions;

public class MessageBufferU extends MessageBuffer {
    static final boolean $assertionsDisabled;
    private final ByteBuffer wrap;

    static {
    }

    private MessageBufferU(Object object0, long v, int v1, ByteBuffer byteBuffer0) {
    }

    MessageBufferU(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public void copyTo(int v, MessageBuffer messageBuffer0, int v1, int v2) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public boolean getBoolean(int v) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public byte getByte(int v) {
        return this.wrap.get(v);
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public void getBytes(int v, int v1, ByteBuffer byteBuffer0) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public void getBytes(int v, byte[] arr_b, int v1, int v2) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public double getDouble(int v) {
        return this.wrap.getDouble(v);
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public float getFloat(int v) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public int getInt(int v) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public long getLong(int v) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public short getShort(int v) {
        return this.wrap.getShort(v);
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public void putBoolean(int v, boolean z) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public void putByte(int v, byte b) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public void putByteBuffer(int v, ByteBuffer byteBuffer0, int v1) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public void putBytes(int v, byte[] arr_b, int v1, int v2) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public void putDouble(int v, double f) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public void putFloat(int v, float f) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public void putInt(int v, int v1) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public void putLong(int v, long v1) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public void putShort(int v, short v1) {
    }

    private void resetBufferPosition() {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public MessageBuffer slice(int v, int v1) {
    }

    public MessageBufferU slice(int v, int v1) {
        MessageBufferU messageBufferU0;
        if(v == 0 && v1 == this.size()) {
            return this;
        }
        int v2 = v + v1;
        Preconditions.checkArgument(v2 <= this.size());
        try {
            this.wrap.position(v);
            this.wrap.limit(v2);
            messageBufferU0 = new MessageBufferU(this.base, ((long)v) + this.address, v1, this.wrap.slice());
        }
        catch(Throwable throwable0) {
            this.resetBufferPosition();
            throw throwable0;
        }
        this.resetBufferPosition();
        return messageBufferU0;
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public ByteBuffer sliceAsByteBuffer() {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public ByteBuffer sliceAsByteBuffer(int v, int v1) {
    }

    @Override  // org.msgpack.core.buffer.MessageBuffer
    public byte[] toByteArray() {
    }
}

