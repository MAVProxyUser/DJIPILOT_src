package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

final class CodedInputStreamReader implements Reader {
    private static final int FIXED32_MULTIPLE_MASK;
    private static final int FIXED64_MULTIPLE_MASK;
    private static final int NEXT_TAG_UNSET;
    private int endGroupTag;
    private final CodedInputStream input;
    private int nextTag;
    private int tag;

    private CodedInputStreamReader(CodedInputStream codedInputStream0) {
        this.nextTag = 0;
        this.input = (CodedInputStream)Internal.checkNotNull(codedInputStream0, "input");
        this.input.wrapper = this;
    }

    public static CodedInputStreamReader forCodedInput(CodedInputStream codedInputStream0) {
    }

    @Override  // com.google.protobuf.Reader
    public int getFieldNumber() throws IOException {
    }

    @Override  // com.google.protobuf.Reader
    public int getTag() {
    }

    @Override  // com.google.protobuf.Reader
    public boolean readBool() throws IOException {
        this.requireWireType(0);
        return this.input.readBool();
    }

    @Override  // com.google.protobuf.Reader
    public void readBoolList(List list0) throws IOException {
        int v3;
        int v;
        if((list0 instanceof BooleanArrayList)) {
            switch(this.tag & 7) {
                case 0: {
                    do {
                        ((BooleanArrayList)list0).addBoolean(this.input.readBool());
                        if(this.input.isAtEnd()) {
                            return;
                        }
                        v = this.input.readTag();
                    }
                    while(v == this.tag);
                    this.nextTag = v;
                    return;
                }
                case 2: {
                    break;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
            int v1 = this.input.readUInt32();
            int v2 = this.input.getTotalBytesRead() + v1;
            do {
                ((BooleanArrayList)list0).addBoolean(this.input.readBool());
            }
            while(this.input.getTotalBytesRead() < v2);
            this.requirePosition(v2);
            return;
        }
        switch(this.tag & 7) {
            case 0: {
                do {
                    list0.add(Boolean.valueOf(this.input.readBool()));
                    if(this.input.isAtEnd()) {
                        return;
                    }
                    v3 = this.input.readTag();
                }
                while(v3 == this.tag);
                this.nextTag = v3;
                return;
            }
            case 2: {
                break;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        int v4 = this.input.readUInt32();
        int v5 = this.input.getTotalBytesRead() + v4;
        do {
            list0.add(Boolean.valueOf(this.input.readBool()));
        }
        while(this.input.getTotalBytesRead() < v5);
        this.requirePosition(v5);
    }

    @Override  // com.google.protobuf.Reader
    public ByteString readBytes() throws IOException {
    }

    @Override  // com.google.protobuf.Reader
    public void readBytesList(List list0) throws IOException {
    }

    @Override  // com.google.protobuf.Reader
    public double readDouble() throws IOException {
    }

    @Override  // com.google.protobuf.Reader
    public void readDoubleList(List list0) throws IOException {
        int v3;
        int v;
        if((list0 instanceof DoubleArrayList)) {
            switch(this.tag & 7) {
                case 1: {
                    do {
                        ((DoubleArrayList)list0).addDouble(this.input.readDouble());
                        if(this.input.isAtEnd()) {
                            return;
                        }
                        v = this.input.readTag();
                    }
                    while(v == this.tag);
                    this.nextTag = v;
                    return;
                }
                case 2: {
                    break;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
            int v1 = this.input.readUInt32();
            this.verifyPackedFixed64Length(v1);
            int v2 = this.input.getTotalBytesRead() + v1;
            do {
                ((DoubleArrayList)list0).addDouble(this.input.readDouble());
            }
            while(this.input.getTotalBytesRead() < v2);
            return;
        }
        switch(this.tag & 7) {
            case 1: {
                do {
                    list0.add(Double.valueOf(this.input.readDouble()));
                    if(this.input.isAtEnd()) {
                        return;
                    }
                    v3 = this.input.readTag();
                }
                while(v3 == this.tag);
                this.nextTag = v3;
                return;
            }
            case 2: {
                break;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        int v4 = this.input.readUInt32();
        this.verifyPackedFixed64Length(v4);
        int v5 = this.input.getTotalBytesRead() + v4;
        do {
            list0.add(Double.valueOf(this.input.readDouble()));
        }
        while(this.input.getTotalBytesRead() < v5);
    }

    @Override  // com.google.protobuf.Reader
    public int readEnum() throws IOException {
    }

    @Override  // com.google.protobuf.Reader
    public void readEnumList(List list0) throws IOException {
    }

    private Object readField(FieldType wireFormat$FieldType0, Class class0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        switch(com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[wireFormat$FieldType0.ordinal()]) {
            case 1: {
                return Boolean.valueOf(this.readBool());
            }
            case 2: {
                return this.readBytes();
            }
            case 3: {
                return this.readDouble();
            }
            case 4: {
                return this.readEnum();
            }
            case 5: {
                return this.readFixed32();
            }
            case 6: {
                return this.readFixed64();
            }
            case 7: {
                return this.readFloat();
            }
            case 8: {
                return this.readInt32();
            }
            case 9: {
                return this.readInt64();
            }
            case 10: {
                return this.readMessage(class0, extensionRegistryLite0);
            }
            case 11: {
                return this.readSFixed32();
            }
            case 12: {
                return this.readSFixed64();
            }
            case 13: {
                return this.readSInt32();
            }
            case 14: {
                return this.readSInt64();
            }
            case 15: {
                return this.readStringRequireUtf8();
            }
            case 16: {
                return this.readUInt32();
            }
            case 17: {
                return this.readUInt64();
            }
            default: {
                throw new RuntimeException("unsupported field type.");
            }
        }
    }

    @Override  // com.google.protobuf.Reader
    public int readFixed32() throws IOException {
        this.requireWireType(5);
        return this.input.readFixed32();
    }

    @Override  // com.google.protobuf.Reader
    public void readFixed32List(List list0) throws IOException {
    }

    @Override  // com.google.protobuf.Reader
    public long readFixed64() throws IOException {
        this.requireWireType(1);
        return this.input.readFixed64();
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
        int v = this.endGroupTag;
        this.endGroupTag = WireFormat.makeTag(this.tag >>> 3, 4);
        try {
            Object object0 = schema0.newInstance();
            schema0.mergeFrom(object0, this, extensionRegistryLite0);
            schema0.makeImmutable(object0);
            if(this.tag == this.endGroupTag) {
                this.endGroupTag = v;
                return object0;
            }
            throw InvalidProtocolBufferException.parseFailure();
        }
        catch(Throwable throwable0) {
            this.endGroupTag = v;
            throw throwable0;
        }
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
        this.requireWireType(0);
        return this.input.readInt32();
    }

    @Override  // com.google.protobuf.Reader
    public void readInt32List(List list0) throws IOException {
    }

    @Override  // com.google.protobuf.Reader
    public long readInt64() throws IOException {
    }

    @Override  // com.google.protobuf.Reader
    public void readInt64List(List list0) throws IOException {
        int v3;
        int v;
        if((list0 instanceof LongArrayList)) {
            switch(this.tag & 7) {
                case 0: {
                    do {
                        ((LongArrayList)list0).addLong(this.input.readInt64());
                        if(this.input.isAtEnd()) {
                            return;
                        }
                        v = this.input.readTag();
                    }
                    while(v == this.tag);
                    this.nextTag = v;
                    return;
                }
                case 2: {
                    break;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
            int v1 = this.input.readUInt32();
            int v2 = this.input.getTotalBytesRead() + v1;
            do {
                ((LongArrayList)list0).addLong(this.input.readInt64());
            }
            while(this.input.getTotalBytesRead() < v2);
            this.requirePosition(v2);
            return;
        }
        switch(this.tag & 7) {
            case 0: {
                do {
                    list0.add(Long.valueOf(this.input.readInt64()));
                    if(this.input.isAtEnd()) {
                        return;
                    }
                    v3 = this.input.readTag();
                }
                while(v3 == this.tag);
                this.nextTag = v3;
                return;
            }
            case 2: {
                break;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        int v4 = this.input.readUInt32();
        int v5 = this.input.getTotalBytesRead() + v4;
        do {
            list0.add(Long.valueOf(this.input.readInt64()));
        }
        while(this.input.getTotalBytesRead() < v5);
        this.requirePosition(v5);
    }

    @Override  // com.google.protobuf.Reader
    public void readMap(Map map0, Metadata mapEntryLite$Metadata0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    private Object readMessage(Schema schema0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        int v = this.input.readUInt32();
        if(this.input.recursionDepth < this.input.recursionLimit) {
            int v1 = this.input.pushLimit(v);
            Object object0 = schema0.newInstance();
            ++this.input.recursionDepth;
            schema0.mergeFrom(object0, this, extensionRegistryLite0);
            schema0.makeImmutable(object0);
            this.input.checkLastTagWas(0);
            --this.input.recursionDepth;
            this.input.popLimit(v1);
            return object0;
        }
        throw InvalidProtocolBufferException.recursionLimitExceeded();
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
        int v1;
        if((this.tag & 7) == 2) {
            int v = this.tag;
            do {
                list0.add(this.readMessage(schema0, extensionRegistryLite0));
                if((this.input.isAtEnd()) || this.nextTag != 0) {
                    return;
                }
                v1 = this.input.readTag();
            }
            while(v1 == v);
            this.nextTag = v1;
            return;
        }
        throw InvalidProtocolBufferException.invalidWireType();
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
                        ((LongArrayList)list0).addLong(this.input.readSFixed64());
                        if(this.input.isAtEnd()) {
                            return;
                        }
                        v = this.input.readTag();
                    }
                    while(v == this.tag);
                    this.nextTag = v;
                    return;
                }
                case 2: {
                    break;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
            int v1 = this.input.readUInt32();
            this.verifyPackedFixed64Length(v1);
            int v2 = this.input.getTotalBytesRead() + v1;
            do {
                ((LongArrayList)list0).addLong(this.input.readSFixed64());
            }
            while(this.input.getTotalBytesRead() < v2);
            return;
        }
        switch(this.tag & 7) {
            case 1: {
                do {
                    list0.add(Long.valueOf(this.input.readSFixed64()));
                    if(this.input.isAtEnd()) {
                        return;
                    }
                    v3 = this.input.readTag();
                }
                while(v3 == this.tag);
                this.nextTag = v3;
                return;
            }
            case 2: {
                break;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        int v4 = this.input.readUInt32();
        this.verifyPackedFixed64Length(v4);
        int v5 = this.input.getTotalBytesRead() + v4;
        do {
            list0.add(Long.valueOf(this.input.readSFixed64()));
        }
        while(this.input.getTotalBytesRead() < v5);
    }

    @Override  // com.google.protobuf.Reader
    public int readSInt32() throws IOException {
    }

    @Override  // com.google.protobuf.Reader
    public void readSInt32List(List list0) throws IOException {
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

    @Override  // com.google.protobuf.Reader
    public void readStringList(List list0) throws IOException {
        this.readStringListInternal(list0, false);
    }

    public void readStringListInternal(List list0, boolean z) throws IOException {
    }

    @Override  // com.google.protobuf.Reader
    public void readStringListRequireUtf8(List list0) throws IOException {
    }

    @Override  // com.google.protobuf.Reader
    public String readStringRequireUtf8() throws IOException {
        this.requireWireType(2);
        return this.input.readStringRequireUtf8();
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
        int v3;
        int v;
        if((list0 instanceof LongArrayList)) {
            switch(this.tag & 7) {
                case 0: {
                    do {
                        ((LongArrayList)list0).addLong(this.input.readUInt64());
                        if(this.input.isAtEnd()) {
                            return;
                        }
                        v = this.input.readTag();
                    }
                    while(v == this.tag);
                    this.nextTag = v;
                    return;
                }
                case 2: {
                    break;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
            int v1 = this.input.readUInt32();
            int v2 = this.input.getTotalBytesRead() + v1;
            do {
                ((LongArrayList)list0).addLong(this.input.readUInt64());
            }
            while(this.input.getTotalBytesRead() < v2);
            this.requirePosition(v2);
            return;
        }
        switch(this.tag & 7) {
            case 0: {
                do {
                    list0.add(Long.valueOf(this.input.readUInt64()));
                    if(this.input.isAtEnd()) {
                        return;
                    }
                    v3 = this.input.readTag();
                }
                while(v3 == this.tag);
                this.nextTag = v3;
                return;
            }
            case 2: {
                break;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        int v4 = this.input.readUInt32();
        int v5 = this.input.getTotalBytesRead() + v4;
        do {
            list0.add(Long.valueOf(this.input.readUInt64()));
        }
        while(this.input.getTotalBytesRead() < v5);
        this.requirePosition(v5);
    }

    private void requirePosition(int v) throws IOException {
    }

    private void requireWireType(int v) throws IOException {
    }

    @Override  // com.google.protobuf.Reader
    public boolean shouldDiscardUnknownFields() {
    }

    @Override  // com.google.protobuf.Reader
    public boolean skipField() throws IOException {
    }

    private void verifyPackedFixed32Length(int v) throws IOException {
        if((v & 3) == 0) {
            return;
        }
        throw InvalidProtocolBufferException.parseFailure();
    }

    private void verifyPackedFixed64Length(int v) throws IOException {
    }

    class com.google.protobuf.CodedInputStreamReader.1 {
        static final int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType = new int[FieldType.values().length];
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.BOOL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.BYTES.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.DOUBLE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.ENUM.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FIXED32.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FIXED64.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FLOAT.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.INT32.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.INT64.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.MESSAGE.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SFIXED32.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SFIXED64.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SINT32.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SINT64.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.STRING.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.UINT32.ordinal()] = 16;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.google.protobuf.CodedInputStreamReader.1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.UINT64.ordinal()] = 17;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

