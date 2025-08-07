package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

abstract class BinaryReader implements Reader {
    static final class SafeHeapReader extends BinaryReader {
        private final byte[] buffer;
        private final boolean bufferIsImmutable;
        private int endGroupTag;
        private final int initialPos;
        private int limit;
        private int pos;
        private int tag;

        public SafeHeapReader(ByteBuffer byteBuffer0, boolean z) {
        }

        @Override  // com.google.protobuf.Reader
        public int getFieldNumber() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public int getTag() {
        }

        @Override  // com.google.protobuf.BinaryReader
        public int getTotalBytesRead() {
        }

        private boolean isAtEnd() {
        }

        @Override  // com.google.protobuf.Reader
        public boolean readBool() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readBoolList(List list0) throws IOException {
        }

        private byte readByte() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public ByteString readBytes() throws IOException {
            this.requireWireType(2);
            int v = this.readVarint32();
            if(v == 0) {
                return ByteString.EMPTY;
            }
            this.requireBytes(v);
            ByteString byteString0 = this.bufferIsImmutable ? ByteString.wrap(this.buffer, this.pos, v) : ByteString.copyFrom(this.buffer, this.pos, v);
            this.pos += v;
            return byteString0;
        }

        @Override  // com.google.protobuf.Reader
        public void readBytesList(List list0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public double readDouble() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readDoubleList(List list0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public int readEnum() throws IOException {
            this.requireWireType(0);
            return this.readVarint32();
        }

        @Override  // com.google.protobuf.Reader
        public void readEnumList(List list0) throws IOException {
        }

        private Object readField(FieldType wireFormat$FieldType0, Class class0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public int readFixed32() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readFixed32List(List list0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public long readFixed64() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readFixed64List(List list0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public float readFloat() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readFloatList(List list0) throws IOException {
        }

        private Object readGroup(Schema schema0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public Object readGroup(Class class0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public Object readGroupBySchemaWithCheck(Schema schema0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readGroupList(List list0, Schema schema0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readGroupList(List list0, Class class0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            this.readGroupList(list0, Protobuf.getInstance().schemaFor(class0), extensionRegistryLite0);
        }

        @Override  // com.google.protobuf.Reader
        public int readInt32() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readInt32List(List list0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public long readInt64() throws IOException {
            this.requireWireType(0);
            return this.readVarint64();
        }

        @Override  // com.google.protobuf.Reader
        public void readInt64List(List list0) throws IOException {
        }

        private int readLittleEndian32() throws IOException {
        }

        private int readLittleEndian32_NoCheck() {
        }

        private long readLittleEndian64() throws IOException {
        }

        private long readLittleEndian64_NoCheck() {
        }

        @Override  // com.google.protobuf.Reader
        public void readMap(Map map0, Metadata mapEntryLite$Metadata0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        private Object readMessage(Schema schema0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public Object readMessage(Class class0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public Object readMessageBySchemaWithCheck(Schema schema0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            this.requireWireType(2);
            return this.readMessage(schema0, extensionRegistryLite0);
        }

        @Override  // com.google.protobuf.Reader
        public void readMessageList(List list0, Schema schema0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readMessageList(List list0, Class class0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public int readSFixed32() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readSFixed32List(List list0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public long readSFixed64() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readSFixed64List(List list0) throws IOException {
            int v3;
            int v;
            if((list0 instanceof LongArrayList)) {
                switch(this.tag & 7) {
                    case 1: {
                        do {
                            ((LongArrayList)list0).addLong(this.readSFixed64());
                            if(this.isAtEnd()) {
                                return;
                            }
                            v = this.pos;
                        }
                        while(this.readVarint32() == this.tag);
                        this.pos = v;
                        return;
                    }
                    case 2: {
                        break;
                    }
                    default: {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                }
                int v1 = this.readVarint32();
                this.verifyPackedFixed64Length(v1);
                int v2 = this.pos + v1;
                while(this.pos < v2) {
                    ((LongArrayList)list0).addLong(this.readLittleEndian64_NoCheck());
                }
            }
            else {
                switch(this.tag & 7) {
                    case 1: {
                        do {
                            list0.add(Long.valueOf(this.readSFixed64()));
                            if(this.isAtEnd()) {
                                return;
                            }
                            v3 = this.pos;
                        }
                        while(this.readVarint32() == this.tag);
                        this.pos = v3;
                        return;
                    }
                    case 2: {
                        break;
                    }
                    default: {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                }
                int v4 = this.readVarint32();
                this.verifyPackedFixed64Length(v4);
                int v5 = this.pos + v4;
                while(this.pos < v5) {
                    list0.add(Long.valueOf(this.readLittleEndian64_NoCheck()));
                }
            }
        }

        @Override  // com.google.protobuf.Reader
        public int readSInt32() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readSInt32List(List list0) throws IOException {
            int v3;
            int v;
            if((list0 instanceof IntArrayList)) {
                switch(this.tag & 7) {
                    case 0: {
                        do {
                            ((IntArrayList)list0).addInt(this.readSInt32());
                            if(this.isAtEnd()) {
                                return;
                            }
                            v = this.pos;
                        }
                        while(this.readVarint32() == this.tag);
                        this.pos = v;
                        return;
                    }
                    case 2: {
                        break;
                    }
                    default: {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                }
                int v1 = this.readVarint32();
                int v2 = this.pos + v1;
                while(this.pos < v2) {
                    ((IntArrayList)list0).addInt(CodedInputStream.decodeZigZag32(this.readVarint32()));
                }
            }
            else {
                switch(this.tag & 7) {
                    case 0: {
                        do {
                            list0.add(Integer.valueOf(this.readSInt32()));
                            if(this.isAtEnd()) {
                                return;
                            }
                            v3 = this.pos;
                        }
                        while(this.readVarint32() == this.tag);
                        this.pos = v3;
                        return;
                    }
                    case 2: {
                        break;
                    }
                    default: {
                        throw InvalidProtocolBufferException.invalidWireType();
                    }
                }
                int v4 = this.readVarint32();
                int v5 = this.pos + v4;
                while(this.pos < v5) {
                    list0.add(Integer.valueOf(CodedInputStream.decodeZigZag32(this.readVarint32())));
                }
            }
        }

        @Override  // com.google.protobuf.Reader
        public long readSInt64() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readSInt64List(List list0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public String readString() throws IOException {
        }

        public String readStringInternal(boolean z) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readStringList(List list0) throws IOException {
            this.readStringListInternal(list0, false);
        }

        public void readStringListInternal(List list0, boolean z) throws IOException {
            int v1;
            int v;
            if((this.tag & 7) == 2) {
                if(((list0 instanceof LazyStringList)) && !z) {
                    do {
                        ((LazyStringList)list0).add(this.readBytes());
                        if(this.isAtEnd()) {
                            return;
                        }
                        v = this.pos;
                    }
                    while(this.readVarint32() == this.tag);
                    this.pos = v;
                    return;
                }
                do {
                    list0.add(this.readStringInternal(z));
                    if(this.isAtEnd()) {
                        return;
                    }
                    v1 = this.pos;
                }
                while(this.readVarint32() == this.tag);
                this.pos = v1;
                return;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        @Override  // com.google.protobuf.Reader
        public void readStringListRequireUtf8(List list0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public String readStringRequireUtf8() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public int readUInt32() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readUInt32List(List list0) throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public long readUInt64() throws IOException {
        }

        @Override  // com.google.protobuf.Reader
        public void readUInt64List(List list0) throws IOException {
        }

        private int readVarint32() throws IOException {
        }

        public long readVarint64() throws IOException {
        }

        private long readVarint64SlowPath() throws IOException {
            long v = 0L;
            for(int v1 = 0; v1 < 0x40; v1 += 7) {
                int v2 = this.readByte();
                v |= ((long)(v2 & 0x7F)) << v1;
                if((v2 & 0x80) == 0) {
                    return v;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void requireBytes(int v) throws IOException {
        }

        private void requirePosition(int v) throws IOException {
        }

        private void requireWireType(int v) throws IOException {
        }

        private void skipBytes(int v) throws IOException {
            this.requireBytes(v);
            this.pos += v;
        }

        @Override  // com.google.protobuf.Reader
        public boolean skipField() throws IOException {
        }

        private void skipGroup() throws IOException {
        }

        private void skipVarint() throws IOException {
        }

        private void skipVarintSlowPath() throws IOException {
        }

        private void verifyPackedFixed32Length(int v) throws IOException {
        }

        private void verifyPackedFixed64Length(int v) throws IOException {
        }
    }

    private static final int FIXED32_MULTIPLE_MASK;
    private static final int FIXED64_MULTIPLE_MASK;

    private BinaryReader() {
    }

    BinaryReader(com.google.protobuf.BinaryReader.1 binaryReader$10) {
    }

    public abstract int getTotalBytesRead();

    public static BinaryReader newInstance(ByteBuffer byteBuffer0, boolean z) {
    }

    @Override  // com.google.protobuf.Reader
    public boolean shouldDiscardUnknownFields() {
        return false;
    }

    class com.google.protobuf.BinaryReader.1 {
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
        }
    }

}

