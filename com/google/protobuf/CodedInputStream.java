package com.google.protobuf;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public abstract class CodedInputStream {
    static final class ArrayDecoder extends CodedInputStream {
        private final byte[] buffer;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private int lastTag;
        private int limit;
        private int pos;
        private int startPos;

        private ArrayDecoder(byte[] arr_b, int v, int v1, boolean z) {
        }

        ArrayDecoder(byte[] arr_b, int v, int v1, boolean z, com.google.protobuf.CodedInputStream.1 codedInputStream$10) {
            this(arr_b, v, v1, z);
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int v) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean z) {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            return this.currentLimit == 0x7FFFFFFF ? -1 : this.currentLimit - this.getTotalBytesRead();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int getLastTag() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() throws IOException {
            return this.pos == this.limit;
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void popLimit(int v) {
            this.currentLimit = v;
            this.recomputeBufferSizeAfterLimit();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int pushLimit(int v) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean readBool() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() throws IOException {
            return this.readRawBytes(this.readRawVarint32());
        }

        @Override  // com.google.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public ByteString readBytes() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(this.readRawLittleEndian64());
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readEnum() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readFixed32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readFixed64() throws IOException {
            return this.readRawLittleEndian64();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public float readFloat() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public MessageLite readGroup(int v, Parser parser0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void readGroup(int v, Builder messageLite$Builder0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            if(this.recursionDepth < this.recursionLimit) {
                ++this.recursionDepth;
                messageLite$Builder0.mergeFrom(this, extensionRegistryLite0);
                this.checkLastTagWas(WireFormat.makeTag(v, 4));
                --this.recursionDepth;
                return;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readInt32() throws IOException {
            return this.readRawVarint32();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readInt64() throws IOException {
            return this.readRawVarint64();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public MessageLite readMessage(Parser parser0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            int v = this.readRawVarint32();
            if(this.recursionDepth < this.recursionLimit) {
                int v1 = this.pushLimit(v);
                ++this.recursionDepth;
                MessageLite messageLite0 = (MessageLite)parser0.parsePartialFrom(this, extensionRegistryLite0);
                this.checkLastTagWas(0);
                --this.recursionDepth;
                this.popLimit(v1);
                return messageLite0;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void readMessage(Builder messageLite$Builder0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public byte readRawByte() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readRawVarint32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readRawVarint64() throws IOException {
            long v14;
            long v12;
            long v8;
            int v5;
            int v = this.pos;
            int v1 = this.limit;
            if(v1 != v) {
                byte[] arr_b = this.buffer;
                int v2 = arr_b[v];
                if(v2 >= 0) {
                    this.pos = v + 1;
                    return (long)v2;
                }
                if(v1 - (v + 1) >= 9) {
                    int v3 = v + 2;
                    int v4 = v2 ^ arr_b[v + 1] << 7;
                    if(v4 < 0) {
                        v5 = v4 ^ 0xFFFFFF80;
                        this.pos = v3;
                        return (long)v5;
                    }
                    int v6 = v3 + 1;
                    int v7 = v4 ^ arr_b[v3] << 14;
                    if(v7 >= 0) {
                        v3 = v6;
                        v8 = (long)(v7 ^ 0x3F80);
                    }
                    else {
                        v3 = v6 + 1;
                        int v9 = v7 ^ arr_b[v6] << 21;
                        if(v9 < 0) {
                            v5 = v9 ^ 0xFFE03F80;
                            this.pos = v3;
                            return (long)v5;
                        }
                        int v10 = v3 + 1;
                        long v11 = ((long)v9) ^ ((long)arr_b[v3]) << 28;
                        if(v11 >= 0L) {
                            v12 = 0xFE03F80L;
                            v8 = v11 ^ v12;
                            v3 = v10;
                            this.pos = v3;
                            return v8;
                        }
                        v3 = v10 + 1;
                        long v13 = v11 ^ ((long)arr_b[v10]) << 35;
                        if(v13 < 0L) {
                            v14 = 0xFFFFFFF80FE03F80L;
                            v8 = v13 ^ v14;
                            this.pos = v3;
                            return v8;
                        }
                        v10 = v3 + 1;
                        v11 = v13 ^ ((long)arr_b[v3]) << 42;
                        if(v11 >= 0L) {
                            v12 = 0x3F80FE03F80L;
                            v8 = v11 ^ v12;
                            v3 = v10;
                            this.pos = v3;
                            return v8;
                        }
                        v3 = v10 + 1;
                        v13 = v11 ^ ((long)arr_b[v10]) << 49;
                        if(v13 < 0L) {
                            v14 = 0xFFFE03F80FE03F80L;
                            v8 = v13 ^ v14;
                            this.pos = v3;
                            return v8;
                        }
                        int v15 = v3 + 1;
                        long v16 = v13 ^ ((long)arr_b[v3]) << 56 ^ 0xFE03F80FE03F80L;
                        if(v16 < 0L) {
                            v3 = v15 + 1;
                            if(((long)arr_b[v15]) >= 0L) {
                                this.pos = v3;
                                return v16;
                            }
                            return this.readRawVarint64SlowPath();
                        }
                        v3 = v15;
                        v8 = v16;
                    }
                    this.pos = v3;
                    return v8;
                }
            }
            return this.readRawVarint64SlowPath();
        }

        @Override  // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readSFixed32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readSFixed64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readSInt32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readSInt64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public String readString() throws IOException {
            int v = this.readRawVarint32();
            if(v > 0) {
                int v1 = this.pos;
                if(v <= this.limit - v1) {
                    String s = new String(this.buffer, v1, v, Internal.UTF_8);
                    this.pos += v;
                    return s;
                }
            }
            if(v == 0) {
                return "";
            }
            throw v >= 0 ? InvalidProtocolBufferException.truncatedMessage() : InvalidProtocolBufferException.negativeSize();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readTag() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readUInt32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readUInt64() throws IOException {
            return this.readRawVarint64();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void readUnknownGroup(int v, Builder messageLite$Builder0) throws IOException {
        }

        private void recomputeBufferSizeAfterLimit() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.startPos = this.pos;
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean skipField(int v) throws IOException {
            switch(v & 7) {
                case 0: {
                    this.skipRawVarint();
                    return true;
                }
                case 1: {
                    this.skipRawBytes(8);
                    return true;
                }
                default: {
                    if((v & 7) != 2) {
                        switch(v & 7) {
                            case 3: {
                                this.skipMessage();
                                this.checkLastTagWas(WireFormat.makeTag(v >>> 3, 4));
                                return true;
                            }
                            case 4: {
                                return false;
                            }
                            default: {
                                if((v & 7) == 5) {
                                    this.skipRawBytes(4);
                                    return true;
                                }
                                throw InvalidProtocolBufferException.invalidWireType();
                            }
                        }
                        return false;
                    }
                    this.skipRawBytes(this.readRawVarint32());
                    return true;
                }
            }
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean skipField(int v, CodedOutputStream codedOutputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void skipMessage() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void skipMessage(CodedOutputStream codedOutputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int v) throws IOException {
            if(v >= 0) {
                int v1 = this.pos;
                if(v <= this.limit - v1) {
                    this.pos = v1 + v;
                    return;
                }
            }
            throw v >= 0 ? InvalidProtocolBufferException.truncatedMessage() : InvalidProtocolBufferException.negativeSize();
        }

        private void skipRawVarint() throws IOException {
        }

        private void skipRawVarintFastPath() throws IOException {
            for(int v = 0; v < 10; ++v) {
                int v1 = this.pos;
                this.pos = v1 + 1;
                if(this.buffer[v1] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws IOException {
            for(int v = 0; v < 10; ++v) {
                if(this.readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }
    }

    static final class IterableDirectByteBufferDecoder extends CodedInputStream {
        private int bufferSizeAfterCurrentLimit;
        private long currentAddress;
        private ByteBuffer currentByteBuffer;
        private long currentByteBufferLimit;
        private long currentByteBufferPos;
        private long currentByteBufferStartPos;
        private int currentLimit;
        private boolean enableAliasing;
        private boolean immutable;
        private Iterable input;
        private Iterator iterator;
        private int lastTag;
        private int startOffset;
        private int totalBufferSize;
        private int totalBytesRead;

        private IterableDirectByteBufferDecoder(Iterable iterable0, int v, boolean z) {
            super(null);
            this.currentLimit = 0x7FFFFFFF;
            this.totalBufferSize = v;
            this.input = iterable0;
            this.iterator = this.input.iterator();
            this.immutable = z;
            this.totalBytesRead = 0;
            this.startOffset = 0;
            if(v == 0) {
                this.currentByteBuffer = Internal.EMPTY_BYTE_BUFFER;
                this.currentByteBufferPos = 0L;
                this.currentByteBufferStartPos = 0L;
                this.currentByteBufferLimit = 0L;
                this.currentAddress = 0L;
                return;
            }
            this.tryGetNextByteBuffer();
        }

        IterableDirectByteBufferDecoder(Iterable iterable0, int v, boolean z, com.google.protobuf.CodedInputStream.1 codedInputStream$10) {
            this(iterable0, v, z);
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int v) throws InvalidProtocolBufferException {
        }

        private long currentRemaining() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean z) {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int getLastTag() {
        }

        private void getNextByteBuffer() throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int)(((long)(this.totalBytesRead - this.startOffset)) + this.currentByteBufferPos - this.currentByteBufferStartPos);
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void popLimit(int v) {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int pushLimit(int v) throws InvalidProtocolBufferException {
            if(v >= 0) {
                int v1 = v + this.getTotalBytesRead();
                int v2 = this.currentLimit;
                if(v1 <= v2) {
                    this.currentLimit = v1;
                    this.recomputeBufferSizeAfterLimit();
                    return v2;
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean readBool() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public ByteString readBytes() throws IOException {
            int v = this.readRawVarint32();
            if(v > 0) {
                long v1 = this.currentByteBufferPos;
                if(((long)v) <= this.currentByteBufferLimit - v1) {
                    if((this.immutable) && (this.enableAliasing)) {
                        int v2 = (int)(v1 - this.currentAddress);
                        ByteString byteString0 = ByteString.wrap(this.slice(v2, v + v2));
                        this.currentByteBufferPos += (long)v;
                        return byteString0;
                    }
                    byte[] arr_b = new byte[v];
                    UnsafeUtil.copyMemory(this.currentByteBufferPos, arr_b, 0L, v);
                    this.currentByteBufferPos += (long)v;
                    return ByteString.wrap(arr_b);
                }
            }
            if(v > 0 && v <= this.remaining()) {
                byte[] arr_b1 = new byte[v];
                this.readRawBytesTo(arr_b1, 0, v);
                return ByteString.wrap(arr_b1);
            }
            if(v == 0) {
                return ByteString.EMPTY;
            }
            throw v >= 0 ? InvalidProtocolBufferException.truncatedMessage() : InvalidProtocolBufferException.negativeSize();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(this.readRawLittleEndian64());
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readEnum() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readFixed32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readFixed64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public float readFloat() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public MessageLite readGroup(int v, Parser parser0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void readGroup(int v, Builder messageLite$Builder0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readInt32() throws IOException {
            return this.readRawVarint32();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readInt64() throws IOException {
            return this.readRawVarint64();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public MessageLite readMessage(Parser parser0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void readMessage(Builder messageLite$Builder0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public byte readRawByte() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int v) throws IOException {
            if(v >= 0 && ((long)v) <= this.currentRemaining()) {
                byte[] arr_b = new byte[v];
                UnsafeUtil.copyMemory(this.currentByteBufferPos, arr_b, 0L, v);
                this.currentByteBufferPos += (long)v;
                return arr_b;
            }
            if(v >= 0 && v <= this.remaining()) {
                byte[] arr_b1 = new byte[v];
                this.readRawBytesTo(arr_b1, 0, v);
                return arr_b1;
            }
            if(v <= 0) {
                if(v == 0) {
                    return Internal.EMPTY_BYTE_ARRAY;
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        private void readRawBytesTo(byte[] arr_b, int v, int v1) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws IOException {
            if(this.currentRemaining() >= 4L) {
                long v = this.currentByteBufferPos;
                this.currentByteBufferPos = 4L + v;
                int v1 = UnsafeUtil.getByte(v) & 0xFF | (UnsafeUtil.getByte(1L + v) & 0xFF) << 8 | (UnsafeUtil.getByte(2L + v) & 0xFF) << 16;
                return (UnsafeUtil.getByte(v + 3L) & 0xFF) << 24 | v1;
            }
            return this.readRawByte() & 0xFF | (this.readRawByte() & 0xFF) << 8 | (this.readRawByte() & 0xFF) << 16 | (this.readRawByte() & 0xFF) << 24;
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readRawVarint32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readRawVarint64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws IOException {
            long v = 0L;
            for(int v1 = 0; v1 < 0x40; v1 += 7) {
                int v2 = this.readRawByte();
                v |= ((long)(v2 & 0x7F)) << v1;
                if((v2 & 0x80) == 0) {
                    return v;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readSFixed32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readSFixed64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readSInt32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readSInt64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public String readString() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
            int v = this.readRawVarint32();
            if(v > 0) {
                long v1 = this.currentByteBufferPos;
                if(((long)v) <= this.currentByteBufferLimit - v1) {
                    String s = Utf8.decodeUtf8(this.currentByteBuffer, ((int)(v1 - this.currentByteBufferStartPos)), v);
                    this.currentByteBufferPos += (long)v;
                    return s;
                }
            }
            if(v >= 0 && v <= this.remaining()) {
                byte[] arr_b = new byte[v];
                this.readRawBytesTo(arr_b, 0, v);
                return Utf8.decodeUtf8(arr_b, 0, v);
            }
            if(v == 0) {
                return "";
            }
            throw v > 0 ? InvalidProtocolBufferException.truncatedMessage() : InvalidProtocolBufferException.negativeSize();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readTag() throws IOException {
            if(this.isAtEnd()) {
                this.lastTag = 0;
                return 0;
            }
            this.lastTag = this.readRawVarint32();
            if(this.lastTag >>> 3 != 0) {
                return this.lastTag;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readUInt32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readUInt64() throws IOException {
            return this.readRawVarint64();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void readUnknownGroup(int v, Builder messageLite$Builder0) throws IOException {
        }

        private void recomputeBufferSizeAfterLimit() {
        }

        private int remaining() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.startOffset = (int)(((long)this.totalBytesRead) + this.currentByteBufferPos - this.currentByteBufferStartPos);
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean skipField(int v) throws IOException {
            switch(v & 7) {
                case 0: {
                    this.skipRawVarint();
                    return true;
                }
                case 1: {
                    this.skipRawBytes(8);
                    return true;
                }
                default: {
                    if((v & 7) != 2) {
                        switch(v & 7) {
                            case 3: {
                                this.skipMessage();
                                this.checkLastTagWas(WireFormat.makeTag(v >>> 3, 4));
                                return true;
                            }
                            case 4: {
                                return false;
                            }
                            default: {
                                if((v & 7) == 5) {
                                    this.skipRawBytes(4);
                                    return true;
                                }
                                throw InvalidProtocolBufferException.invalidWireType();
                            }
                        }
                        return false;
                    }
                    this.skipRawBytes(this.readRawVarint32());
                    return true;
                }
            }
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean skipField(int v, CodedOutputStream codedOutputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void skipMessage() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void skipMessage(CodedOutputStream codedOutputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int v) throws IOException {
        }

        private void skipRawVarint() throws IOException {
            for(int v = 0; v < 10; ++v) {
                if(this.readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private ByteBuffer slice(int v, int v1) throws IOException {
        }

        private void tryGetNextByteBuffer() {
        }
    }

    static final class StreamDecoder extends CodedInputStream {
        interface RefillCallback {
            void onRefill();
        }

        class SkippedDataSink implements RefillCallback {
            private ByteArrayOutputStream byteArrayStream;
            private int lastPos;

            private SkippedDataSink(StreamDecoder codedInputStream$StreamDecoder0) {
            }

            ByteBuffer getSkippedData() {
                ByteArrayOutputStream byteArrayOutputStream0 = this.byteArrayStream;
                if(byteArrayOutputStream0 == null) {
                    int v = StreamDecoder.access$500(StreamDecoder.this) - this.lastPos;
                    return ByteBuffer.wrap(StreamDecoder.access$600(StreamDecoder.this), this.lastPos, v);
                }
                int v1 = StreamDecoder.access$500(StreamDecoder.this);
                byteArrayOutputStream0.write(StreamDecoder.access$600(StreamDecoder.this), this.lastPos, v1);
                return ByteBuffer.wrap(this.byteArrayStream.toByteArray());
            }

            @Override  // com.google.protobuf.CodedInputStream$StreamDecoder$RefillCallback
            public void onRefill() {
            }
        }

        private final byte[] buffer;
        private int bufferSize;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private final InputStream input;
        private int lastTag;
        private int pos;
        private RefillCallback refillCallback;
        private int totalBytesRetired;

        private StreamDecoder(InputStream inputStream0, int v) {
        }

        StreamDecoder(InputStream inputStream0, int v, com.google.protobuf.CodedInputStream.1 codedInputStream$10) {
            this(inputStream0, v);
        }

        static int access$500(StreamDecoder codedInputStream$StreamDecoder0) {
        }

        static byte[] access$600(StreamDecoder codedInputStream$StreamDecoder0) {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int v) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean z) {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int getLastTag() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void popLimit(int v) {
            this.currentLimit = v;
            this.recomputeBufferSizeAfterLimit();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int pushLimit(int v) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean readBool() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public ByteString readBytes() throws IOException {
        }

        private ByteString readBytesSlowPath(int v) throws IOException {
            byte[] arr_b = this.readRawBytesSlowPathOneChunk(v);
            if(arr_b != null) {
                return ByteString.copyFrom(arr_b);
            }
            int v1 = this.pos;
            int v2 = this.bufferSize - v1;
            this.totalBytesRetired += this.bufferSize;
            this.pos = 0;
            this.bufferSize = 0;
            List list0 = this.readRawBytesSlowPathRemainingChunks(v - v2);
            byte[] arr_b1 = new byte[v];
            System.arraycopy(this.buffer, v1, arr_b1, 0, v2);
            for(Object object0: list0) {
                System.arraycopy(((byte[])object0), 0, arr_b1, v2, ((byte[])object0).length);
                v2 += ((byte[])object0).length;
            }
            return ByteString.wrap(arr_b1);
        }

        @Override  // com.google.protobuf.CodedInputStream
        public double readDouble() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readEnum() throws IOException {
            return this.readRawVarint32();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readFixed32() throws IOException {
            return this.readRawLittleEndian32();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readFixed64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public float readFloat() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public MessageLite readGroup(int v, Parser parser0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void readGroup(int v, Builder messageLite$Builder0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readInt32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readInt64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public MessageLite readMessage(Parser parser0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void readMessage(Builder messageLite$Builder0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            int v = this.readRawVarint32();
            if(this.recursionDepth < this.recursionLimit) {
                int v1 = this.pushLimit(v);
                ++this.recursionDepth;
                messageLite$Builder0.mergeFrom(this, extensionRegistryLite0);
                this.checkLastTagWas(0);
                --this.recursionDepth;
                this.popLimit(v1);
                return;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public byte readRawByte() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int v) throws IOException {
            int v1 = this.pos;
            if(v <= this.bufferSize - v1 && v > 0) {
                int v2 = v + v1;
                this.pos = v2;
                return Arrays.copyOfRange(this.buffer, v1, v2);
            }
            return this.readRawBytesSlowPath(v, false);
        }

        private byte[] readRawBytesSlowPath(int v, boolean z) throws IOException {
        }

        private byte[] readRawBytesSlowPathOneChunk(int v) throws IOException {
        }

        private List readRawBytesSlowPathRemainingChunks(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws IOException {
            int v = this.pos;
            if(this.bufferSize - v < 8) {
                this.refillBuffer(8);
                v = this.pos;
            }
            this.pos = v + 8;
            return (((long)this.buffer[v + 7]) & 0xFFL) << 56 | (((long)this.buffer[v]) & 0xFFL | (((long)this.buffer[v + 1]) & 0xFFL) << 8 | (((long)this.buffer[v + 2]) & 0xFFL) << 16 | (((long)this.buffer[v + 3]) & 0xFFL) << 24 | (((long)this.buffer[v + 4]) & 0xFFL) << 0x20 | (((long)this.buffer[v + 5]) & 0xFFL) << 40 | (((long)this.buffer[v + 6]) & 0xFFL) << 0x30);
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readRawVarint32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readRawVarint64() throws IOException {
            long v14;
            long v12;
            long v8;
            int v5;
            int v = this.pos;
            int v1 = this.bufferSize;
            if(v1 != v) {
                byte[] arr_b = this.buffer;
                int v2 = arr_b[v];
                if(v2 >= 0) {
                    this.pos = v + 1;
                    return (long)v2;
                }
                if(v1 - (v + 1) >= 9) {
                    int v3 = v + 2;
                    int v4 = v2 ^ arr_b[v + 1] << 7;
                    if(v4 < 0) {
                        v5 = v4 ^ 0xFFFFFF80;
                        this.pos = v3;
                        return (long)v5;
                    }
                    int v6 = v3 + 1;
                    int v7 = v4 ^ arr_b[v3] << 14;
                    if(v7 >= 0) {
                        v3 = v6;
                        v8 = (long)(v7 ^ 0x3F80);
                    }
                    else {
                        v3 = v6 + 1;
                        int v9 = v7 ^ arr_b[v6] << 21;
                        if(v9 < 0) {
                            v5 = v9 ^ 0xFFE03F80;
                            this.pos = v3;
                            return (long)v5;
                        }
                        int v10 = v3 + 1;
                        long v11 = ((long)v9) ^ ((long)arr_b[v3]) << 28;
                        if(v11 >= 0L) {
                            v12 = 0xFE03F80L;
                            v8 = v11 ^ v12;
                            v3 = v10;
                            this.pos = v3;
                            return v8;
                        }
                        v3 = v10 + 1;
                        long v13 = v11 ^ ((long)arr_b[v10]) << 35;
                        if(v13 < 0L) {
                            v14 = 0xFFFFFFF80FE03F80L;
                            v8 = v13 ^ v14;
                            this.pos = v3;
                            return v8;
                        }
                        v10 = v3 + 1;
                        v11 = v13 ^ ((long)arr_b[v3]) << 42;
                        if(v11 >= 0L) {
                            v12 = 0x3F80FE03F80L;
                            v8 = v11 ^ v12;
                            v3 = v10;
                            this.pos = v3;
                            return v8;
                        }
                        v3 = v10 + 1;
                        v13 = v11 ^ ((long)arr_b[v10]) << 49;
                        if(v13 < 0L) {
                            v14 = 0xFFFE03F80FE03F80L;
                            v8 = v13 ^ v14;
                            this.pos = v3;
                            return v8;
                        }
                        int v15 = v3 + 1;
                        long v16 = v13 ^ ((long)arr_b[v3]) << 56 ^ 0xFE03F80FE03F80L;
                        if(v16 < 0L) {
                            v3 = v15 + 1;
                            if(((long)arr_b[v15]) >= 0L) {
                                this.pos = v3;
                                return v16;
                            }
                            return this.readRawVarint64SlowPath();
                        }
                        v3 = v15;
                        v8 = v16;
                    }
                    this.pos = v3;
                    return v8;
                }
            }
            return this.readRawVarint64SlowPath();
        }

        @Override  // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readSFixed32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readSFixed64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readSInt32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readSInt64() throws IOException {
            return StreamDecoder.decodeZigZag64(this.readRawVarint64());
        }

        @Override  // com.google.protobuf.CodedInputStream
        public String readString() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readTag() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readUInt32() throws IOException {
            return this.readRawVarint32();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readUInt64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void readUnknownGroup(int v, Builder messageLite$Builder0) throws IOException {
        }

        private void recomputeBufferSizeAfterLimit() {
        }

        private void refillBuffer(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean skipField(int v) throws IOException {
            switch(v & 7) {
                case 0: {
                    this.skipRawVarint();
                    return true;
                }
                case 1: {
                    this.skipRawBytes(8);
                    return true;
                }
                default: {
                    if((v & 7) != 2) {
                        switch(v & 7) {
                            case 3: {
                                this.skipMessage();
                                this.checkLastTagWas(WireFormat.makeTag(v >>> 3, 4));
                                return true;
                            }
                            case 4: {
                                return false;
                            }
                            default: {
                                if((v & 7) == 5) {
                                    this.skipRawBytes(4);
                                    return true;
                                }
                                throw InvalidProtocolBufferException.invalidWireType();
                            }
                        }
                        return false;
                    }
                    this.skipRawBytes(this.readRawVarint32());
                    return true;
                }
            }
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean skipField(int v, CodedOutputStream codedOutputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void skipMessage() throws IOException {
            do {
                int v = this.readTag();
            }
            while(v != 0 && (this.skipField(v)));
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void skipMessage(CodedOutputStream codedOutputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int v) throws IOException {
        }

        private void skipRawBytesSlowPath(int v) throws IOException {
        }

        private void skipRawVarint() throws IOException {
            if(this.bufferSize - this.pos >= 10) {
                this.skipRawVarintFastPath();
                return;
            }
            this.skipRawVarintSlowPath();
        }

        private void skipRawVarintFastPath() throws IOException {
        }

        private void skipRawVarintSlowPath() throws IOException {
        }

        private boolean tryRefillBuffer(int v) throws IOException {
            if(this.pos + v > this.bufferSize) {
                int v1 = this.totalBytesRetired;
                int v2 = this.pos;
                if(v > this.sizeLimit - v1 - v2) {
                    return false;
                }
                if(v1 + v2 + v > this.currentLimit) {
                    return false;
                }
                RefillCallback codedInputStream$StreamDecoder$RefillCallback0 = this.refillCallback;
                if(codedInputStream$StreamDecoder$RefillCallback0 != null) {
                    codedInputStream$StreamDecoder$RefillCallback0.onRefill();
                }
                int v3 = this.pos;
                if(v3 > 0) {
                    int v4 = this.bufferSize;
                    if(v4 > v3) {
                        System.arraycopy(this.buffer, v3, this.buffer, 0, v4 - v3);
                    }
                    this.totalBytesRetired += v3;
                    this.bufferSize -= v3;
                    this.pos = 0;
                }
                int v5 = this.input.read(this.buffer, this.bufferSize, Math.min(this.buffer.length - this.bufferSize, this.sizeLimit - this.totalBytesRetired - this.bufferSize));
                if(v5 != 0 && v5 >= -1 && v5 <= this.buffer.length) {
                    if(v5 > 0) {
                        this.bufferSize += v5;
                        this.recomputeBufferSizeAfterLimit();
                        return this.bufferSize < v ? this.tryRefillBuffer(v) : true;
                    }
                    return false;
                }
                throw new IllegalStateException(this.input.getClass() + "#read(byte[]) returned invalid result: " + v5 + "\nThe InputStream implementation is buggy.");
            }
            throw new IllegalStateException("refillBuffer() called when " + v + " bytes were already available in buffer");
        }
    }

    static final class UnsafeDirectNioDecoder extends CodedInputStream {
        private final long address;
        private final ByteBuffer buffer;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private int lastTag;
        private long limit;
        private long pos;
        private long startPos;

        private UnsafeDirectNioDecoder(ByteBuffer byteBuffer0, boolean z) {
        }

        UnsafeDirectNioDecoder(ByteBuffer byteBuffer0, boolean z, com.google.protobuf.CodedInputStream.1 codedInputStream$10) {
        }

        private int bufferPos(long v) {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void checkLastTagWas(int v) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void enableAliasing(boolean z) {
            this.enableAliasing = z;
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int getLastTag() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int)(this.pos - this.startPos);
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean isAtEnd() throws IOException {
        }

        static boolean isSupported() {
            return true;
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void popLimit(int v) {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int pushLimit(int v) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean readBool() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public byte[] readByteArray() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws IOException {
            int v = this.readRawVarint32();
            if(v > 0 && v <= this.remaining()) {
                if(!this.immutable && (this.enableAliasing)) {
                    ByteBuffer byteBuffer0 = this.slice(this.pos, this.pos + ((long)v));
                    this.pos += (long)v;
                    return byteBuffer0;
                }
                byte[] arr_b = new byte[v];
                UnsafeUtil.copyMemory(this.pos, arr_b, 0L, v);
                this.pos += (long)v;
                return ByteBuffer.wrap(arr_b);
            }
            if(v == 0) {
                return Internal.EMPTY_BYTE_BUFFER;
            }
            throw v >= 0 ? InvalidProtocolBufferException.truncatedMessage() : InvalidProtocolBufferException.negativeSize();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public ByteString readBytes() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public double readDouble() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readEnum() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readFixed32() throws IOException {
            return this.readRawLittleEndian32();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readFixed64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public float readFloat() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public MessageLite readGroup(int v, Parser parser0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void readGroup(int v, Builder messageLite$Builder0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readInt32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readInt64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public MessageLite readMessage(Parser parser0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void readMessage(Builder messageLite$Builder0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            int v = this.readRawVarint32();
            if(this.recursionDepth < this.recursionLimit) {
                int v1 = this.pushLimit(v);
                ++this.recursionDepth;
                messageLite$Builder0.mergeFrom(this, extensionRegistryLite0);
                this.checkLastTagWas(0);
                --this.recursionDepth;
                this.popLimit(v1);
                return;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public byte readRawByte() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public byte[] readRawBytes(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws IOException {
            long v = this.pos;
            if(this.limit - v >= 4L) {
                this.pos = 4L + v;
                int v1 = UnsafeUtil.getByte(v) & 0xFF | (UnsafeUtil.getByte(1L + v) & 0xFF) << 8 | (UnsafeUtil.getByte(2L + v) & 0xFF) << 16;
                return (UnsafeUtil.getByte(v + 3L) & 0xFF) << 24 | v1;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readRawVarint32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readRawVarint64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readSFixed32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readSFixed64() throws IOException {
            return this.readRawLittleEndian64();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readSInt32() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readSInt64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public String readString() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readTag() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public int readUInt32() throws IOException {
            return this.readRawVarint32();
        }

        @Override  // com.google.protobuf.CodedInputStream
        public long readUInt64() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void readUnknownGroup(int v, Builder messageLite$Builder0) throws IOException {
        }

        private void recomputeBufferSizeAfterLimit() {
        }

        private int remaining() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void resetSizeCounter() {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean skipField(int v) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public boolean skipField(int v, CodedOutputStream codedOutputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void skipMessage() throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void skipMessage(CodedOutputStream codedOutputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.CodedInputStream
        public void skipRawBytes(int v) throws IOException {
        }

        private void skipRawVarint() throws IOException {
        }

        private void skipRawVarintFastPath() throws IOException {
        }

        private void skipRawVarintSlowPath() throws IOException {
            for(int v = 0; v < 10; ++v) {
                if(this.readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private ByteBuffer slice(long v, long v1) throws IOException {
            ByteBuffer byteBuffer0;
            int v2 = this.buffer.position();
            int v3 = this.buffer.limit();
            try {
                try {
                    this.buffer.position(this.bufferPos(v));
                    this.buffer.limit(this.bufferPos(v1));
                    byteBuffer0 = this.buffer.slice();
                }
                catch(IllegalArgumentException unused_ex) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                label_10:
                    this.buffer.position(v2);
                    this.buffer.limit(v3);
                    throw throwable0;
                }
            }
            catch(Throwable throwable0) {
                goto label_10;
            }
            this.buffer.position(v2);
            this.buffer.limit(v3);
            return byteBuffer0;
        }
    }

    private static final int DEFAULT_BUFFER_SIZE;
    private static final int DEFAULT_RECURSION_LIMIT;
    private static final int DEFAULT_SIZE_LIMIT;
    int recursionDepth;
    int recursionLimit;
    private boolean shouldDiscardUnknownFields;
    int sizeLimit;
    CodedInputStreamReader wrapper;

    private CodedInputStream() {
    }

    CodedInputStream(com.google.protobuf.CodedInputStream.1 codedInputStream$10) {
    }

    public abstract void checkLastTagWas(int arg1) throws InvalidProtocolBufferException;

    public static int decodeZigZag32(int v) {
    }

    public static long decodeZigZag64(long v) {
    }

    final void discardUnknownFields() {
    }

    public abstract void enableAliasing(boolean arg1);

    public abstract int getBytesUntilLimit();

    public abstract int getLastTag();

    public abstract int getTotalBytesRead();

    public abstract boolean isAtEnd() throws IOException;

    public static CodedInputStream newInstance(InputStream inputStream0) {
    }

    public static CodedInputStream newInstance(InputStream inputStream0, int v) {
    }

    public static CodedInputStream newInstance(Iterable iterable0) {
    }

    static CodedInputStream newInstance(Iterable iterable0, boolean z) {
        int v = 0;
        int v1 = 0;
        for(Object object0: iterable0) {
            ByteBuffer byteBuffer0 = (ByteBuffer)object0;
            v1 += byteBuffer0.remaining();
            if(byteBuffer0.hasArray()) {
                v |= 1;
                continue;
            }
            if(byteBuffer0.isDirect()) {
                v |= 2;
                continue;
            }
            v |= 4;
        }
        return v == 2 ? new IterableDirectByteBufferDecoder(iterable0, v1, z, null) : CodedInputStream.newInstance(new IterableByteBufferInputStream(iterable0));
    }

    public static CodedInputStream newInstance(ByteBuffer byteBuffer0) {
        return CodedInputStream.newInstance(byteBuffer0, false);
    }

    static CodedInputStream newInstance(ByteBuffer byteBuffer0, boolean z) {
    }

    public static CodedInputStream newInstance(byte[] arr_b) {
    }

    public static CodedInputStream newInstance(byte[] arr_b, int v, int v1) {
    }

    static CodedInputStream newInstance(byte[] arr_b, int v, int v1, boolean z) {
    }

    public abstract void popLimit(int arg1);

    public abstract int pushLimit(int arg1) throws InvalidProtocolBufferException;

    public abstract boolean readBool() throws IOException;

    public abstract byte[] readByteArray() throws IOException;

    public abstract ByteBuffer readByteBuffer() throws IOException;

    public abstract ByteString readBytes() throws IOException;

    public abstract double readDouble() throws IOException;

    public abstract int readEnum() throws IOException;

    public abstract int readFixed32() throws IOException;

    public abstract long readFixed64() throws IOException;

    public abstract float readFloat() throws IOException;

    public abstract MessageLite readGroup(int arg1, Parser arg2, ExtensionRegistryLite arg3) throws IOException;

    public abstract void readGroup(int arg1, Builder arg2, ExtensionRegistryLite arg3) throws IOException;

    public abstract int readInt32() throws IOException;

    public abstract long readInt64() throws IOException;

    public abstract MessageLite readMessage(Parser arg1, ExtensionRegistryLite arg2) throws IOException;

    public abstract void readMessage(Builder arg1, ExtensionRegistryLite arg2) throws IOException;

    public abstract byte readRawByte() throws IOException;

    public abstract byte[] readRawBytes(int arg1) throws IOException;

    public abstract int readRawLittleEndian32() throws IOException;

    public abstract long readRawLittleEndian64() throws IOException;

    public static int readRawVarint32(int v, InputStream inputStream0) throws IOException {
    }

    static int readRawVarint32(InputStream inputStream0) throws IOException {
        int v = inputStream0.read();
        if(v != -1) {
            return CodedInputStream.readRawVarint32(v, inputStream0);
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public abstract int readRawVarint32() throws IOException;

    public abstract long readRawVarint64() throws IOException;

    abstract long readRawVarint64SlowPath() throws IOException;

    public abstract int readSFixed32() throws IOException;

    public abstract long readSFixed64() throws IOException;

    public abstract int readSInt32() throws IOException;

    public abstract long readSInt64() throws IOException;

    public abstract String readString() throws IOException;

    public abstract String readStringRequireUtf8() throws IOException;

    public abstract int readTag() throws IOException;

    public abstract int readUInt32() throws IOException;

    public abstract long readUInt64() throws IOException;

    @Deprecated
    public abstract void readUnknownGroup(int arg1, Builder arg2) throws IOException;

    public abstract void resetSizeCounter();

    public final int setRecursionLimit(int v) {
    }

    public final int setSizeLimit(int v) {
    }

    final boolean shouldDiscardUnknownFields() {
        return this.shouldDiscardUnknownFields;
    }

    public abstract boolean skipField(int arg1) throws IOException;

    @Deprecated
    public abstract boolean skipField(int arg1, CodedOutputStream arg2) throws IOException;

    public abstract void skipMessage() throws IOException;

    public abstract void skipMessage(CodedOutputStream arg1) throws IOException;

    public abstract void skipRawBytes(int arg1) throws IOException;

    final void unsetDiscardUnknownFields() {
    }

    class com.google.protobuf.CodedInputStream.1 {
    }

}

