package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;

abstract class BinaryWriter extends ByteOutput implements Writer {
    static final class SafeDirectWriter extends BinaryWriter {
        private ByteBuffer buffer;
        private int limitMinusOne;
        private int pos;

        SafeDirectWriter(BufferAllocator bufferAllocator0, int v) {
        }

        private int bytesWrittenToCurrentBuffer() {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void finishCurrentBuffer() {
        }

        @Override  // com.google.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
        }

        private void nextBuffer() {
        }

        private void nextBuffer(int v) {
        }

        private void nextBuffer(AllocatedBuffer allocatedBuffer0) {
            if(allocatedBuffer0.hasNioBuffer()) {
                ByteBuffer byteBuffer0 = allocatedBuffer0.nioBuffer();
                if(byteBuffer0.isDirect()) {
                    this.finishCurrentBuffer();
                    this.buffers.addFirst(allocatedBuffer0);
                    this.buffer = byteBuffer0;
                    this.buffer.limit(this.buffer.capacity());
                    this.buffer.position(0);
                    this.buffer.order(ByteOrder.LITTLE_ENDIAN);
                    this.limitMinusOne = this.buffer.limit() - 1;
                    this.pos = this.limitMinusOne;
                    return;
                }
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            throw new RuntimeException("Allocated buffer does not have NIO buffer");
        }

        @Override  // com.google.protobuf.BinaryWriter
        void requireSpace(int v) {
        }

        private int spaceLeft() {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void write(byte b) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer0) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void write(byte[] arr_b, int v, int v1) {
            if(this.spaceLeft() < v1) {
                this.nextBuffer(v1);
            }
            this.pos -= v1;
            this.buffer.position(this.pos + 1);
            this.buffer.put(arr_b, v, v1);
        }

        @Override  // com.google.protobuf.Writer
        public void writeBool(int v, boolean z) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeBool(boolean z) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeBytes(int v, ByteString byteString0) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeEndGroup(int v) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeFixed32(int v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeFixed32(int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeFixed64(int v, long v1) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeFixed64(long v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeGroup(int v, Object object0) throws IOException {
        }

        @Override  // com.google.protobuf.Writer
        public void writeGroup(int v, Object object0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeInt32(int v) {
            if(v >= 0) {
                this.writeVarint32(v);
                return;
            }
            this.writeVarint64(((long)v));
        }

        @Override  // com.google.protobuf.Writer
        public void writeInt32(int v, int v1) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer0) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void writeLazy(byte[] arr_b, int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeMessage(int v, Object object0) throws IOException {
        }

        @Override  // com.google.protobuf.Writer
        public void writeMessage(int v, Object object0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeSInt32(int v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeSInt32(int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeSInt64(int v, long v1) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeSInt64(long v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeStartGroup(int v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeString(int v, String s) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeString(String s) {
            this.requireSpace(s.length());
            int v = s.length() - 1;
            this.pos -= v;
            while(v >= 0) {
                int v1 = s.charAt(v);
                if(v1 >= 0x80) {
                    break;
                }
                this.buffer.put(this.pos + v, ((byte)v1));
                --v;
            }
            if(v == -1) {
                --this.pos;
                return;
            }
            this.pos += v;
            while(v >= 0) {
                int v2 = s.charAt(v);
                if(v2 < 0x80) {
                    int v3 = this.pos;
                    if(v3 < 0) {
                        goto label_21;
                    }
                    this.pos = v3 - 1;
                    this.buffer.put(v3, ((byte)v2));
                }
                else {
                label_21:
                    if(v2 < 0x800) {
                        int v4 = this.pos;
                        if(v4 <= 0) {
                            goto label_30;
                        }
                        this.pos = v4 - 1;
                        this.buffer.put(v4, ((byte)(v2 & 0x3F | 0x80)));
                        int v5 = this.pos;
                        this.pos = v5 - 1;
                        this.buffer.put(v5, ((byte)(v2 >>> 6 | 960)));
                    }
                    else {
                    label_30:
                        if(v2 < 0xD800 || 0xDFFF < v2) {
                            int v6 = this.pos;
                            if(v6 <= 1) {
                                goto label_42;
                            }
                            this.pos = v6 - 1;
                            this.buffer.put(v6, ((byte)(v2 & 0x3F | 0x80)));
                            int v7 = this.pos;
                            this.pos = v7 - 1;
                            this.buffer.put(v7, ((byte)(v2 >>> 6 & 0x3F | 0x80)));
                            int v8 = this.pos;
                            this.pos = v8 - 1;
                            this.buffer.put(v8, ((byte)(v2 >>> 12 | 480)));
                        }
                        else {
                        label_42:
                            if(this.pos > 2) {
                                if(v != 0) {
                                    int v9 = s.charAt(v - 1);
                                    if(!Character.isSurrogatePair(((char)v9), ((char)v2))) {
                                        throw new UnpairedSurrogateException(v - 1, v);
                                    }
                                    --v;
                                    int v10 = Character.toCodePoint(((char)v9), ((char)v2));
                                    int v11 = this.pos;
                                    this.pos = v11 - 1;
                                    this.buffer.put(v11, ((byte)(v10 & 0x3F | 0x80)));
                                    int v12 = this.pos;
                                    this.pos = v12 - 1;
                                    this.buffer.put(v12, ((byte)(v10 >>> 6 & 0x3F | 0x80)));
                                    int v13 = this.pos;
                                    this.pos = v13 - 1;
                                    this.buffer.put(v13, ((byte)(v10 >>> 12 & 0x3F | 0x80)));
                                    int v14 = this.pos;
                                    this.pos = v14 - 1;
                                    this.buffer.put(v14, ((byte)(v10 >>> 18 | 0xF0)));
                                    goto label_64;
                                }
                                throw new UnpairedSurrogateException(v - 1, v);
                            }
                            else {
                                this.requireSpace(v);
                                ++v;
                            }
                        }
                    }
                }
            label_64:
                --v;
            }
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeTag(int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeUInt32(int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeUInt64(int v, long v1) {
            this.requireSpace(15);
            this.writeVarint64(v1);
            this.writeTag(v, 0);
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeVarint32(int v) {
            if((v & 0xFFFFFF80) == 0) {
                this.writeVarint32OneByte(v);
                return;
            }
            if((v & 0xFFFFC000) == 0) {
                this.writeVarint32TwoBytes(v);
                return;
            }
            if((0xFFE00000 & v) == 0) {
                this.writeVarint32ThreeBytes(v);
                return;
            }
            if((0xF0000000 & v) == 0) {
                this.writeVarint32FourBytes(v);
                return;
            }
            this.writeVarint32FiveBytes(v);
        }

        private void writeVarint32FiveBytes(int v) {
            int v1 = this.pos;
            this.pos = v1 - 1;
            this.buffer.put(v1, ((byte)(v >>> 28)));
            this.pos += -4;
            this.buffer.putInt(this.pos + 1, v & 0x7F | 0x80 | ((v >>> 21 & 0x7F | 0x80) << 24 | (v >>> 14 & 0x7F | 0x80) << 16 | (v >>> 7 & 0x7F | 0x80) << 8));
        }

        private void writeVarint32FourBytes(int v) {
            this.pos += -4;
            this.buffer.putInt(this.pos + 1, v & 0x7F | 0x80 | ((0xFE00000 & v) << 3 | (0x1FC000 & v | 0x200000) << 2 | (v & 0x3F80 | 0x4000) << 1));
        }

        private void writeVarint32OneByte(int v) {
        }

        private void writeVarint32ThreeBytes(int v) {
        }

        private void writeVarint32TwoBytes(int v) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeVarint64(long v) {
        }

        private void writeVarint64EightBytes(long v) {
            this.pos += -8;
            this.buffer.putLong(this.pos + 1, v & 0x7FL | 0x80L | ((0xFE000000000000L & v) << 7 | (0x1FC0000000000L & v | 0x2000000000000L) << 6 | (0x3F800000000L & v | 0x40000000000L) << 5 | (0x7F0000000L & v | 0x800000000L) << 4 | (0xFE00000L & v | 0x10000000L) << 3 | (0x1FC000L & v | 0x200000L) << 2 | (0x3F80L & v | 0x4000L) << 1));
        }

        private void writeVarint64EightBytesWithSign(long v) {
        }

        private void writeVarint64FiveBytes(long v) {
        }

        private void writeVarint64FourBytes(long v) {
        }

        private void writeVarint64NineBytes(long v) {
            int v1 = this.pos;
            this.pos = v1 - 1;
            this.buffer.put(v1, ((byte)(((int)(v >>> 56)))));
            this.writeVarint64EightBytesWithSign(v & 0xFFFFFFFFFFFFFFL);
        }

        private void writeVarint64OneByte(long v) {
        }

        private void writeVarint64SevenBytes(long v) {
        }

        private void writeVarint64SixBytes(long v) {
        }

        private void writeVarint64TenBytes(long v) {
            int v1 = this.pos;
            this.pos = v1 - 1;
            this.buffer.put(v1, ((byte)(((int)(v >>> 0x3F)))));
            int v2 = this.pos;
            this.pos = v2 - 1;
            this.buffer.put(v2, ((byte)(((int)(v >>> 56 & 0x7FL | 0x80L)))));
            this.writeVarint64EightBytesWithSign(v & 0xFFFFFFFFFFFFFFL);
        }

        private void writeVarint64ThreeBytes(long v) {
        }

        private void writeVarint64TwoBytes(long v) {
        }
    }

    static final class SafeHeapWriter extends BinaryWriter {
        private AllocatedBuffer allocatedBuffer;
        private byte[] buffer;
        private int limit;
        private int limitMinusOne;
        private int offset;
        private int offsetMinusOne;
        private int pos;

        SafeHeapWriter(BufferAllocator bufferAllocator0, int v) {
        }

        int bytesWrittenToCurrentBuffer() {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void finishCurrentBuffer() {
            if(this.allocatedBuffer != null) {
                int v = this.bytesWrittenToCurrentBuffer();
                this.totalDoneBytes += v;
                this.allocatedBuffer.position(this.pos - this.allocatedBuffer.arrayOffset() + 1);
                this.allocatedBuffer = null;
                this.pos = 0;
                this.limitMinusOne = 0;
            }
        }

        @Override  // com.google.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
        }

        private void nextBuffer() {
        }

        private void nextBuffer(int v) {
        }

        private void nextBuffer(AllocatedBuffer allocatedBuffer0) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void requireSpace(int v) {
        }

        int spaceLeft() {
            return this.pos - this.offsetMinusOne;
        }

        @Override  // com.google.protobuf.ByteOutput
        public void write(byte b) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer0) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void write(byte[] arr_b, int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeBool(int v, boolean z) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeBool(boolean z) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeBytes(int v, ByteString byteString0) throws IOException {
        }

        @Override  // com.google.protobuf.Writer
        public void writeEndGroup(int v) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeFixed32(int v) {
            byte[] arr_b = this.buffer;
            int v1 = this.pos;
            this.pos = v1 - 1;
            arr_b[v1] = (byte)(v >> 24 & 0xFF);
            int v2 = this.pos;
            this.pos = v2 - 1;
            arr_b[v2] = (byte)(v >> 16 & 0xFF);
            int v3 = this.pos;
            this.pos = v3 - 1;
            arr_b[v3] = (byte)(v >> 8 & 0xFF);
            int v4 = this.pos;
            this.pos = v4 - 1;
            arr_b[v4] = (byte)(v & 0xFF);
        }

        @Override  // com.google.protobuf.Writer
        public void writeFixed32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.Writer
        public void writeFixed64(int v, long v1) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeFixed64(long v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeGroup(int v, Object object0) throws IOException {
        }

        @Override  // com.google.protobuf.Writer
        public void writeGroup(int v, Object object0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeInt32(int v) {
            if(v >= 0) {
                this.writeVarint32(v);
                return;
            }
            this.writeVarint64(((long)v));
        }

        @Override  // com.google.protobuf.Writer
        public void writeInt32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer0) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void writeLazy(byte[] arr_b, int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeMessage(int v, Object object0) throws IOException {
        }

        @Override  // com.google.protobuf.Writer
        public void writeMessage(int v, Object object0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeSInt32(int v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeSInt32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.Writer
        public void writeSInt64(int v, long v1) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeSInt64(long v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeStartGroup(int v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeString(int v, String s) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeString(String s) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeTag(int v, int v1) {
            this.writeVarint32(WireFormat.makeTag(v, v1));
        }

        @Override  // com.google.protobuf.Writer
        public void writeUInt32(int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.Writer
        public void writeUInt64(int v, long v1) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeVarint32(int v) {
            if((v & 0xFFFFFF80) == 0) {
                this.writeVarint32OneByte(v);
                return;
            }
            if((v & 0xFFFFC000) == 0) {
                this.writeVarint32TwoBytes(v);
                return;
            }
            if((0xFFE00000 & v) == 0) {
                this.writeVarint32ThreeBytes(v);
                return;
            }
            if((0xF0000000 & v) == 0) {
                this.writeVarint32FourBytes(v);
                return;
            }
            this.writeVarint32FiveBytes(v);
        }

        private void writeVarint32FiveBytes(int v) {
        }

        private void writeVarint32FourBytes(int v) {
        }

        private void writeVarint32OneByte(int v) {
        }

        private void writeVarint32ThreeBytes(int v) {
        }

        private void writeVarint32TwoBytes(int v) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeVarint64(long v) {
        }

        private void writeVarint64EightBytes(long v) {
        }

        private void writeVarint64FiveBytes(long v) {
        }

        private void writeVarint64FourBytes(long v) {
            byte[] arr_b = this.buffer;
            int v1 = this.pos;
            this.pos = v1 - 1;
            arr_b[v1] = (byte)(((int)(v >>> 21)));
            int v2 = this.pos;
            this.pos = v2 - 1;
            arr_b[v2] = (byte)(((int)(v >>> 14 & 0x7FL | 0x80L)));
            int v3 = this.pos;
            this.pos = v3 - 1;
            arr_b[v3] = (byte)(((int)(v >>> 7 & 0x7FL | 0x80L)));
            int v4 = this.pos;
            this.pos = v4 - 1;
            arr_b[v4] = (byte)(((int)(v & 0x7FL | 0x80L)));
        }

        private void writeVarint64NineBytes(long v) {
        }

        private void writeVarint64OneByte(long v) {
        }

        private void writeVarint64SevenBytes(long v) {
        }

        private void writeVarint64SixBytes(long v) {
            byte[] arr_b = this.buffer;
            int v1 = this.pos;
            this.pos = v1 - 1;
            arr_b[v1] = (byte)(((int)(v >>> 35)));
            int v2 = this.pos;
            this.pos = v2 - 1;
            arr_b[v2] = (byte)(((int)(v >>> 28 & 0x7FL | 0x80L)));
            int v3 = this.pos;
            this.pos = v3 - 1;
            arr_b[v3] = (byte)(((int)(v >>> 21 & 0x7FL | 0x80L)));
            int v4 = this.pos;
            this.pos = v4 - 1;
            arr_b[v4] = (byte)(((int)(v >>> 14 & 0x7FL | 0x80L)));
            int v5 = this.pos;
            this.pos = v5 - 1;
            arr_b[v5] = (byte)(((int)(v >>> 7 & 0x7FL | 0x80L)));
            int v6 = this.pos;
            this.pos = v6 - 1;
            arr_b[v6] = (byte)(((int)(v & 0x7FL | 0x80L)));
        }

        private void writeVarint64TenBytes(long v) {
        }

        private void writeVarint64ThreeBytes(long v) {
            byte[] arr_b = this.buffer;
            int v1 = this.pos;
            this.pos = v1 - 1;
            arr_b[v1] = (byte)(((int)v) >>> 14);
            int v2 = this.pos;
            this.pos = v2 - 1;
            arr_b[v2] = (byte)(((int)(v >>> 7 & 0x7FL | 0x80L)));
            int v3 = this.pos;
            this.pos = v3 - 1;
            arr_b[v3] = (byte)(((int)(v & 0x7FL | 0x80L)));
        }

        private void writeVarint64TwoBytes(long v) {
        }
    }

    static final class UnsafeDirectWriter extends BinaryWriter {
        private ByteBuffer buffer;
        private long bufferOffset;
        private long limitMinusOne;
        private long pos;

        UnsafeDirectWriter(BufferAllocator bufferAllocator0, int v) {
        }

        static boolean access$000() {
            return UnsafeDirectWriter.isSupported();
        }

        private int bufferPos() {
            return (int)(this.pos - this.bufferOffset);
        }

        private int bytesWrittenToCurrentBuffer() {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void finishCurrentBuffer() {
        }

        @Override  // com.google.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
        }

        private static boolean isSupported() {
        }

        private void nextBuffer() {
        }

        private void nextBuffer(int v) {
        }

        private void nextBuffer(AllocatedBuffer allocatedBuffer0) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void requireSpace(int v) {
        }

        private int spaceLeft() {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void write(byte b) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer0) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void write(byte[] arr_b, int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeBool(int v, boolean z) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeBool(boolean z) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeBytes(int v, ByteString byteString0) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeEndGroup(int v) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeFixed32(int v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeFixed32(int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeFixed64(int v, long v1) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeFixed64(long v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeGroup(int v, Object object0) throws IOException {
        }

        @Override  // com.google.protobuf.Writer
        public void writeGroup(int v, Object object0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeInt32(int v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeInt32(int v, int v1) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer0) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void writeLazy(byte[] arr_b, int v, int v1) {
            if(this.spaceLeft() < v1) {
                this.totalDoneBytes += v1;
                this.buffers.addFirst(AllocatedBuffer.wrap(arr_b, v, v1));
                this.nextBuffer();
                return;
            }
            this.pos -= (long)v1;
            int v2 = this.bufferPos() + 1;
            this.buffer.position(v2);
            this.buffer.put(arr_b, v, v1);
        }

        @Override  // com.google.protobuf.Writer
        public void writeMessage(int v, Object object0) throws IOException {
        }

        @Override  // com.google.protobuf.Writer
        public void writeMessage(int v, Object object0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeSInt32(int v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeSInt32(int v, int v1) {
            this.requireSpace(10);
            this.writeSInt32(v1);
            this.writeTag(v, 0);
        }

        @Override  // com.google.protobuf.Writer
        public void writeSInt64(int v, long v1) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeSInt64(long v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeStartGroup(int v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeString(int v, String s) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeString(String s) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeTag(int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeUInt32(int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeUInt64(int v, long v1) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeVarint32(int v) {
        }

        private void writeVarint32FiveBytes(int v) {
        }

        private void writeVarint32FourBytes(int v) {
            long v1 = this.pos;
            this.pos = v1 - 1L;
            UnsafeUtil.putByte(v1, ((byte)(v >>> 21)));
            long v2 = this.pos;
            this.pos = v2 - 1L;
            UnsafeUtil.putByte(v2, ((byte)(v >>> 14 & 0x7F | 0x80)));
            long v3 = this.pos;
            this.pos = v3 - 1L;
            UnsafeUtil.putByte(v3, ((byte)(v >>> 7 & 0x7F | 0x80)));
            long v4 = this.pos;
            this.pos = v4 - 1L;
            UnsafeUtil.putByte(v4, ((byte)(v & 0x7F | 0x80)));
        }

        private void writeVarint32OneByte(int v) {
        }

        private void writeVarint32ThreeBytes(int v) {
        }

        private void writeVarint32TwoBytes(int v) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeVarint64(long v) {
        }

        private void writeVarint64EightBytes(long v) {
        }

        private void writeVarint64FiveBytes(long v) {
            long v1 = this.pos;
            this.pos = v1 - 1L;
            UnsafeUtil.putByte(v1, ((byte)(((int)(v >>> 28)))));
            long v2 = this.pos;
            this.pos = v2 - 1L;
            UnsafeUtil.putByte(v2, ((byte)(((int)(v >>> 21 & 0x7FL | 0x80L)))));
            long v3 = this.pos;
            this.pos = v3 - 1L;
            UnsafeUtil.putByte(v3, ((byte)(((int)(v >>> 14 & 0x7FL | 0x80L)))));
            long v4 = this.pos;
            this.pos = v4 - 1L;
            UnsafeUtil.putByte(v4, ((byte)(((int)(v >>> 7 & 0x7FL | 0x80L)))));
            long v5 = this.pos;
            this.pos = v5 - 1L;
            UnsafeUtil.putByte(v5, ((byte)(((int)(v & 0x7FL | 0x80L)))));
        }

        private void writeVarint64FourBytes(long v) {
            long v1 = this.pos;
            this.pos = v1 - 1L;
            UnsafeUtil.putByte(v1, ((byte)(((int)(v >>> 21)))));
            long v2 = this.pos;
            this.pos = v2 - 1L;
            UnsafeUtil.putByte(v2, ((byte)(((int)(v >>> 14 & 0x7FL | 0x80L)))));
            long v3 = this.pos;
            this.pos = v3 - 1L;
            UnsafeUtil.putByte(v3, ((byte)(((int)(v >>> 7 & 0x7FL | 0x80L)))));
            long v4 = this.pos;
            this.pos = v4 - 1L;
            UnsafeUtil.putByte(v4, ((byte)(((int)(v & 0x7FL | 0x80L)))));
        }

        private void writeVarint64NineBytes(long v) {
            long v1 = this.pos;
            this.pos = v1 - 1L;
            UnsafeUtil.putByte(v1, ((byte)(((int)(v >>> 56)))));
            long v2 = this.pos;
            this.pos = v2 - 1L;
            UnsafeUtil.putByte(v2, ((byte)(((int)(v >>> 49 & 0x7FL | 0x80L)))));
            long v3 = this.pos;
            this.pos = v3 - 1L;
            UnsafeUtil.putByte(v3, ((byte)(((int)(v >>> 42 & 0x7FL | 0x80L)))));
            long v4 = this.pos;
            this.pos = v4 - 1L;
            UnsafeUtil.putByte(v4, ((byte)(((int)(v >>> 35 & 0x7FL | 0x80L)))));
            long v5 = this.pos;
            this.pos = v5 - 1L;
            UnsafeUtil.putByte(v5, ((byte)(((int)(v >>> 28 & 0x7FL | 0x80L)))));
            long v6 = this.pos;
            this.pos = v6 - 1L;
            UnsafeUtil.putByte(v6, ((byte)(((int)(v >>> 21 & 0x7FL | 0x80L)))));
            long v7 = this.pos;
            this.pos = v7 - 1L;
            UnsafeUtil.putByte(v7, ((byte)(((int)(v >>> 14 & 0x7FL | 0x80L)))));
            long v8 = this.pos;
            this.pos = v8 - 1L;
            UnsafeUtil.putByte(v8, ((byte)(((int)(v >>> 7 & 0x7FL | 0x80L)))));
            long v9 = this.pos;
            this.pos = v9 - 1L;
            UnsafeUtil.putByte(v9, ((byte)(((int)(v & 0x7FL | 0x80L)))));
        }

        private void writeVarint64OneByte(long v) {
        }

        private void writeVarint64SevenBytes(long v) {
            long v1 = this.pos;
            this.pos = v1 - 1L;
            UnsafeUtil.putByte(v1, ((byte)(((int)(v >>> 42)))));
            long v2 = this.pos;
            this.pos = v2 - 1L;
            UnsafeUtil.putByte(v2, ((byte)(((int)(v >>> 35 & 0x7FL | 0x80L)))));
            long v3 = this.pos;
            this.pos = v3 - 1L;
            UnsafeUtil.putByte(v3, ((byte)(((int)(v >>> 28 & 0x7FL | 0x80L)))));
            long v4 = this.pos;
            this.pos = v4 - 1L;
            UnsafeUtil.putByte(v4, ((byte)(((int)(v >>> 21 & 0x7FL | 0x80L)))));
            long v5 = this.pos;
            this.pos = v5 - 1L;
            UnsafeUtil.putByte(v5, ((byte)(((int)(v >>> 14 & 0x7FL | 0x80L)))));
            long v6 = this.pos;
            this.pos = v6 - 1L;
            UnsafeUtil.putByte(v6, ((byte)(((int)(v >>> 7 & 0x7FL | 0x80L)))));
            long v7 = this.pos;
            this.pos = v7 - 1L;
            UnsafeUtil.putByte(v7, ((byte)(((int)(v & 0x7FL | 0x80L)))));
        }

        private void writeVarint64SixBytes(long v) {
            long v1 = this.pos;
            this.pos = v1 - 1L;
            UnsafeUtil.putByte(v1, ((byte)(((int)(v >>> 35)))));
            long v2 = this.pos;
            this.pos = v2 - 1L;
            UnsafeUtil.putByte(v2, ((byte)(((int)(v >>> 28 & 0x7FL | 0x80L)))));
            long v3 = this.pos;
            this.pos = v3 - 1L;
            UnsafeUtil.putByte(v3, ((byte)(((int)(v >>> 21 & 0x7FL | 0x80L)))));
            long v4 = this.pos;
            this.pos = v4 - 1L;
            UnsafeUtil.putByte(v4, ((byte)(((int)(v >>> 14 & 0x7FL | 0x80L)))));
            long v5 = this.pos;
            this.pos = v5 - 1L;
            UnsafeUtil.putByte(v5, ((byte)(((int)(v >>> 7 & 0x7FL | 0x80L)))));
            long v6 = this.pos;
            this.pos = v6 - 1L;
            UnsafeUtil.putByte(v6, ((byte)(((int)(v & 0x7FL | 0x80L)))));
        }

        private void writeVarint64TenBytes(long v) {
            long v1 = this.pos;
            this.pos = v1 - 1L;
            UnsafeUtil.putByte(v1, ((byte)(((int)(v >>> 0x3F)))));
            long v2 = this.pos;
            this.pos = v2 - 1L;
            UnsafeUtil.putByte(v2, ((byte)(((int)(v >>> 56 & 0x7FL | 0x80L)))));
            long v3 = this.pos;
            this.pos = v3 - 1L;
            UnsafeUtil.putByte(v3, ((byte)(((int)(v >>> 49 & 0x7FL | 0x80L)))));
            long v4 = this.pos;
            this.pos = v4 - 1L;
            UnsafeUtil.putByte(v4, ((byte)(((int)(v >>> 42 & 0x7FL | 0x80L)))));
            long v5 = this.pos;
            this.pos = v5 - 1L;
            UnsafeUtil.putByte(v5, ((byte)(((int)(v >>> 35 & 0x7FL | 0x80L)))));
            long v6 = this.pos;
            this.pos = v6 - 1L;
            UnsafeUtil.putByte(v6, ((byte)(((int)(v >>> 28 & 0x7FL | 0x80L)))));
            long v7 = this.pos;
            this.pos = v7 - 1L;
            UnsafeUtil.putByte(v7, ((byte)(((int)(v >>> 21 & 0x7FL | 0x80L)))));
            long v8 = this.pos;
            this.pos = v8 - 1L;
            UnsafeUtil.putByte(v8, ((byte)(((int)(v >>> 14 & 0x7FL | 0x80L)))));
            long v9 = this.pos;
            this.pos = v9 - 1L;
            UnsafeUtil.putByte(v9, ((byte)(((int)(v >>> 7 & 0x7FL | 0x80L)))));
            long v10 = this.pos;
            this.pos = v10 - 1L;
            UnsafeUtil.putByte(v10, ((byte)(((int)(v & 0x7FL | 0x80L)))));
        }

        private void writeVarint64ThreeBytes(long v) {
        }

        private void writeVarint64TwoBytes(long v) {
            long v1 = this.pos;
            this.pos = v1 - 1L;
            UnsafeUtil.putByte(v1, ((byte)(((int)(v >>> 7)))));
            long v2 = this.pos;
            this.pos = v2 - 1L;
            UnsafeUtil.putByte(v2, ((byte)(((int)v) & 0x7F | 0x80)));
        }
    }

    static final class UnsafeHeapWriter extends BinaryWriter {
        private AllocatedBuffer allocatedBuffer;
        private byte[] buffer;
        private long limit;
        private long limitMinusOne;
        private long offset;
        private long offsetMinusOne;
        private long pos;

        UnsafeHeapWriter(BufferAllocator bufferAllocator0, int v) {
            super(bufferAllocator0, v, null);
            this.nextBuffer();
        }

        private int arrayPos() {
        }

        int bytesWrittenToCurrentBuffer() {
            return (int)(this.limitMinusOne - this.pos);
        }

        @Override  // com.google.protobuf.BinaryWriter
        void finishCurrentBuffer() {
            if(this.allocatedBuffer != null) {
                int v = this.bytesWrittenToCurrentBuffer();
                this.totalDoneBytes += v;
                this.allocatedBuffer.position(this.arrayPos() - this.allocatedBuffer.arrayOffset() + 1);
                this.allocatedBuffer = null;
                this.pos = 0L;
                this.limitMinusOne = 0L;
            }
        }

        @Override  // com.google.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
        }

        static boolean isSupported() {
        }

        private void nextBuffer() {
        }

        private void nextBuffer(int v) {
        }

        private void nextBuffer(AllocatedBuffer allocatedBuffer0) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void requireSpace(int v) {
        }

        int spaceLeft() {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void write(byte b) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer0) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void write(byte[] arr_b, int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeBool(int v, boolean z) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeBool(boolean z) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeBytes(int v, ByteString byteString0) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeEndGroup(int v) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeFixed32(int v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeFixed32(int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeFixed64(int v, long v1) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeFixed64(long v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeGroup(int v, Object object0) throws IOException {
        }

        @Override  // com.google.protobuf.Writer
        public void writeGroup(int v, Object object0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeInt32(int v) {
            if(v >= 0) {
                this.writeVarint32(v);
                return;
            }
            this.writeVarint64(((long)v));
        }

        @Override  // com.google.protobuf.Writer
        public void writeInt32(int v, int v1) {
        }

        @Override  // com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer0) {
            int v = byteBuffer0.remaining();
            if(this.spaceLeft() < v) {
                this.totalDoneBytes += v;
                this.buffers.addFirst(AllocatedBuffer.wrap(byteBuffer0));
                this.nextBuffer();
            }
            this.pos -= (long)v;
            byteBuffer0.get(this.buffer, this.arrayPos() + 1, v);
        }

        @Override  // com.google.protobuf.ByteOutput
        public void writeLazy(byte[] arr_b, int v, int v1) {
            if(v >= 0 && v + v1 <= arr_b.length) {
                if(this.spaceLeft() < v1) {
                    this.totalDoneBytes += v1;
                    this.buffers.addFirst(AllocatedBuffer.wrap(arr_b, v, v1));
                    this.nextBuffer();
                    return;
                }
                this.pos -= (long)v1;
                System.arraycopy(arr_b, v, this.buffer, this.arrayPos() + 1, v1);
                return;
            }
            throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", ((int)arr_b.length), v, v1));
        }

        @Override  // com.google.protobuf.Writer
        public void writeMessage(int v, Object object0) throws IOException {
        }

        @Override  // com.google.protobuf.Writer
        public void writeMessage(int v, Object object0, Schema schema0) throws IOException {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeSInt32(int v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeSInt32(int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeSInt64(int v, long v1) {
            this.requireSpace(15);
            this.writeSInt64(v1);
            this.writeTag(v, 0);
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeSInt64(long v) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeStartGroup(int v) {
            this.writeTag(v, 3);
        }

        @Override  // com.google.protobuf.Writer
        public void writeString(int v, String s) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeString(String s) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeTag(int v, int v1) {
            this.writeVarint32(WireFormat.makeTag(v, v1));
        }

        @Override  // com.google.protobuf.Writer
        public void writeUInt32(int v, int v1) {
        }

        @Override  // com.google.protobuf.Writer
        public void writeUInt64(int v, long v1) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeVarint32(int v) {
        }

        private void writeVarint32FiveBytes(int v) {
        }

        private void writeVarint32FourBytes(int v) {
        }

        private void writeVarint32OneByte(int v) {
        }

        private void writeVarint32ThreeBytes(int v) {
            long v1 = this.pos;
            this.pos = v1 - 1L;
            UnsafeUtil.putByte(this.buffer, v1, ((byte)(v >>> 14)));
            long v2 = this.pos;
            this.pos = v2 - 1L;
            UnsafeUtil.putByte(this.buffer, v2, ((byte)(v >>> 7 & 0x7F | 0x80)));
            long v3 = this.pos;
            this.pos = v3 - 1L;
            UnsafeUtil.putByte(this.buffer, v3, ((byte)(v & 0x7F | 0x80)));
        }

        private void writeVarint32TwoBytes(int v) {
        }

        @Override  // com.google.protobuf.BinaryWriter
        void writeVarint64(long v) {
        }

        private void writeVarint64EightBytes(long v) {
        }

        private void writeVarint64FiveBytes(long v) {
        }

        private void writeVarint64FourBytes(long v) {
        }

        private void writeVarint64NineBytes(long v) {
            long v1 = this.pos;
            this.pos = v1 - 1L;
            UnsafeUtil.putByte(this.buffer, v1, ((byte)(((int)(v >>> 56)))));
            long v2 = this.pos;
            this.pos = v2 - 1L;
            UnsafeUtil.putByte(this.buffer, v2, ((byte)(((int)(v >>> 49 & 0x7FL | 0x80L)))));
            long v3 = this.pos;
            this.pos = v3 - 1L;
            UnsafeUtil.putByte(this.buffer, v3, ((byte)(((int)(v >>> 42 & 0x7FL | 0x80L)))));
            long v4 = this.pos;
            this.pos = v4 - 1L;
            UnsafeUtil.putByte(this.buffer, v4, ((byte)(((int)(v >>> 35 & 0x7FL | 0x80L)))));
            long v5 = this.pos;
            this.pos = v5 - 1L;
            UnsafeUtil.putByte(this.buffer, v5, ((byte)(((int)(v >>> 28 & 0x7FL | 0x80L)))));
            long v6 = this.pos;
            this.pos = v6 - 1L;
            UnsafeUtil.putByte(this.buffer, v6, ((byte)(((int)(v >>> 21 & 0x7FL | 0x80L)))));
            long v7 = this.pos;
            this.pos = v7 - 1L;
            UnsafeUtil.putByte(this.buffer, v7, ((byte)(((int)(v >>> 14 & 0x7FL | 0x80L)))));
            long v8 = this.pos;
            this.pos = v8 - 1L;
            UnsafeUtil.putByte(this.buffer, v8, ((byte)(((int)(v >>> 7 & 0x7FL | 0x80L)))));
            long v9 = this.pos;
            this.pos = v9 - 1L;
            UnsafeUtil.putByte(this.buffer, v9, ((byte)(((int)(v & 0x7FL | 0x80L)))));
        }

        private void writeVarint64OneByte(long v) {
        }

        private void writeVarint64SevenBytes(long v) {
        }

        private void writeVarint64SixBytes(long v) {
        }

        private void writeVarint64TenBytes(long v) {
        }

        private void writeVarint64ThreeBytes(long v) {
        }

        private void writeVarint64TwoBytes(long v) {
        }
    }

    public static final int DEFAULT_CHUNK_SIZE;
    private static final int MAP_KEY_NUMBER;
    private static final int MAP_VALUE_NUMBER;
    private final BufferAllocator alloc;
    final ArrayDeque buffers;
    private final int chunkSize;
    int totalDoneBytes;

    private BinaryWriter(BufferAllocator bufferAllocator0, int v) {
        this.buffers = new ArrayDeque(4);
        if(v > 0) {
            this.alloc = (BufferAllocator)Internal.checkNotNull(bufferAllocator0, "alloc");
            this.chunkSize = v;
            return;
        }
        throw new IllegalArgumentException("chunkSize must be > 0");
    }

    BinaryWriter(BufferAllocator bufferAllocator0, int v, com.google.protobuf.BinaryWriter.1 binaryWriter$10) {
    }

    static byte access$200(long v) {
    }

    public final Queue complete() {
    }

    private static byte computeUInt64SizeNoTag(long v) {
    }

    @Override  // com.google.protobuf.Writer
    public final FieldOrder fieldOrder() {
    }

    abstract void finishCurrentBuffer();

    public abstract int getTotalBytesWritten();

    static boolean isUnsafeDirectSupported() {
    }

    static boolean isUnsafeHeapSupported() {
        return UnsafeHeapWriter.isSupported();
    }

    final AllocatedBuffer newDirectBuffer() {
    }

    final AllocatedBuffer newDirectBuffer(int v) {
        return this.alloc.allocateDirectBuffer(Math.max(v, this.chunkSize));
    }

    public static BinaryWriter newDirectInstance(BufferAllocator bufferAllocator0) {
    }

    public static BinaryWriter newDirectInstance(BufferAllocator bufferAllocator0, int v) {
        return BinaryWriter.isUnsafeDirectSupported() ? BinaryWriter.newUnsafeDirectInstance(bufferAllocator0, v) : BinaryWriter.newSafeDirectInstance(bufferAllocator0, v);
    }

    final AllocatedBuffer newHeapBuffer() {
        return this.alloc.allocateHeapBuffer(this.chunkSize);
    }

    final AllocatedBuffer newHeapBuffer(int v) {
    }

    public static BinaryWriter newHeapInstance(BufferAllocator bufferAllocator0) {
    }

    public static BinaryWriter newHeapInstance(BufferAllocator bufferAllocator0, int v) {
    }

    static BinaryWriter newSafeDirectInstance(BufferAllocator bufferAllocator0, int v) {
        return new SafeDirectWriter(bufferAllocator0, v);
    }

    static BinaryWriter newSafeHeapInstance(BufferAllocator bufferAllocator0, int v) {
    }

    static BinaryWriter newUnsafeDirectInstance(BufferAllocator bufferAllocator0, int v) {
        if(BinaryWriter.isUnsafeDirectSupported()) {
            return new UnsafeDirectWriter(bufferAllocator0, v);
        }
        throw new UnsupportedOperationException("Unsafe operations not supported");
    }

    static BinaryWriter newUnsafeHeapInstance(BufferAllocator bufferAllocator0, int v) {
    }

    abstract void requireSpace(int arg1);

    abstract void writeBool(boolean arg1);

    @Override  // com.google.protobuf.Writer
    public final void writeBoolList(int v, List list0, boolean z) throws IOException {
    }

    private final void writeBoolList_Internal(int v, BooleanArrayList booleanArrayList0, boolean z) throws IOException {
    }

    private final void writeBoolList_Internal(int v, List list0, boolean z) throws IOException {
        if(z) {
            this.requireSpace(list0.size() + 10);
            int v1 = this.getTotalBytesWritten();
            for(int v2 = list0.size() - 1; v2 >= 0; --v2) {
                this.writeBool(((Boolean)list0.get(v2)).booleanValue());
            }
            this.writeVarint32(this.getTotalBytesWritten() - v1);
            this.writeTag(v, 2);
            return;
        }
        for(int v3 = list0.size() - 1; v3 >= 0; --v3) {
            this.writeBool(v, ((Boolean)list0.get(v3)).booleanValue());
        }
    }

    @Override  // com.google.protobuf.Writer
    public final void writeBytesList(int v, List list0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeDouble(int v, double f) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeDoubleList(int v, List list0, boolean z) throws IOException {
    }

    private final void writeDoubleList_Internal(int v, DoubleArrayList doubleArrayList0, boolean z) throws IOException {
        if(z) {
            this.requireSpace(doubleArrayList0.size() * 8 + 10);
            int v1 = this.getTotalBytesWritten();
            for(int v2 = doubleArrayList0.size() - 1; v2 >= 0; --v2) {
                this.writeFixed64(Double.doubleToRawLongBits(doubleArrayList0.getDouble(v2)));
            }
            this.writeVarint32(this.getTotalBytesWritten() - v1);
            this.writeTag(v, 2);
            return;
        }
        for(int v3 = doubleArrayList0.size() - 1; v3 >= 0; --v3) {
            this.writeDouble(v, doubleArrayList0.getDouble(v3));
        }
    }

    private final void writeDoubleList_Internal(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeEnum(int v, int v1) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeEnumList(int v, List list0, boolean z) throws IOException {
    }

    abstract void writeFixed32(int arg1);

    @Override  // com.google.protobuf.Writer
    public final void writeFixed32List(int v, List list0, boolean z) throws IOException {
    }

    private final void writeFixed32List_Internal(int v, IntArrayList intArrayList0, boolean z) throws IOException {
    }

    private final void writeFixed32List_Internal(int v, List list0, boolean z) throws IOException {
    }

    abstract void writeFixed64(long arg1);

    @Override  // com.google.protobuf.Writer
    public final void writeFixed64List(int v, List list0, boolean z) throws IOException {
    }

    private final void writeFixed64List_Internal(int v, LongArrayList longArrayList0, boolean z) throws IOException {
    }

    private final void writeFixed64List_Internal(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeFloat(int v, float f) throws IOException {
        this.writeFixed32(v, Float.floatToRawIntBits(f));
    }

    @Override  // com.google.protobuf.Writer
    public final void writeFloatList(int v, List list0, boolean z) throws IOException {
    }

    private final void writeFloatList_Internal(int v, FloatArrayList floatArrayList0, boolean z) throws IOException {
    }

    private final void writeFloatList_Internal(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeGroupList(int v, List list0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeGroupList(int v, List list0, Schema schema0) throws IOException {
    }

    abstract void writeInt32(int arg1);

    @Override  // com.google.protobuf.Writer
    public final void writeInt32List(int v, List list0, boolean z) throws IOException {
    }

    private final void writeInt32List_Internal(int v, IntArrayList intArrayList0, boolean z) throws IOException {
    }

    private final void writeInt32List_Internal(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeInt64(int v, long v1) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeInt64List(int v, List list0, boolean z) throws IOException {
    }

    private void writeLazyString(int v, Object object0) throws IOException {
        if((object0 instanceof String)) {
            this.writeString(v, ((String)object0));
            return;
        }
        this.writeBytes(v, ((ByteString)object0));
    }

    @Override  // com.google.protobuf.Writer
    public void writeMap(int v, Metadata mapEntryLite$Metadata0, Map map0) throws IOException {
    }

    static final void writeMapEntryField(Writer writer0, int v, FieldType wireFormat$FieldType0, Object object0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeMessageList(int v, List list0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeMessageList(int v, List list0, Schema schema0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeMessageSetItem(int v, Object object0) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeSFixed32(int v, int v1) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeSFixed32List(int v, List list0, boolean z) throws IOException {
        this.writeFixed32List(v, list0, z);
    }

    @Override  // com.google.protobuf.Writer
    public final void writeSFixed64(int v, long v1) throws IOException {
        this.writeFixed64(v, v1);
    }

    @Override  // com.google.protobuf.Writer
    public final void writeSFixed64List(int v, List list0, boolean z) throws IOException {
    }

    abstract void writeSInt32(int arg1);

    @Override  // com.google.protobuf.Writer
    public final void writeSInt32List(int v, List list0, boolean z) throws IOException {
        if((list0 instanceof IntArrayList)) {
            this.writeSInt32List_Internal(v, ((IntArrayList)list0), z);
            return;
        }
        this.writeSInt32List_Internal(v, list0, z);
    }

    private final void writeSInt32List_Internal(int v, IntArrayList intArrayList0, boolean z) throws IOException {
    }

    private final void writeSInt32List_Internal(int v, List list0, boolean z) throws IOException {
    }

    abstract void writeSInt64(long arg1);

    @Override  // com.google.protobuf.Writer
    public final void writeSInt64List(int v, List list0, boolean z) throws IOException {
    }

    private final void writeSInt64List_Internal(int v, LongArrayList longArrayList0, boolean z) throws IOException {
    }

    private final void writeSInt64List_Internal(int v, List list0, boolean z) throws IOException {
    }

    abstract void writeString(String arg1);

    @Override  // com.google.protobuf.Writer
    public final void writeStringList(int v, List list0) throws IOException {
    }

    abstract void writeTag(int arg1, int arg2);

    @Override  // com.google.protobuf.Writer
    public final void writeUInt32List(int v, List list0, boolean z) throws IOException {
        if((list0 instanceof IntArrayList)) {
            this.writeUInt32List_Internal(v, ((IntArrayList)list0), z);
            return;
        }
        this.writeUInt32List_Internal(v, list0, z);
    }

    private final void writeUInt32List_Internal(int v, IntArrayList intArrayList0, boolean z) throws IOException {
    }

    private final void writeUInt32List_Internal(int v, List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Writer
    public final void writeUInt64List(int v, List list0, boolean z) throws IOException {
    }

    private final void writeUInt64List_Internal(int v, LongArrayList longArrayList0, boolean z) throws IOException {
    }

    private final void writeUInt64List_Internal(int v, List list0, boolean z) throws IOException {
    }

    abstract void writeVarint32(int arg1);

    abstract void writeVarint64(long arg1);

    class com.google.protobuf.BinaryWriter.1 {
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
        }
    }

}

