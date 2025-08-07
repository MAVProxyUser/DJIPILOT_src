package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Map;

public final class Struct extends GeneratedMessageV3 implements StructOrBuilder {
    public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements StructOrBuilder {
        private int bitField0_;
        private MapField fields_;

        private Builder() {
        }

        private Builder(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.Struct.1 struct$10) {
        }

        Builder(com.google.protobuf.Struct.1 struct$10) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.addRepeatedField(descriptors$FieldDescriptor0, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message build() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
        }

        public Struct build() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message buildPartial() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite buildPartial() {
        }

        public Struct buildPartial() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.MessageLite.Builder clear() {
            return this.clear();
        }

        public Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public Builder clearFields() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessageLite.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clone() {
            return this.clone();
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.MessageLite.Builder clone() {
        }

        public Builder clone() {
            return (Builder)super.clone();
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // com.google.protobuf.StructOrBuilder
        public boolean containsFields(String s) {
            if(s != null) {
                return this.internalGetFields().getMap().containsKey(s);
            }
            throw new NullPointerException();
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        public Struct getDefaultInstanceForType() {
            return Struct.getDefaultInstance();
        }

        public static final Descriptor getDescriptor() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
        public Descriptor getDescriptorForType() {
        }

        @Override  // com.google.protobuf.StructOrBuilder
        public Map getFields() {
        }

        @Override  // com.google.protobuf.StructOrBuilder
        public int getFieldsCount() {
        }

        @Override  // com.google.protobuf.StructOrBuilder
        public Map getFieldsMap() {
        }

        @Override  // com.google.protobuf.StructOrBuilder
        public Value getFieldsOrDefault(String s, Value value0) {
        }

        @Override  // com.google.protobuf.StructOrBuilder
        public Value getFieldsOrThrow(String s) {
        }

        @Deprecated
        public Map getMutableFields() {
            return this.internalGetMutableFields().getMutableMap();
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        protected FieldAccessorTable internalGetFieldAccessorTable() {
        }

        private MapField internalGetFields() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        protected MapField internalGetMapField(int v) {
            if(v == 1) {
                return this.internalGetFields();
            }
            throw new RuntimeException("Invalid map field number: " + v);
        }

        private MapField internalGetMutableFields() {
            this.onChanged();
            if(this.fields_ == null) {
                this.fields_ = MapField.newMapField(FieldsDefaultEntryHolder.defaultEntry);
            }
            if(!this.fields_.isMutable()) {
                this.fields_ = this.fields_.copy();
            }
            return this.fields_;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        protected MapField internalGetMutableMapField(int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
        }

        private void maybeForceBuilderInitialization() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder mergeFrom(Message message0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(Message message0) {
        }

        public Builder mergeFrom(Struct struct0) {
            if(struct0 == Struct.getDefaultInstance()) {
                return this;
            }
            this.internalGetMutableFields().mergeFrom(Struct.access$400(struct0));
            this.mergeUnknownFields(struct0.unknownFields);
            this.onChanged();
            return this;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder putAllFields(Map map0) {
        }

        public Builder putFields(String s, Value value0) {
        }

        public Builder removeFields(String s) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.setField(descriptors$FieldDescriptor0, object0);
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return (Builder)super.setField(descriptors$FieldDescriptor0, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.setUnknownFields(unknownFieldSet0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }
    }

    static final class FieldsDefaultEntryHolder {
        static final MapEntry defaultEntry;

        static {
        }
    }

    private static final Struct DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER;
    private static final Parser PARSER;
    private MapField fields_;
    private byte memoizedIsInitialized;
    private static final long serialVersionUID;

    static {
    }

    private Struct() {
        this.memoizedIsInitialized = -1;
    }

    private Struct(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    Struct(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.Struct.1 struct$10) throws InvalidProtocolBufferException {
    }

    private Struct(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
    }

    Struct(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.Struct.1 struct$10) {
    }

    static MapField access$300(Struct struct0) {
    }

    static MapField access$302(Struct struct0, MapField mapField0) {
    }

    static MapField access$400(Struct struct0) {
        return struct0.internalGetFields();
    }

    static Parser access$500() {
    }

    @Override  // com.google.protobuf.StructOrBuilder
    public boolean containsFields(String s) {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Struct)) {
            return super.equals(object0);
        }
        return !this.internalGetFields().equals(((Struct)object0).internalGetFields()) ? false : this.unknownFields.equals(((Struct)object0).unknownFields);
    }

    public static Struct getDefaultInstance() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Message getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public MessageLite getDefaultInstanceForType() {
    }

    public Struct getDefaultInstanceForType() {
    }

    public static final Descriptor getDescriptor() {
    }

    @Override  // com.google.protobuf.StructOrBuilder
    public Map getFields() {
    }

    @Override  // com.google.protobuf.StructOrBuilder
    public int getFieldsCount() {
    }

    @Override  // com.google.protobuf.StructOrBuilder
    public Map getFieldsMap() {
    }

    @Override  // com.google.protobuf.StructOrBuilder
    public Value getFieldsOrDefault(String s, Value value0) {
    }

    @Override  // com.google.protobuf.StructOrBuilder
    public Value getFieldsOrThrow(String s) {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public Parser getParserForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public int getSerializedSize() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public int hashCode() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected FieldAccessorTable internalGetFieldAccessorTable() {
    }

    private MapField internalGetFields() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected MapField internalGetMapField(int v) {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
    }

    public static Builder newBuilder() {
    }

    public static Builder newBuilder(Struct struct0) {
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder newBuilderForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected com.google.protobuf.Message.Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder newBuilderForType() {
    }

    public Builder newBuilderForType() {
    }

    protected Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
    }

    public static Struct parseDelimitedFrom(InputStream inputStream0) throws IOException {
    }

    public static Struct parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Struct parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    public static Struct parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Struct parseFrom(CodedInputStream codedInputStream0) throws IOException {
    }

    public static Struct parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Struct parseFrom(InputStream inputStream0) throws IOException {
    }

    public static Struct parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Struct parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
        return (Struct)Struct.PARSER.parseFrom(byteBuffer0);
    }

    public static Struct parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Struct parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public static Struct parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Parser parser() {
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder toBuilder() {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder toBuilder() {
    }

    public Builder toBuilder() {
        return this == Struct.DEFAULT_INSTANCE ? new Builder(null) : new Builder(null).mergeFrom(this);
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
    }

    final class com.google.protobuf.Struct.1 extends AbstractParser {
        public Struct parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Parser
        public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }
    }

}

