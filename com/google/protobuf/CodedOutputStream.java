package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class CodedOutputStream extends ByteOutput {
    static abstract class AbstractBufferedEncoder extends CodedOutputStream {
        final byte[] buffer;
        final int limit;
        int position;
        int totalBytesWritten;

        AbstractBufferedEncoder(int v) {
        }

        final void buffer(byte b) {
        }

        final void bufferFixed32NoTag(int v) {
        }

        final void bufferFixed64NoTag(long v) {
        }

        final void bufferInt32NoTag(int v) {
        }

        final void bufferTag(int v, int v1) {
            this.bufferUInt32NoTag(WireFormat.makeTag(v, v1));
        }

        final void bufferUInt32NoTag(int v) {
        }

        final void bufferUInt64NoTag(long v) {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final int spaceLeft() {
        }
    }

    static class ArrayEncoder extends CodedOutputStream {
        private final byte[] buffer;
        private final int limit;
        private final int offset;
        private int position;

        ArrayEncoder(byte[] arr_b, int v, int v1) {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void flush() {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final int spaceLeft() {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void write(byte b) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void write(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void write(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeBool(int v, boolean z) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeByteArray(int v, byte[] arr_b) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeByteArray(int v, byte[] arr_b, int v1, int v2) throws IOException {
            this.writeTag(v, 2);
            this.writeByteArrayNoTag(arr_b, v1, v2);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeByteArrayNoTag(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeByteBuffer(int v, ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeBytes(int v, ByteString byteString0) throws IOException {
            this.writeTag(v, 2);
            this.writeBytesNoTag(byteString0);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeBytesNoTag(ByteString byteString0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeFixed32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeFixed32NoTag(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeFixed64(int v, long v1) throws IOException {
            this.writeTag(v, 1);
            this.writeFixed64NoTag(v1);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeFixed64NoTag(long v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeInt32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeInt32NoTag(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeLazy(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeLazy(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeMessage(int v, MessageLite messageLite0) throws IOException {
            this.writeTag(v, 2);
            this.writeMessageNoTag(messageLite0);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        final void writeMessage(int v, MessageLite messageLite0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeMessageNoTag(MessageLite messageLite0) throws IOException {
            this.writeUInt32NoTag(messageLite0.getSerializedSize());
            messageLite0.writeTo(this);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        final void writeMessageNoTag(MessageLite messageLite0, Schema schema0) throws IOException {
            this.writeUInt32NoTag(((AbstractMessageLite)messageLite0).getSerializedSize(schema0));
            schema0.writeTo(messageLite0, this.wrapper);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeMessageSetExtension(int v, MessageLite messageLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeRawBytes(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeRawMessageSetExtension(int v, ByteString byteString0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeString(int v, String s) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeStringNoTag(String s) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeTag(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeUInt32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeUInt32NoTag(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeUInt64(int v, long v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public final void writeUInt64NoTag(long v) throws IOException {
            if(this.spaceLeft() >= 10) {
                while((v & 0xFFFFFFFFFFFFFF80L) != 0L) {
                    int v1 = this.position;
                    this.position = v1 + 1;
                    UnsafeUtil.putByte(this.buffer, ((long)v1), ((byte)(((int)v) & 0x7F | 0x80)));
                    v >>>= 7;
                }
                int v2 = this.position;
                this.position = v2 + 1;
                UnsafeUtil.putByte(this.buffer, ((long)v2), ((byte)(((int)v))));
                return;
            }
            while(true) {
                if((v & 0xFFFFFFFFFFFFFF80L) != 0L) {
                    goto label_17;
                }
                try {
                    int v3 = this.position;
                    this.position = v3 + 1;
                    this.buffer[v3] = (byte)(((int)v));
                    return;
                label_17:
                    int v4 = this.position;
                    this.position = v4 + 1;
                    this.buffer[v4] = (byte)(((int)v) & 0x7F | 0x80);
                }
                catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", ((int)this.position), ((int)this.limit), ((int)1)), indexOutOfBoundsException0);
                }
                v >>>= 7;
            }
        }
    }

    static final class ByteOutputEncoder extends AbstractBufferedEncoder {
        private final ByteOutput out;

        ByteOutputEncoder(ByteOutput byteOutput0, int v) {
        }

        private void doFlush() throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void flush() throws IOException {
        }

        private void flushIfNotAvailable(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void write(byte b) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void write(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeBool(int v, boolean z) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int v, byte[] arr_b) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int v, byte[] arr_b, int v1, int v2) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteBuffer(int v, ByteBuffer byteBuffer0) throws IOException {
            this.writeTag(v, 2);
            this.writeUInt32NoTag(byteBuffer0.capacity());
            this.writeRawBytes(byteBuffer0);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeBytes(int v, ByteString byteString0) throws IOException {
            this.writeTag(v, 2);
            this.writeBytesNoTag(byteString0);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed64(int v, long v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeInt32(int v, int v1) throws IOException {
            this.flushIfNotAvailable(20);
            this.bufferTag(v, 0);
            this.bufferInt32NoTag(v1);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeInt32NoTag(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeLazy(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeLazy(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeMessage(int v, MessageLite messageLite0) throws IOException {
            this.writeTag(v, 2);
            this.writeMessageNoTag(messageLite0);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        void writeMessage(int v, MessageLite messageLite0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        void writeMessageNoTag(MessageLite messageLite0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int v, MessageLite messageLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int v, ByteString byteString0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeString(int v, String s) throws IOException {
            this.writeTag(v, 2);
            this.writeStringNoTag(s);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeStringNoTag(String s) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeTag(int v, int v1) throws IOException {
            this.writeUInt32NoTag(WireFormat.makeTag(v, v1));
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int v) throws IOException {
            this.flushIfNotAvailable(5);
            this.bufferUInt32NoTag(v);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt64(int v, long v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long v) throws IOException {
        }
    }

    static final class HeapNioEncoder extends ArrayEncoder {
        private final ByteBuffer byteBuffer;
        private int initialPosition;

        HeapNioEncoder(ByteBuffer byteBuffer0) {
            super(byteBuffer0.array(), byteBuffer0.arrayOffset() + byteBuffer0.position(), byteBuffer0.remaining());
            this.byteBuffer = byteBuffer0;
            this.initialPosition = byteBuffer0.position();
        }

        @Override  // com.google.protobuf.CodedOutputStream$ArrayEncoder
        public void flush() {
        }
    }

    public static class OutOfSpaceException extends IOException {
        private static final String MESSAGE;
        private static final long serialVersionUID;

        OutOfSpaceException() {
        }

        OutOfSpaceException(String s) {
        }

        OutOfSpaceException(String s, Throwable throwable0) {
        }

        OutOfSpaceException(Throwable throwable0) {
        }
    }

    static final class OutputStreamEncoder extends AbstractBufferedEncoder {
        private final OutputStream out;

        OutputStreamEncoder(OutputStream outputStream0, int v) {
        }

        private void doFlush() throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void flush() throws IOException {
        }

        private void flushIfNotAvailable(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void write(byte b) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void write(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeBool(int v, boolean z) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int v, byte[] arr_b) throws IOException {
            this.writeByteArray(v, arr_b, 0, arr_b.length);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int v, byte[] arr_b, int v1, int v2) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteBuffer(int v, ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeBytes(int v, ByteString byteString0) throws IOException {
            this.writeTag(v, 2);
            this.writeBytesNoTag(byteString0);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed32(int v, int v1) throws IOException {
            this.flushIfNotAvailable(14);
            this.bufferTag(v, 5);
            this.bufferFixed32NoTag(v1);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int v) throws IOException {
            this.flushIfNotAvailable(4);
            this.bufferFixed32NoTag(v);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed64(int v, long v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeInt32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeInt32NoTag(int v) throws IOException {
            if(v >= 0) {
                this.writeUInt32NoTag(v);
                return;
            }
            this.writeUInt64NoTag(((long)v));
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeLazy(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeLazy(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeMessage(int v, MessageLite messageLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        void writeMessage(int v, MessageLite messageLite0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        void writeMessageNoTag(MessageLite messageLite0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int v, MessageLite messageLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int v, ByteString byteString0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeString(int v, String s) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeStringNoTag(String s) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeTag(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt32(int v, int v1) throws IOException {
            this.flushIfNotAvailable(20);
            this.bufferTag(v, 0);
            this.bufferUInt32NoTag(v1);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt64(int v, long v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long v) throws IOException {
        }
    }

    static final class SafeDirectNioEncoder extends CodedOutputStream {
        private final ByteBuffer buffer;
        private final int initialPosition;
        private final ByteBuffer originalBuffer;

        SafeDirectNioEncoder(ByteBuffer byteBuffer0) {
        }

        private void encode(String s) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void flush() {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public int spaceLeft() {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void write(byte b) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void write(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeBool(int v, boolean z) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int v, byte[] arr_b) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int v, byte[] arr_b, int v1, int v2) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteBuffer(int v, ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeBytes(int v, ByteString byteString0) throws IOException {
            this.writeTag(v, 2);
            this.writeBytesNoTag(byteString0);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int v) throws IOException {
            try {
                this.buffer.putInt(v);
                return;
            }
            catch(BufferOverflowException bufferOverflowException0) {
                throw new OutOfSpaceException(bufferOverflowException0);
            }
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed64(int v, long v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeInt32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeInt32NoTag(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeLazy(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeLazy(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeMessage(int v, MessageLite messageLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        void writeMessage(int v, MessageLite messageLite0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        void writeMessageNoTag(MessageLite messageLite0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int v, MessageLite messageLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int v, ByteString byteString0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeString(int v, String s) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeStringNoTag(String s) throws IOException {
            int v = this.buffer.position();
            try {
                int v1 = SafeDirectNioEncoder.computeUInt32SizeNoTag(s.length());
                if(v1 == SafeDirectNioEncoder.computeUInt32SizeNoTag(s.length() * 3)) {
                    int v2 = this.buffer.position() + v1;
                    this.buffer.position(v2);
                    this.encode(s);
                    int v3 = this.buffer.position();
                    this.buffer.position(v);
                    this.writeUInt32NoTag(v3 - v2);
                    this.buffer.position(v3);
                    return;
                }
                this.writeUInt32NoTag(Utf8.encodedLength(s));
                this.encode(s);
                return;
            }
            catch(UnpairedSurrogateException utf8$UnpairedSurrogateException0) {
                this.buffer.position(v);
                this.inefficientWriteStringNoTag(s, utf8$UnpairedSurrogateException0);
                return;
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                throw new OutOfSpaceException(illegalArgumentException0);
            }
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeTag(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt32(int v, int v1) throws IOException {
            this.writeTag(v, 0);
            this.writeUInt32NoTag(v1);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt64(int v, long v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long v) throws IOException {
        }
    }

    static final class UnsafeDirectNioEncoder extends CodedOutputStream {
        private final long address;
        private final ByteBuffer buffer;
        private final long initialPosition;
        private final long limit;
        private final long oneVarintLimit;
        private final ByteBuffer originalBuffer;
        private long position;

        UnsafeDirectNioEncoder(ByteBuffer byteBuffer0) {
        }

        private int bufferPos(long v) {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void flush() {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
        }

        static boolean isSupported() {
        }

        private void repositionBuffer(long v) {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public int spaceLeft() {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void write(byte b) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void write(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeBool(int v, boolean z) throws IOException {
            this.writeTag(v, 0);
            this.write(((byte)z));
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int v, byte[] arr_b) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int v, byte[] arr_b, int v1, int v2) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeByteBuffer(int v, ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeBytes(int v, ByteString byteString0) throws IOException {
            this.writeTag(v, 2);
            this.writeBytesNoTag(byteString0);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed32(int v, int v1) throws IOException {
            this.writeTag(v, 5);
            this.writeFixed32NoTag(v1);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed64(int v, long v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeInt32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeInt32NoTag(int v) throws IOException {
            if(v >= 0) {
                this.writeUInt32NoTag(v);
                return;
            }
            this.writeUInt64NoTag(((long)v));
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeLazy(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeLazy(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeMessage(int v, MessageLite messageLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        void writeMessage(int v, MessageLite messageLite0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        void writeMessageNoTag(MessageLite messageLite0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int v, MessageLite messageLite0) throws IOException {
            this.writeTag(1, 3);
            this.writeUInt32(2, v);
            this.writeMessage(3, messageLite0);
            this.writeTag(1, 4);
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int v, ByteString byteString0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeString(int v, String s) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeStringNoTag(String s) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeTag(int v, int v1) throws IOException {
            this.writeUInt32NoTag(WireFormat.makeTag(v, v1));
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt64(int v, long v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long v) throws IOException {
        }
    }

    public static final int DEFAULT_BUFFER_SIZE;
    private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS;
    public static final int LITTLE_ENDIAN_32_SIZE;
    private static final Logger logger;
    private boolean serializationDeterministic;
    CodedOutputStreamWriter wrapper;

    static {
    }

    private CodedOutputStream() {
    }

    CodedOutputStream(com.google.protobuf.CodedOutputStream.1 codedOutputStream$10) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static boolean access$100() {
    }

    public final void checkNoSpaceLeft() {
        if(this.spaceLeft() == 0) {
            return;
        }
        throw new IllegalStateException("Did not write as much data as expected.");
    }

    public static int computeBoolSize(int v, boolean z) {
    }

    public static int computeBoolSizeNoTag(boolean z) {
        return 1;
    }

    public static int computeByteArraySize(int v, byte[] arr_b) {
    }

    public static int computeByteArraySizeNoTag(byte[] arr_b) {
    }

    public static int computeByteBufferSize(int v, ByteBuffer byteBuffer0) {
    }

    public static int computeByteBufferSizeNoTag(ByteBuffer byteBuffer0) {
    }

    public static int computeBytesSize(int v, ByteString byteString0) {
    }

    public static int computeBytesSizeNoTag(ByteString byteString0) {
    }

    public static int computeDoubleSize(int v, double f) {
    }

    public static int computeDoubleSizeNoTag(double f) {
    }

    public static int computeEnumSize(int v, int v1) {
    }

    public static int computeEnumSizeNoTag(int v) {
    }

    public static int computeFixed32Size(int v, int v1) {
        return CodedOutputStream.computeTagSize(v) + 4;
    }

    public static int computeFixed32SizeNoTag(int v) {
    }

    public static int computeFixed64Size(int v, long v1) {
    }

    public static int computeFixed64SizeNoTag(long v) {
    }

    public static int computeFloatSize(int v, float f) {
    }

    public static int computeFloatSizeNoTag(float f) {
    }

    public static int computeGroupSize(int v, MessageLite messageLite0) {
    }

    static int computeGroupSize(int v, MessageLite messageLite0, Schema schema0) {
    }

    public static int computeGroupSizeNoTag(MessageLite messageLite0) {
    }

    static int computeGroupSizeNoTag(MessageLite messageLite0, Schema schema0) {
    }

    public static int computeInt32Size(int v, int v1) {
        return CodedOutputStream.computeTagSize(v) + CodedOutputStream.computeInt32SizeNoTag(v1);
    }

    public static int computeInt32SizeNoTag(int v) {
    }

    public static int computeInt64Size(int v, long v1) {
    }

    public static int computeInt64SizeNoTag(long v) {
    }

    public static int computeLazyFieldMessageSetExtensionSize(int v, LazyFieldLite lazyFieldLite0) {
    }

    public static int computeLazyFieldSize(int v, LazyFieldLite lazyFieldLite0) {
        return CodedOutputStream.computeTagSize(v) + CodedOutputStream.computeLazyFieldSizeNoTag(lazyFieldLite0);
    }

    public static int computeLazyFieldSizeNoTag(LazyFieldLite lazyFieldLite0) {
        return CodedOutputStream.computeLengthDelimitedFieldSize(lazyFieldLite0.getSerializedSize());
    }

    static int computeLengthDelimitedFieldSize(int v) {
    }

    public static int computeMessageSetExtensionSize(int v, MessageLite messageLite0) {
        return CodedOutputStream.computeTagSize(1) * 2 + CodedOutputStream.computeUInt32Size(2, v) + CodedOutputStream.computeMessageSize(3, messageLite0);
    }

    public static int computeMessageSize(int v, MessageLite messageLite0) {
    }

    static int computeMessageSize(int v, MessageLite messageLite0, Schema schema0) {
        return CodedOutputStream.computeTagSize(v) + CodedOutputStream.computeMessageSizeNoTag(messageLite0, schema0);
    }

    public static int computeMessageSizeNoTag(MessageLite messageLite0) {
    }

    static int computeMessageSizeNoTag(MessageLite messageLite0, Schema schema0) {
        return CodedOutputStream.computeLengthDelimitedFieldSize(((AbstractMessageLite)messageLite0).getSerializedSize(schema0));
    }

    static int computePreferredBufferSize(int v) {
    }

    public static int computeRawMessageSetExtensionSize(int v, ByteString byteString0) {
    }

    public static int computeRawVarint32Size(int v) {
    }

    public static int computeRawVarint64Size(long v) {
    }

    public static int computeSFixed32Size(int v, int v1) {
    }

    public static int computeSFixed32SizeNoTag(int v) {
    }

    public static int computeSFixed64Size(int v, long v1) {
    }

    public static int computeSFixed64SizeNoTag(long v) {
    }

    public static int computeSInt32Size(int v, int v1) {
    }

    public static int computeSInt32SizeNoTag(int v) {
    }

    public static int computeSInt64Size(int v, long v1) {
    }

    public static int computeSInt64SizeNoTag(long v) {
    }

    public static int computeStringSize(int v, String s) {
    }

    public static int computeStringSizeNoTag(String s) {
    }

    public static int computeTagSize(int v) {
    }

    public static int computeUInt32Size(int v, int v1) {
    }

    public static int computeUInt32SizeNoTag(int v) {
    }

    public static int computeUInt64Size(int v, long v1) {
    }

    public static int computeUInt64SizeNoTag(long v) {
        int v1;
        if((0xFFFFFFFFFFFFFF80L & v) == 0L) {
            return 1;
        }
        if(v < 0L) {
            return 10;
        }
        if((0xFFFFFFF800000000L & v) == 0L) {
            v1 = 2;
        }
        else {
            v1 = 6;
            v >>>= 28;
        }
        if((0xFFFFFFFFFFE00000L & v) != 0L) {
            v1 += 2;
            v >>>= 14;
        }
        return (v & 0xFFFFFFFFFFFFC000L) == 0L ? v1 : v1 + 1;
    }

    public static int encodeZigZag32(int v) {
        return v >> 0x1F ^ v << 1;
    }

    public static long encodeZigZag64(long v) {
    }

    public abstract void flush() throws IOException;

    public abstract int getTotalBytesWritten();

    final void inefficientWriteStringNoTag(String s, UnpairedSurrogateException utf8$UnpairedSurrogateException0) throws IOException {
        CodedOutputStream.logger.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", utf8$UnpairedSurrogateException0);
        byte[] arr_b = s.getBytes(Internal.UTF_8);
        try {
            this.writeUInt32NoTag(arr_b.length);
            this.writeLazy(arr_b, 0, arr_b.length);
            return;
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new OutOfSpaceException(indexOutOfBoundsException0);
        }
    }

    boolean isSerializationDeterministic() {
    }

    static CodedOutputStream newInstance(ByteOutput byteOutput0, int v) {
    }

    public static CodedOutputStream newInstance(OutputStream outputStream0) {
    }

    public static CodedOutputStream newInstance(OutputStream outputStream0, int v) {
    }

    public static CodedOutputStream newInstance(ByteBuffer byteBuffer0) {
    }

    public static CodedOutputStream newInstance(ByteBuffer byteBuffer0, int v) {
    }

    public static CodedOutputStream newInstance(byte[] arr_b) {
    }

    public static CodedOutputStream newInstance(byte[] arr_b, int v, int v1) {
    }

    static CodedOutputStream newSafeInstance(ByteBuffer byteBuffer0) {
    }

    static CodedOutputStream newUnsafeInstance(ByteBuffer byteBuffer0) {
        return new UnsafeDirectNioEncoder(byteBuffer0);
    }

    public abstract int spaceLeft();

    public void useDeterministicSerialization() {
        this.serializationDeterministic = true;
    }

    @Override  // com.google.protobuf.ByteOutput
    public abstract void write(byte arg1) throws IOException;

    @Override  // com.google.protobuf.ByteOutput
    public abstract void write(ByteBuffer arg1) throws IOException;

    @Override  // com.google.protobuf.ByteOutput
    public abstract void write(byte[] arg1, int arg2, int arg3) throws IOException;

    public abstract void writeBool(int arg1, boolean arg2) throws IOException;

    public final void writeBoolNoTag(boolean z) throws IOException {
    }

    public abstract void writeByteArray(int arg1, byte[] arg2) throws IOException;

    public abstract void writeByteArray(int arg1, byte[] arg2, int arg3, int arg4) throws IOException;

    public final void writeByteArrayNoTag(byte[] arr_b) throws IOException {
    }

    abstract void writeByteArrayNoTag(byte[] arg1, int arg2, int arg3) throws IOException;

    public abstract void writeByteBuffer(int arg1, ByteBuffer arg2) throws IOException;

    public abstract void writeBytes(int arg1, ByteString arg2) throws IOException;

    public abstract void writeBytesNoTag(ByteString arg1) throws IOException;

    public final void writeDouble(int v, double f) throws IOException {
    }

    public final void writeDoubleNoTag(double f) throws IOException {
    }

    public final void writeEnum(int v, int v1) throws IOException {
    }

    public final void writeEnumNoTag(int v) throws IOException {
    }

    public abstract void writeFixed32(int arg1, int arg2) throws IOException;

    public abstract void writeFixed32NoTag(int arg1) throws IOException;

    public abstract void writeFixed64(int arg1, long arg2) throws IOException;

    public abstract void writeFixed64NoTag(long arg1) throws IOException;

    public final void writeFloat(int v, float f) throws IOException {
        this.writeFixed32(v, Float.floatToRawIntBits(f));
    }

    public final void writeFloatNoTag(float f) throws IOException {
        this.writeFixed32NoTag(Float.floatToRawIntBits(f));
    }

    public final void writeGroup(int v, MessageLite messageLite0) throws IOException {
    }

    final void writeGroup(int v, MessageLite messageLite0, Schema schema0) throws IOException {
    }

    public final void writeGroupNoTag(MessageLite messageLite0) throws IOException {
    }

    final void writeGroupNoTag(MessageLite messageLite0, Schema schema0) throws IOException {
    }

    public abstract void writeInt32(int arg1, int arg2) throws IOException;

    public abstract void writeInt32NoTag(int arg1) throws IOException;

    public final void writeInt64(int v, long v1) throws IOException {
        this.writeUInt64(v, v1);
    }

    public final void writeInt64NoTag(long v) throws IOException {
    }

    @Override  // com.google.protobuf.ByteOutput
    public abstract void writeLazy(ByteBuffer arg1) throws IOException;

    @Override  // com.google.protobuf.ByteOutput
    public abstract void writeLazy(byte[] arg1, int arg2, int arg3) throws IOException;

    public abstract void writeMessage(int arg1, MessageLite arg2) throws IOException;

    abstract void writeMessage(int arg1, MessageLite arg2, Schema arg3) throws IOException;

    public abstract void writeMessageNoTag(MessageLite arg1) throws IOException;

    abstract void writeMessageNoTag(MessageLite arg1, Schema arg2) throws IOException;

    public abstract void writeMessageSetExtension(int arg1, MessageLite arg2) throws IOException;

    public final void writeRawByte(byte b) throws IOException {
    }

    public final void writeRawByte(int v) throws IOException {
        this.write(((byte)v));
    }

    public final void writeRawBytes(ByteString byteString0) throws IOException {
    }

    public abstract void writeRawBytes(ByteBuffer arg1) throws IOException;

    public final void writeRawBytes(byte[] arr_b) throws IOException {
        this.write(arr_b, 0, arr_b.length);
    }

    public final void writeRawBytes(byte[] arr_b, int v, int v1) throws IOException {
    }

    public final void writeRawLittleEndian32(int v) throws IOException {
    }

    @Deprecated
    public final void writeRawLittleEndian64(long v) throws IOException {
        this.writeFixed64NoTag(v);
    }

    public abstract void writeRawMessageSetExtension(int arg1, ByteString arg2) throws IOException;

    public final void writeRawVarint32(int v) throws IOException {
    }

    public final void writeRawVarint64(long v) throws IOException {
    }

    public final void writeSFixed32(int v, int v1) throws IOException {
    }

    public final void writeSFixed32NoTag(int v) throws IOException {
    }

    public final void writeSFixed64(int v, long v1) throws IOException {
    }

    public final void writeSFixed64NoTag(long v) throws IOException {
    }

    public final void writeSInt32(int v, int v1) throws IOException {
    }

    public final void writeSInt32NoTag(int v) throws IOException {
    }

    public final void writeSInt64(int v, long v1) throws IOException {
    }

    public final void writeSInt64NoTag(long v) throws IOException {
        this.writeUInt64NoTag(CodedOutputStream.encodeZigZag64(v));
    }

    public abstract void writeString(int arg1, String arg2) throws IOException;

    public abstract void writeStringNoTag(String arg1) throws IOException;

    public abstract void writeTag(int arg1, int arg2) throws IOException;

    public abstract void writeUInt32(int arg1, int arg2) throws IOException;

    public abstract void writeUInt32NoTag(int arg1) throws IOException;

    public abstract void writeUInt64(int arg1, long arg2) throws IOException;

    public abstract void writeUInt64NoTag(long arg1) throws IOException;

    class com.google.protobuf.CodedOutputStream.1 {
    }

}

