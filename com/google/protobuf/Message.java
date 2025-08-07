package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;

public interface Message extends MessageLite, MessageOrBuilder {
    public interface Builder extends com.google.protobuf.MessageLite.Builder, MessageOrBuilder {
        Builder addRepeatedField(FieldDescriptor arg1, Object arg2);

        Message build();

        Message buildPartial();

        Builder clear();

        Builder clearField(FieldDescriptor arg1);

        Builder clearOneof(OneofDescriptor arg1);

        Builder clone();

        @Override  // com.google.protobuf.MessageOrBuilder
        Descriptor getDescriptorForType();

        Builder getFieldBuilder(FieldDescriptor arg1);

        Builder getRepeatedFieldBuilder(FieldDescriptor arg1, int arg2);

        @Override  // com.google.protobuf.MessageLite$Builder
        boolean mergeDelimitedFrom(InputStream arg1) throws IOException;

        @Override  // com.google.protobuf.MessageLite$Builder
        boolean mergeDelimitedFrom(InputStream arg1, ExtensionRegistryLite arg2) throws IOException;

        Builder mergeFrom(ByteString arg1) throws InvalidProtocolBufferException;

        Builder mergeFrom(ByteString arg1, ExtensionRegistryLite arg2) throws InvalidProtocolBufferException;

        Builder mergeFrom(CodedInputStream arg1) throws IOException;

        Builder mergeFrom(CodedInputStream arg1, ExtensionRegistryLite arg2) throws IOException;

        Builder mergeFrom(Message arg1);

        Builder mergeFrom(InputStream arg1) throws IOException;

        Builder mergeFrom(InputStream arg1, ExtensionRegistryLite arg2) throws IOException;

        Builder mergeFrom(byte[] arg1) throws InvalidProtocolBufferException;

        Builder mergeFrom(byte[] arg1, int arg2, int arg3) throws InvalidProtocolBufferException;

        Builder mergeFrom(byte[] arg1, int arg2, int arg3, ExtensionRegistryLite arg4) throws InvalidProtocolBufferException;

        Builder mergeFrom(byte[] arg1, ExtensionRegistryLite arg2) throws InvalidProtocolBufferException;

        Builder mergeUnknownFields(UnknownFieldSet arg1);

        Builder newBuilderForField(FieldDescriptor arg1);

        Builder setField(FieldDescriptor arg1, Object arg2);

        Builder setRepeatedField(FieldDescriptor arg1, int arg2, Object arg3);

        Builder setUnknownFields(UnknownFieldSet arg1);
    }

    @Override
    boolean equals(Object arg1);

    @Override  // com.google.protobuf.MessageLite
    Parser getParserForType();

    @Override
    int hashCode();

    Builder newBuilderForType();

    Builder toBuilder();

    @Override
    String toString();
}

