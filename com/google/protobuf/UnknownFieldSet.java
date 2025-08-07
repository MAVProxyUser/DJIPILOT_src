package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.TreeMap;

public final class UnknownFieldSet implements MessageLite {
    public static final class Builder implements com.google.protobuf.MessageLite.Builder {
        private Map fields;
        private com.google.protobuf.UnknownFieldSet.Field.Builder lastField;
        private int lastFieldNumber;

        static Builder access$000() {
            return Builder.create();
        }

        public Builder addField(int v, Field unknownFieldSet$Field0) {
        }

        public Map asMap() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
        }

        public UnknownFieldSet build() {
            UnknownFieldSet unknownFieldSet0;
            this.getFieldBuilder(0);
            if(this.fields.isEmpty()) {
                unknownFieldSet0 = UnknownFieldSet.getDefaultInstance();
            }
            else {
                Map map0 = Collections.unmodifiableMap(((TreeMap)this.fields).descendingMap());
                unknownFieldSet0 = new UnknownFieldSet(Collections.unmodifiableMap(this.fields), map0);
            }
            this.fields = null;
            return unknownFieldSet0;
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite buildPartial() {
        }

        public UnknownFieldSet buildPartial() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder clear() {
        }

        public Builder clear() {
        }

        public Builder clearField(int v) {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder clone() {
        }

        public Builder clone() {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        private static Builder create() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        public UnknownFieldSet getDefaultInstanceForType() {
        }

        private com.google.protobuf.UnknownFieldSet.Field.Builder getFieldBuilder(int v) {
        }

        public boolean hasField(int v) {
            if(v != 0) {
                return v == this.lastFieldNumber || (this.fields.containsKey(Integer.valueOf(v)));
            }
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public boolean mergeDelimitedFrom(InputStream inputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public boolean mergeDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeField(int v, Field unknownFieldSet$Field0) {
        }

        public boolean mergeFieldFrom(int v, CodedInputStream codedInputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(ByteString byteString0) throws InvalidProtocolBufferException {
            return this.mergeFrom(byteString0);
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedInputStream0) throws IOException {
            return this.mergeFrom(codedInputStream0);
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(MessageLite messageLite0) {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(InputStream inputStream0) throws IOException {
            return this.mergeFrom(inputStream0);
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return this.mergeFrom(arr_b, extensionRegistryLite0);
        }

        public Builder mergeFrom(ByteString byteString0) throws InvalidProtocolBufferException {
        }

        public Builder mergeFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public Builder mergeFrom(CodedInputStream codedInputStream0) throws IOException {
            do {
                int v = codedInputStream0.readTag();
            }
            while(v != 0 && (this.mergeFieldFrom(v, codedInputStream0)));
            return this;
        }

        public Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(MessageLite messageLite0) {
        }

        public Builder mergeFrom(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder mergeFrom(InputStream inputStream0) throws IOException {
        }

        public Builder mergeFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(byte[] arr_b) throws InvalidProtocolBufferException {
        }

        public Builder mergeFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
            try {
                CodedInputStream codedInputStream0 = CodedInputStream.newInstance(arr_b, v, v1);
                this.mergeFrom(codedInputStream0);
                codedInputStream0.checkLastTagWas(0);
                return this;
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                throw invalidProtocolBufferException0;
            }
            catch(IOException iOException0) {
                throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", iOException0);
            }
        }

        public Builder mergeFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return this.mergeFrom(arr_b, v, v1);
        }

        public Builder mergeFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public Builder mergeLengthDelimitedField(int v, ByteString byteString0) {
        }

        public Builder mergeVarintField(int v, int v1) {
            if(v != 0) {
                this.getFieldBuilder(v).addVarint(((long)v1));
                return this;
            }
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }

        private void reinitialize() {
        }
    }

    public static final class Field {
        public static final class com.google.protobuf.UnknownFieldSet.Field.Builder {
            private Field result;

            static com.google.protobuf.UnknownFieldSet.Field.Builder access$300() {
            }

            public com.google.protobuf.UnknownFieldSet.Field.Builder addFixed32(int v) {
            }

            public com.google.protobuf.UnknownFieldSet.Field.Builder addFixed64(long v) {
            }

            public com.google.protobuf.UnknownFieldSet.Field.Builder addGroup(UnknownFieldSet unknownFieldSet0) {
                if(Field.access$900(this.result) == null) {
                    Field.access$902(this.result, new ArrayList());
                }
                Field.access$900(this.result).add(unknownFieldSet0);
                return this;
            }

            public com.google.protobuf.UnknownFieldSet.Field.Builder addLengthDelimited(ByteString byteString0) {
            }

            public com.google.protobuf.UnknownFieldSet.Field.Builder addVarint(long v) {
            }

            public Field build() {
            }

            public com.google.protobuf.UnknownFieldSet.Field.Builder clear() {
            }

            private static com.google.protobuf.UnknownFieldSet.Field.Builder create() {
            }

            public com.google.protobuf.UnknownFieldSet.Field.Builder mergeFrom(Field unknownFieldSet$Field0) {
            }
        }

        private static final Field fieldDefaultInstance;
        private List fixed32;
        private List fixed64;
        private List group;
        private List lengthDelimited;
        private List varint;

        static {
        }

        private Field() {
        }

        Field(com.google.protobuf.UnknownFieldSet.1 unknownFieldSet$10) {
        }

        static void access$100(Field unknownFieldSet$Field0, int v, Writer writer0) throws IOException {
            unknownFieldSet$Field0.writeAsMessageSetExtensionTo(v, writer0);
        }

        static List access$500(Field unknownFieldSet$Field0) {
        }

        static List access$502(Field unknownFieldSet$Field0, List list0) {
        }

        static List access$600(Field unknownFieldSet$Field0) {
        }

        static List access$602(Field unknownFieldSet$Field0, List list0) {
            unknownFieldSet$Field0.fixed32 = list0;
            return list0;
        }

        static List access$700(Field unknownFieldSet$Field0) {
            return unknownFieldSet$Field0.fixed64;
        }

        static List access$702(Field unknownFieldSet$Field0, List list0) {
        }

        static List access$800(Field unknownFieldSet$Field0) {
        }

        static List access$802(Field unknownFieldSet$Field0, List list0) {
        }

        static List access$900(Field unknownFieldSet$Field0) {
        }

        static List access$902(Field unknownFieldSet$Field0, List list0) {
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return (object0 instanceof Field) ? Arrays.equals(this.getIdentityArray(), ((Field)object0).getIdentityArray()) : false;
        }

        public static Field getDefaultInstance() {
            return Field.fieldDefaultInstance;
        }

        public List getFixed32List() {
            return this.fixed32;
        }

        public List getFixed64List() {
            return this.fixed64;
        }

        public List getGroupList() {
        }

        private Object[] getIdentityArray() {
        }

        public List getLengthDelimitedList() {
        }

        public int getSerializedSize(int v) {
        }

        public int getSerializedSizeAsMessageSetExtension(int v) {
        }

        public List getVarintList() {
        }

        @Override
        public int hashCode() {
            return Arrays.hashCode(this.getIdentityArray());
        }

        public static com.google.protobuf.UnknownFieldSet.Field.Builder newBuilder() {
        }

        public static com.google.protobuf.UnknownFieldSet.Field.Builder newBuilder(Field unknownFieldSet$Field0) {
        }

        public ByteString toByteString(int v) {
        }

        private void writeAsMessageSetExtensionTo(int v, Writer writer0) throws IOException {
        }

        public void writeAsMessageSetExtensionTo(int v, CodedOutputStream codedOutputStream0) throws IOException {
        }

        public void writeTo(int v, CodedOutputStream codedOutputStream0) throws IOException {
        }

        void writeTo(int v, Writer writer0) throws IOException {
        }
    }

    public static final class Parser extends AbstractParser {
        public UnknownFieldSet parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Parser
        public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }
    }

    private static final Parser PARSER;
    private static final UnknownFieldSet defaultInstance;
    private final Map fields;
    private final Map fieldsDescending;

    static {
    }

    private UnknownFieldSet() {
    }

    UnknownFieldSet(Map map0, Map map1) {
    }

    static Map access$200(UnknownFieldSet unknownFieldSet0) {
    }

    public Map asMap() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static UnknownFieldSet getDefaultInstance() {
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public MessageLite getDefaultInstanceForType() {
    }

    public UnknownFieldSet getDefaultInstanceForType() {
    }

    public Field getField(int v) {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.Parser getParserForType() {
    }

    public final Parser getParserForType() {
        return UnknownFieldSet.PARSER;
    }

    @Override  // com.google.protobuf.MessageLite
    public int getSerializedSize() {
    }

    public int getSerializedSizeAsMessageSet() {
        Iterator iterator0 = this.fields.entrySet().iterator();
        int v;
        for(v = 0; iterator0.hasNext(); v += ((Field)((Map.Entry)object0).getValue()).getSerializedSizeAsMessageSetExtension(((Integer)((Map.Entry)object0).getKey()).intValue())) {
            Object object0 = iterator0.next();
        }
        return v;
    }

    public boolean hasField(int v) {
    }

    @Override
    public int hashCode() {
        return this.fields.hashCode();
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public boolean isInitialized() {
    }

    public static Builder newBuilder() {
    }

    public static Builder newBuilder(UnknownFieldSet unknownFieldSet0) {
        return UnknownFieldSet.newBuilder().mergeFrom(unknownFieldSet0);
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder newBuilderForType() {
    }

    public Builder newBuilderForType() {
    }

    public static UnknownFieldSet parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    public static UnknownFieldSet parseFrom(CodedInputStream codedInputStream0) throws IOException {
    }

    public static UnknownFieldSet parseFrom(InputStream inputStream0) throws IOException {
    }

    public static UnknownFieldSet parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder toBuilder() {
    }

    public Builder toBuilder() {
        return UnknownFieldSet.newBuilder().mergeFrom(this);
    }

    @Override  // com.google.protobuf.MessageLite
    public byte[] toByteArray() {
        try {
            byte[] arr_b = new byte[this.getSerializedSize()];
            CodedOutputStream codedOutputStream0 = CodedOutputStream.newInstance(arr_b);
            this.writeTo(codedOutputStream0);
            codedOutputStream0.checkNoSpaceLeft();
            return arr_b;
        }
        catch(IOException iOException0) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", iOException0);
        }
    }

    @Override  // com.google.protobuf.MessageLite
    public ByteString toByteString() {
    }

    @Override
    public String toString() {
        return TextFormat.printToString(this);
    }

    public void writeAsMessageSetTo(CodedOutputStream codedOutputStream0) throws IOException {
        for(Object object0: this.fields.entrySet()) {
            ((Field)((Map.Entry)object0).getValue()).writeAsMessageSetExtensionTo(((Integer)((Map.Entry)object0).getKey()).intValue(), codedOutputStream0);
        }
    }

    void writeAsMessageSetTo(Writer writer0) throws IOException {
        if(writer0.fieldOrder() == FieldOrder.DESCENDING) {
            for(Object object0: this.fieldsDescending.entrySet()) {
                Field.access$100(((Field)((Map.Entry)object0).getValue()), ((Integer)((Map.Entry)object0).getKey()).intValue(), writer0);
            }
        }
        else {
            for(Object object1: this.fields.entrySet()) {
                Field.access$100(((Field)((Map.Entry)object1).getValue()), ((Integer)((Map.Entry)object1).getKey()).intValue(), writer0);
            }
        }
    }

    @Override  // com.google.protobuf.MessageLite
    public void writeDelimitedTo(OutputStream outputStream0) throws IOException {
    }

    @Override  // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
    }

    void writeTo(Writer writer0) throws IOException {
    }

    @Override  // com.google.protobuf.MessageLite
    public void writeTo(OutputStream outputStream0) throws IOException {
    }

    class com.google.protobuf.UnknownFieldSet.1 {
    }

}

