package com.google.protobuf;

import java.io.IOException;

public class UnknownFieldSetSchema extends UnknownFieldSchema {
    private final boolean proto3;

    public UnknownFieldSetSchema(boolean z) {
        this.proto3 = z;
    }

    void addFixed32(Builder unknownFieldSet$Builder0, int v, int v1) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void addFixed32(Object object0, int v, int v1) {
    }

    void addFixed64(Builder unknownFieldSet$Builder0, int v, long v1) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void addFixed64(Object object0, int v, long v1) {
        this.addFixed64(((Builder)object0), v, v1);
    }

    void addGroup(Builder unknownFieldSet$Builder0, int v, UnknownFieldSet unknownFieldSet0) {
        unknownFieldSet$Builder0.mergeField(v, Field.newBuilder().addGroup(unknownFieldSet0).build());
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void addGroup(Object object0, int v, Object object1) {
    }

    void addLengthDelimited(Builder unknownFieldSet$Builder0, int v, ByteString byteString0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void addLengthDelimited(Object object0, int v, ByteString byteString0) {
    }

    void addVarint(Builder unknownFieldSet$Builder0, int v, long v1) {
        unknownFieldSet$Builder0.mergeField(v, Field.newBuilder().addVarint(v1).build());
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void addVarint(Object object0, int v, long v1) {
    }

    Builder getBuilderFromMessage(Object object0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    Object getBuilderFromMessage(Object object0) {
        return this.getBuilderFromMessage(object0);
    }

    UnknownFieldSet getFromMessage(Object object0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    Object getFromMessage(Object object0) {
        return this.getFromMessage(object0);
    }

    int getSerializedSize(UnknownFieldSet unknownFieldSet0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    int getSerializedSize(Object object0) {
    }

    int getSerializedSizeAsMessageSet(UnknownFieldSet unknownFieldSet0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    int getSerializedSizeAsMessageSet(Object object0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void makeImmutable(Object object0) {
    }

    UnknownFieldSet merge(UnknownFieldSet unknownFieldSet0, UnknownFieldSet unknownFieldSet1) {
        return unknownFieldSet0.toBuilder().mergeFrom(unknownFieldSet1).build();
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    Object merge(Object object0, Object object1) {
        return this.merge(((UnknownFieldSet)object0), ((UnknownFieldSet)object1));
    }

    Builder newBuilder() {
        return UnknownFieldSet.newBuilder();
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    Object newBuilder() {
    }

    void setBuilderToMessage(Object object0, Builder unknownFieldSet$Builder0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void setBuilderToMessage(Object object0, Object object1) {
    }

    void setToMessage(Object object0, UnknownFieldSet unknownFieldSet0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void setToMessage(Object object0, Object object1) {
        this.setToMessage(object0, ((UnknownFieldSet)object1));
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    boolean shouldDiscardUnknownFields(Reader reader0) {
        return reader0.shouldDiscardUnknownFields();
    }

    UnknownFieldSet toImmutable(Builder unknownFieldSet$Builder0) {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    Object toImmutable(Object object0) {
    }

    void writeAsMessageSetTo(UnknownFieldSet unknownFieldSet0, Writer writer0) throws IOException {
        unknownFieldSet0.writeAsMessageSetTo(writer0);
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void writeAsMessageSetTo(Object object0, Writer writer0) throws IOException {
    }

    void writeTo(UnknownFieldSet unknownFieldSet0, Writer writer0) throws IOException {
    }

    @Override  // com.google.protobuf.UnknownFieldSchema
    void writeTo(Object object0, Writer writer0) throws IOException {
        this.writeTo(((UnknownFieldSet)object0), writer0);
    }
}

