package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Any extends GeneratedMessageV3 implements AnyOrBuilder {
    public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements AnyOrBuilder {
        private Object typeUrl_;
        private ByteString value_;

        private Builder() {
        }

        Builder(com.google.protobuf.Any.1 any$10) {
        }

        private Builder(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.Any.1 any$10) {
            this(generatedMessageV3$BuilderParent0);
        }

        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return (Builder)super.addRepeatedField(descriptors$FieldDescriptor0, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Any build() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message build() {
            return this.build();
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
        }

        public Any buildPartial() {
            Any any0 = new Any(this, null);
            any0.typeUrl_ = this.typeUrl_;
            any0.value_ = this.value_;
            this.onBuilt();
            return any0;
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message buildPartial() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite buildPartial() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clear() {
        }

        public Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.MessageLite.Builder clear() {
        }

        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            return this.clearField(descriptors$FieldDescriptor0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            return this.clearOneof(descriptors$OneofDescriptor0);
        }

        public Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            return (Builder)super.clearOneof(descriptors$OneofDescriptor0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clearTypeUrl() {
            this.typeUrl_ = Any.getDefaultInstance().getTypeUrl();
            this.onChanged();
            return this;
        }

        public Builder clearValue() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clone() {
            return this.clone();
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessageLite.Builder clone() {
        }

        public Builder clone() {
            return (Builder)super.clone();
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.MessageLite.Builder clone() {
            return this.clone();
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public Object clone() throws CloneNotSupportedException {
        }

        public Any getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
            return this.getDefaultInstanceForType();
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
            return this.getDefaultInstanceForType();
        }

        public static final Descriptor getDescriptor() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
        public Descriptor getDescriptorForType() {
        }

        @Override  // com.google.protobuf.AnyOrBuilder
        public String getTypeUrl() {
        }

        @Override  // com.google.protobuf.AnyOrBuilder
        public ByteString getTypeUrlBytes() {
            Object object0 = this.typeUrl_;
            if((object0 instanceof String)) {
                ByteString byteString0 = ByteString.copyFromUtf8(((String)object0));
                this.typeUrl_ = byteString0;
                return byteString0;
            }
            return (ByteString)object0;
        }

        @Override  // com.google.protobuf.AnyOrBuilder
        public ByteString getValue() {
            return this.value_;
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

        public Builder mergeFrom(Any any0) {
            if(any0 == Any.getDefaultInstance()) {
                return this;
            }
            if(any0.getValue() != ByteString.EMPTY) {
                this.setValue(any0.getValue());
            }
            this.mergeUnknownFields(any0.unknownFields);
            this.onChanged();
            return this;
        }

        public Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(Message message0) {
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

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            return this.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public Builder setTypeUrl(String s) {
            if(s != null) {
                this.typeUrl_ = s;
                this.onChanged();
                return this;
            }
            throw new NullPointerException();
        }

        public Builder setTypeUrlBytes(ByteString byteString0) {
        }

        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.setUnknownFields(unknownFieldSet0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder setValue(ByteString byteString0) {
        }
    }

    private static final Any DEFAULT_INSTANCE;
    private static final Parser PARSER;
    public static final int TYPE_URL_FIELD_NUMBER;
    public static final int VALUE_FIELD_NUMBER;
    private volatile Message cachedUnpackValue;
    private byte memoizedIsInitialized;
    private static final long serialVersionUID;
    private volatile Object typeUrl_;
    private ByteString value_;

    static {
    }

    private Any() {
    }

    private Any(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    Any(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.Any.1 any$10) throws InvalidProtocolBufferException {
        this(codedInputStream0, extensionRegistryLite0);
    }

    private Any(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
    }

    Any(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.Any.1 any$10) {
        this(generatedMessageV3$Builder0);
    }

    static Object access$300(Any any0) {
    }

    static Parser access$500() {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean equals(Object object0) {
    }

    public static Any getDefaultInstance() {
    }

    public Any getDefaultInstanceForType() {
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
    }

    private static String getTypeNameFromTypeUrl(String s) {
    }

    private static String getTypeUrl(String s, Descriptor descriptors$Descriptor0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override  // com.google.protobuf.AnyOrBuilder
    public String getTypeUrl() {
    }

    @Override  // com.google.protobuf.AnyOrBuilder
    public ByteString getTypeUrlBytes() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
    }

    @Override  // com.google.protobuf.AnyOrBuilder
    public ByteString getValue() {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public int hashCode() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected FieldAccessorTable internalGetFieldAccessorTable() {
    }

    public boolean is(Class class0) {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        int v = this.memoizedIsInitialized;
        if(v == 1) {
            return true;
        }
        if(v == 0) {
            return false;
        }
        this.memoizedIsInitialized = 1;
        return true;
    }

    public static Builder newBuilder() {
    }

    public static Builder newBuilder(Any any0) {
    }

    public Builder newBuilderForType() {
    }

    protected Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder newBuilderForType() {
        return this.newBuilderForType();
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected com.google.protobuf.Message.Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
        return this.newBuilderForType(generatedMessageV3$BuilderParent0);
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder newBuilderForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
    }

    public static Any pack(Message message0) {
        return Any.newBuilder().setTypeUrl(Any.getTypeUrl("type.googleapis.com", message0.getDescriptorForType())).setValue(message0.toByteString()).build();
    }

    public static Any pack(Message message0, String s) {
    }

    public static Any parseDelimitedFrom(InputStream inputStream0) throws IOException {
    }

    public static Any parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Any parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    public static Any parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Any parseFrom(CodedInputStream codedInputStream0) throws IOException {
    }

    public static Any parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Any parseFrom(InputStream inputStream0) throws IOException {
    }

    public static Any parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        return (Any)GeneratedMessageV3.parseWithIOException(Any.PARSER, inputStream0, extensionRegistryLite0);
    }

    public static Any parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
    }

    public static Any parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        return (Any)Any.PARSER.parseFrom(byteBuffer0, extensionRegistryLite0);
    }

    public static Any parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public static Any parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Parser parser() {
    }

    public Builder toBuilder() {
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder toBuilder() {
        return this.toBuilder();
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder toBuilder() {
    }

    public Message unpack(Class class0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
    }

    final class com.google.protobuf.Any.1 extends AbstractParser {
        public Any parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Parser
        public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }
    }

}

