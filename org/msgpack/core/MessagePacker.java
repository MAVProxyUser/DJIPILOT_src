package org.msgpack.core;

import java.io.Closeable;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import org.msgpack.core.buffer.MessageBuffer;
import org.msgpack.core.buffer.MessageBufferOutput;
import org.msgpack.value.Value;

public class MessagePacker implements Closeable {
    private static final int UTF_8_MAX_CHAR_SIZE;
    private MessageBuffer buffer;
    private final int bufferFlushThreshold;
    private CharsetEncoder encoder;
    protected MessageBufferOutput out;
    private int position;
    private final int smallStringOptimizationThreshold;
    private final boolean str8FormatSupport;
    private long totalFlushBytes;

    protected MessagePacker(MessageBufferOutput messageBufferOutput0, PackerConfig messagePack$PackerConfig0) {
    }

    public MessagePacker addPayload(byte[] arr_b) throws IOException {
    }

    public MessagePacker addPayload(byte[] arr_b, int v, int v1) throws IOException {
        int v2 = this.position;
        if(this.buffer.size() - v2 >= v1 && v1 <= this.bufferFlushThreshold) {
            this.buffer.putBytes(v2, arr_b, v, v1);
            this.position += v1;
            return this;
        }
        this.flush();
        this.out.add(arr_b, v, v1);
        this.totalFlushBytes += (long)v1;
        return this;
    }

    @Override
    public void close() throws IOException {
    }

    private int encodeStringToBufferAt(int v, String s) {
    }

    private void ensureCapacity(int v) throws IOException {
    }

    public void flush() throws IOException {
        if(this.position > 0) {
            this.flushBuffer();
        }
        this.out.flush();
    }

    private void flushBuffer() throws IOException {
    }

    public long getTotalWrittenBytes() {
    }

    public MessagePacker packArrayHeader(int v) throws IOException {
    }

    public MessagePacker packBigInteger(BigInteger bigInteger0) throws IOException {
    }

    public MessagePacker packBinaryHeader(int v) throws IOException {
    }

    public MessagePacker packBoolean(boolean z) throws IOException {
    }

    public MessagePacker packByte(byte b) throws IOException {
    }

    public MessagePacker packDouble(double f) throws IOException {
    }

    public MessagePacker packExtensionTypeHeader(byte b, int v) throws IOException {
        if(v < 0x100) {
            if(v > 0 && (v - 1 & v) == 0) {
                switch(v) {
                    case 1: {
                        this.writeByteAndByte(-44, b);
                        return this;
                    }
                    case 2: {
                        this.writeByteAndByte(-43, b);
                        return this;
                    }
                    case 4: {
                        this.writeByteAndByte(-42, b);
                        return this;
                    }
                    case 8: {
                        this.writeByteAndByte(-41, b);
                        return this;
                    }
                    case 16: {
                        break;
                    }
                    default: {
                        this.writeByteAndByte(-57, ((byte)v));
                        this.writeByte(b);
                        return this;
                    }
                }
                this.writeByteAndByte(-40, b);
                return this;
            }
            this.writeByteAndByte(-57, ((byte)v));
            this.writeByte(b);
            return this;
        }
        if(v < 0x10000) {
            this.writeByteAndShort(-56, ((short)v));
            this.writeByte(b);
            return this;
        }
        this.writeByteAndInt(-55, v);
        this.writeByte(b);
        return this;
    }

    public MessagePacker packFloat(float f) throws IOException {
        this.writeByteAndFloat(-54, f);
        return this;
    }

    public MessagePacker packInt(int v) throws IOException {
    }

    public MessagePacker packLong(long v) throws IOException {
    }

    public MessagePacker packMapHeader(int v) throws IOException {
    }

    public MessagePacker packNil() throws IOException {
    }

    public MessagePacker packRawStringHeader(int v) throws IOException {
    }

    public MessagePacker packShort(short v) throws IOException {
    }

    public MessagePacker packString(String s) throws IOException {
    }

    private void packStringWithGetBytes(String s) throws IOException {
        byte[] arr_b = s.getBytes(MessagePack.UTF8);
        this.packRawStringHeader(arr_b.length);
        this.addPayload(arr_b);
    }

    public MessagePacker packValue(Value value0) throws IOException {
    }

    private void prepareEncoder() {
        if(this.encoder == null) {
            this.encoder = MessagePack.UTF8.newEncoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE);
        }
        this.encoder.reset();
    }

    public MessageBufferOutput reset(MessageBufferOutput messageBufferOutput0) throws IOException {
    }

    private void writeByte(byte b) throws IOException {
    }

    private void writeByteAndByte(byte b, byte b1) throws IOException {
    }

    private void writeByteAndDouble(byte b, double f) throws IOException {
    }

    private void writeByteAndFloat(byte b, float f) throws IOException {
    }

    private void writeByteAndInt(byte b, int v) throws IOException {
        this.ensureCapacity(5);
        int v1 = this.position;
        this.position = v1 + 1;
        this.buffer.putByte(v1, b);
        this.buffer.putInt(this.position, v);
        this.position += 4;
    }

    private void writeByteAndLong(byte b, long v) throws IOException {
        this.ensureCapacity(9);
        int v1 = this.position;
        this.position = v1 + 1;
        this.buffer.putByte(v1, b);
        this.buffer.putLong(this.position, v);
        this.position += 8;
    }

    private void writeByteAndShort(byte b, short v) throws IOException {
    }

    private void writeInt(int v) throws IOException {
    }

    private void writeLong(long v) throws IOException {
    }

    public MessagePacker writePayload(byte[] arr_b) throws IOException {
    }

    public MessagePacker writePayload(byte[] arr_b, int v, int v1) throws IOException {
    }

    private void writeShort(short v) throws IOException {
        this.ensureCapacity(2);
        this.buffer.putShort(this.position, v);
        this.position += 2;
    }
}

