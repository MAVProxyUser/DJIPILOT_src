package com.google.protobuf;

import java.io.IOException;

final class MessageSetSchema implements Schema {
    private final MessageLite defaultInstance;
    private final ExtensionSchema extensionSchema;
    private final boolean hasExtensions;
    private final UnknownFieldSchema unknownFieldSchema;

    private MessageSetSchema(UnknownFieldSchema unknownFieldSchema0, ExtensionSchema extensionSchema0, MessageLite messageLite0) {
        this.unknownFieldSchema = unknownFieldSchema0;
        this.hasExtensions = extensionSchema0.hasExtensions(messageLite0);
        this.extensionSchema = extensionSchema0;
        this.defaultInstance = messageLite0;
    }

    @Override  // com.google.protobuf.Schema
    public boolean equals(Object object0, Object object1) {
    }

    @Override  // com.google.protobuf.Schema
    public int getSerializedSize(Object object0) {
    }

    private int getUnknownFieldsSerializedSize(UnknownFieldSchema unknownFieldSchema0, Object object0) {
    }

    @Override  // com.google.protobuf.Schema
    public int hashCode(Object object0) {
    }

    @Override  // com.google.protobuf.Schema
    public final boolean isInitialized(Object object0) {
    }

    @Override  // com.google.protobuf.Schema
    public void makeImmutable(Object object0) {
        this.unknownFieldSchema.makeImmutable(object0);
        this.extensionSchema.makeImmutable(object0);
    }

    @Override  // com.google.protobuf.Schema
    public void mergeFrom(Object object0, Reader reader0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    @Override  // com.google.protobuf.Schema
    public void mergeFrom(Object object0, Object object1) {
        SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, object0, object1);
        if(this.hasExtensions) {
            SchemaUtil.mergeExtensions(this.extensionSchema, object0, object1);
        }
    }

    @Override  // com.google.protobuf.Schema
    public void mergeFrom(Object object0, byte[] arr_b, int v, int v1, Registers arrayDecoders$Registers0) throws IOException {
    }

    private void mergeFromHelper(UnknownFieldSchema unknownFieldSchema0, ExtensionSchema extensionSchema0, Object object0, Reader reader0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    @Override  // com.google.protobuf.Schema
    public Object newInstance() {
        return this.defaultInstance.newBuilderForType().buildPartial();
    }

    static MessageSetSchema newSchema(UnknownFieldSchema unknownFieldSchema0, ExtensionSchema extensionSchema0, MessageLite messageLite0) {
    }

    private boolean parseMessageSetItemOrUnknownField(Reader reader0, ExtensionRegistryLite extensionRegistryLite0, ExtensionSchema extensionSchema0, FieldSet fieldSet0, UnknownFieldSchema unknownFieldSchema0, Object object0) throws IOException {
    }

    @Override  // com.google.protobuf.Schema
    public void writeTo(Object object0, Writer writer0) throws IOException {
    }

    private void writeUnknownFieldsHelper(UnknownFieldSchema unknownFieldSchema0, Object object0, Writer writer0) throws IOException {
    }
}

