package com.google.protobuf;

import java.io.IOException;

class UnknownFieldSetLiteSchema extends UnknownFieldSchema {
    void addFixed32(UnknownFieldSetLite unknownFieldSetLite0, int v, int v1) {
        unknownFieldSetLite0.storeField(WireFormat.makeTag(v, 5), Integer.valueOf(v1));
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void addFixed32(Object object0, int v, int v1) {
    }

    void addFixed64(UnknownFieldSetLite unknownFieldSetLite0, int v, long v1) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void addFixed64(Object object0, int v, long v1) {
    }

    void addGroup(UnknownFieldSetLite unknownFieldSetLite0, int v, UnknownFieldSetLite unknownFieldSetLite1) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void addGroup(Object object0, int v, Object object1) {
        this.addGroup(((UnknownFieldSetLite)object0), v, ((UnknownFieldSetLite)object1));
    }

    void addLengthDelimited(UnknownFieldSetLite unknownFieldSetLite0, int v, ByteString byteString0) {
        unknownFieldSetLite0.storeField(WireFormat.makeTag(v, 2), byteString0);
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void addLengthDelimited(Object object0, int v, ByteString byteString0) {
    }

    void addVarint(UnknownFieldSetLite unknownFieldSetLite0, int v, long v1) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void addVarint(Object object0, int v, long v1) {
    }

    UnknownFieldSetLite getBuilderFromMessage(Object object0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    Object getBuilderFromMessage(Object object0) {
    }

    UnknownFieldSetLite getFromMessage(Object object0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    Object getFromMessage(Object object0) {
        return this.getFromMessage(object0);
    }

    int getSerializedSize(UnknownFieldSetLite unknownFieldSetLite0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    int getSerializedSize(Object object0) {
    }

    int getSerializedSizeAsMessageSet(UnknownFieldSetLite unknownFieldSetLite0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    int getSerializedSizeAsMessageSet(Object object0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void makeImmutable(Object object0) {
    }

    UnknownFieldSetLite merge(UnknownFieldSetLite unknownFieldSetLite0, UnknownFieldSetLite unknownFieldSetLite1) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    Object merge(Object object0, Object object1) {
    }

    UnknownFieldSetLite newBuilder() {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    Object newBuilder() {
    }

    void setBuilderToMessage(Object object0, UnknownFieldSetLite unknownFieldSetLite0) {
        this.setToMessage(object0, unknownFieldSetLite0);
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void setBuilderToMessage(Object object0, Object object1) {
    }

    void setToMessage(Object object0, UnknownFieldSetLite unknownFieldSetLite0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void setToMessage(Object object0, Object object1) {
        this.setToMessage(object0, ((UnknownFieldSetLite)object1));
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    boolean shouldDiscardUnknownFields(Reader reader0) {
    }

    UnknownFieldSetLite toImmutable(UnknownFieldSetLite unknownFieldSetLite0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    Object toImmutable(Object object0) {
    }

    void writeAsMessageSetTo(UnknownFieldSetLite unknownFieldSetLite0, Writer writer0) throws IOException {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void writeAsMessageSetTo(Object object0, Writer writer0) throws IOException {
    }

    void writeTo(UnknownFieldSetLite unknownFieldSetLite0, Writer writer0) throws IOException {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void writeTo(Object object0, Writer writer0) throws IOException {
    }
}

