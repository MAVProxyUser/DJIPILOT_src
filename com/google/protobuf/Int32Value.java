package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Int32Value extends GeneratedMessageV3 implements Int32ValueOrBuilder {
    public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements Int32ValueOrBuilder {
        private int value_;

        private Builder() {
        }

        private Builder(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.Int32Value.1 int32Value$10) {
        }

        Builder(com.google.protobuf.Int32Value.1 int32Value$10) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.addRepeatedField(descriptors$FieldDescriptor0, object0);
        }

        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Int32Value build() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message build() {
            return this.build();
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
            return this.build();
        }

        public Int32Value buildPartial() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message buildPartial() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite buildPartial() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clear() {
            return this.clear();
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clear() {
        }

        public Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.MessageLite.Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            return (Builder)super.clearOneof(descriptors$OneofDescriptor0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clearValue() {
            this.value_ = 0;
            this.onChanged();
            return this;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessageLite.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clone() {
        }

        public Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.MessageLite.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public Object clone() throws CloneNotSupportedException {
        }

        public Int32Value getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        public static final Descriptor getDescriptor() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
        public Descriptor getDescriptorForType() {
        }

        @Override  // com.google.protobuf.Int32ValueOrBuilder
        public int getValue() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        protected FieldAccessorTable internalGetFieldAccessorTable() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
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
            return this.mergeFrom(codedInputStream0, extensionRegistryLite0);
        }

        public Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(Int32Value int32Value0) {
            if(int32Value0 == Int32Value.getDefaultInstance()) {
                return this;
            }
            if(int32Value0.getValue() != 0) {
                this.setValue(int32Value0.getValue());
            }
            this.mergeUnknownFields(int32Value0.unknownFields);
            this.onChanged();
            return this;
        }

        public Builder mergeFrom(Message message0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder mergeFrom(Message message0) {
            return this.mergeFrom(message0);
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return (Builder)super.setField(descriptors$FieldDescriptor0, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder setValue(int v) {
        }
    }

    private static final Int32Value DEFAULT_INSTANCE;
    private static final Parser PARSER;
    public static final int VALUE_FIELD_NUMBER;
    private byte memoizedIsInitialized;
    private static final long serialVersionUID;
    private int value_;

    static {
    }

    private Int32Value() {
    }

    private Int32Value(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    Int32Value(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.Int32Value.1 int32Value$10) throws InvalidProtocolBufferException {
        this(codedInputStream0, extensionRegistryLite0);
    }

    private Int32Value(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
    }

    Int32Value(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.Int32Value.1 int32Value$10) {
    }

    static int access$302(Int32Value int32Value0, int v) {
    }

    static Parser access$400() {
        return Int32Value.PARSER;
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Int32Value)) {
            return super.equals(object0);
        }
        return this.getValue() != ((Int32Value)object0).getValue() ? false : this.unknownFields.equals(((Int32Value)object0).unknownFields);
    }

    public static Int32Value getDefaultInstance() {
    }

    public Int32Value getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Message getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public MessageLite getDefaultInstanceForType() {
    }

    public static final Descriptor getDescriptor() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public Parser getParserForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public int getSerializedSize() {
        int v = this.memoizedSize;
        if(v != -1) {
            return v;
        }
        int v1 = 0;
        int v2 = this.value_;
        if(v2 != 0) {
            v1 = CodedOutputStream.computeInt32Size(1, v2);
        }
        int v3 = v1 + this.unknownFields.getSerializedSize();
        this.memoizedSize = v3;
        return v3;
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
    }

    @Override  // com.google.protobuf.Int32ValueOrBuilder
    public int getValue() {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public int hashCode() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected FieldAccessorTable internalGetFieldAccessorTable() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
    }

    public static Builder newBuilder() {
    }

    public static Builder newBuilder(Int32Value int32Value0) {
    }

    public Builder newBuilderForType() {
    }

    protected Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
        return new Builder(generatedMessageV3$BuilderParent0, null);
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder newBuilderForType() {
        return this.newBuilderForType();
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected com.google.protobuf.Message.Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder newBuilderForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
    }

    public static Int32Value of(int v) {
    }

    public static Int32Value parseDelimitedFrom(InputStream inputStream0) throws IOException {
    }

    public static Int32Value parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        return (Int32Value)GeneratedMessageV3.parseDelimitedWithIOException(Int32Value.PARSER, inputStream0, extensionRegistryLite0);
    }

    public static Int32Value parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
        return (Int32Value)Int32Value.PARSER.parseFrom(byteString0);
    }

    public static Int32Value parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        return (Int32Value)Int32Value.PARSER.parseFrom(byteString0, extensionRegistryLite0);
    }

    public static Int32Value parseFrom(CodedInputStream codedInputStream0) throws IOException {
    }

    public static Int32Value parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Int32Value parseFrom(InputStream inputStream0) throws IOException {
    }

    public static Int32Value parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Int32Value parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
        return (Int32Value)Int32Value.PARSER.parseFrom(byteBuffer0);
    }

    public static Int32Value parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Int32Value parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public static Int32Value parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Parser parser() {
    }

    public Builder toBuilder() {
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder toBuilder() {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder toBuilder() {
        return this.toBuilder();
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
    }

    final class com.google.protobuf.Int32Value.1 extends AbstractParser {
        public Int32Value parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Parser
        public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }
    }

}

