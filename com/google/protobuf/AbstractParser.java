package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

public abstract class AbstractParser implements Parser {
    private static final ExtensionRegistryLite EMPTY_REGISTRY;

    static {
    }

    private MessageLite checkMessageInitialized(MessageLite messageLite0) throws InvalidProtocolBufferException {
    }

    private UninitializedMessageException newUninitializedMessageException(MessageLite messageLite0) {
    }

    public MessageLite parseDelimitedFrom(InputStream inputStream0) throws InvalidProtocolBufferException {
        return this.parseDelimitedFrom(inputStream0, AbstractParser.EMPTY_REGISTRY);
    }

    public MessageLite parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parseDelimitedFrom(InputStream inputStream0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public MessageLite parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
        return this.parseFrom(byteString0, AbstractParser.EMPTY_REGISTRY);
    }

    public MessageLite parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public MessageLite parseFrom(CodedInputStream codedInputStream0) throws InvalidProtocolBufferException {
    }

    public MessageLite parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public MessageLite parseFrom(InputStream inputStream0) throws InvalidProtocolBufferException {
    }

    public MessageLite parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public MessageLite parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
        return this.parseFrom(byteBuffer0, AbstractParser.EMPTY_REGISTRY);
    }

    public MessageLite parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public MessageLite parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public MessageLite parseFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
    }

    public MessageLite parseFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public MessageLite parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        return this.parseFrom(arr_b, 0, arr_b.length, extensionRegistryLite0);
    }

    @Override  // com.google.protobuf.Parser
    public Object parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        return this.parseFrom(byteString0, extensionRegistryLite0);
    }

    @Override  // com.google.protobuf.Parser
    public Object parseFrom(CodedInputStream codedInputStream0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parseFrom(InputStream inputStream0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parseFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parseFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public MessageLite parsePartialDelimitedFrom(InputStream inputStream0) throws InvalidProtocolBufferException {
        return this.parsePartialDelimitedFrom(inputStream0, AbstractParser.EMPTY_REGISTRY);
    }

    public MessageLite parsePartialDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parsePartialDelimitedFrom(InputStream inputStream0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parsePartialDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        return this.parsePartialDelimitedFrom(inputStream0, extensionRegistryLite0);
    }

    public MessageLite parsePartialFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    public MessageLite parsePartialFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public MessageLite parsePartialFrom(CodedInputStream codedInputStream0) throws InvalidProtocolBufferException {
    }

    public MessageLite parsePartialFrom(InputStream inputStream0) throws InvalidProtocolBufferException {
    }

    public MessageLite parsePartialFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public MessageLite parsePartialFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public MessageLite parsePartialFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
        return this.parsePartialFrom(arr_b, v, v1, AbstractParser.EMPTY_REGISTRY);
    }

    public MessageLite parsePartialFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public MessageLite parsePartialFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parsePartialFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parsePartialFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parsePartialFrom(CodedInputStream codedInputStream0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parsePartialFrom(InputStream inputStream0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parsePartialFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parsePartialFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parsePartialFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parsePartialFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    @Override  // com.google.protobuf.Parser
    public Object parsePartialFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }
}

