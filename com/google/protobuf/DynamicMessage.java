package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

public final class DynamicMessage extends AbstractMessage {
    public static final class Builder extends com.google.protobuf.AbstractMessage.Builder {
        private FieldSet fields;
        private final FieldDescriptor[] oneofCases;
        private final Descriptor type;
        private UnknownFieldSet unknownFields;

        private Builder(Descriptor descriptors$Descriptor0) {
        }

        Builder(Descriptor descriptors$Descriptor0, com.google.protobuf.DynamicMessage.1 dynamicMessage$10) {
        }

        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            this.verifyContainingType(descriptors$FieldDescriptor0);
            this.ensureIsMutable();
            this.fields.addRepeatedField(descriptors$FieldDescriptor0, object0);
            return this;
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.addRepeatedField(descriptors$FieldDescriptor0, object0);
        }

        public DynamicMessage build() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message build() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
        }

        private DynamicMessage buildParsed() throws InvalidProtocolBufferException {
        }

        public DynamicMessage buildPartial() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message buildPartial() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite buildPartial() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder clear() {
        }

        public Builder clear() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder clear() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.MessageLite.Builder clear() {
        }

        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            this.verifyContainingType(descriptors$FieldDescriptor0);
            this.ensureIsMutable();
            OneofDescriptor descriptors$OneofDescriptor0 = descriptors$FieldDescriptor0.getContainingOneof();
            if(descriptors$OneofDescriptor0 != null) {
                int v = descriptors$OneofDescriptor0.getIndex();
                FieldDescriptor[] arr_descriptors$FieldDescriptor = this.oneofCases;
                if(arr_descriptors$FieldDescriptor[v] == descriptors$FieldDescriptor0) {
                    arr_descriptors$FieldDescriptor[v] = null;
                }
            }
            this.fields.clearField(descriptors$FieldDescriptor0);
            return this;
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            this.verifyOneofContainingType(descriptors$OneofDescriptor0);
            FieldDescriptor descriptors$FieldDescriptor0 = this.oneofCases[descriptors$OneofDescriptor0.getIndex()];
            if(descriptors$FieldDescriptor0 != null) {
                this.clearField(descriptors$FieldDescriptor0);
            }
            return this;
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessageLite.Builder clone() {
        }

        public Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.MessageLite.Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public Object clone() throws CloneNotSupportedException {
        }

        private void ensureEnumValueDescriptor(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        private void ensureIsMutable() {
        }

        private void ensureSingularEnumValueDescriptor(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Map getAllFields() {
        }

        public DynamicMessage getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Descriptor getDescriptorForType() {
            return this.type;
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Object getField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder getFieldBuilder(FieldDescriptor descriptors$FieldDescriptor0) {
            throw new UnsupportedOperationException("getFieldBuilder() called on a dynamic message type.");
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public FieldDescriptor getOneofFieldDescriptor(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Object getRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder getRepeatedFieldBuilder(FieldDescriptor descriptors$FieldDescriptor0, int v) {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(FieldDescriptor descriptors$FieldDescriptor0) {
            this.verifyContainingType(descriptors$FieldDescriptor0);
            return this.fields.getRepeatedFieldCount(descriptors$FieldDescriptor0);
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public UnknownFieldSet getUnknownFields() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public boolean hasOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message0) {
        }

        public Builder mergeFrom(Message message0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder mergeFrom(Message message0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder newBuilderForField(FieldDescriptor descriptors$FieldDescriptor0) {
            this.verifyContainingType(descriptors$FieldDescriptor0);
            if(descriptors$FieldDescriptor0.getJavaType() == JavaType.MESSAGE) {
                return new Builder(descriptors$FieldDescriptor0.getMessageType());
            }
            throw new IllegalArgumentException("newBuilderForField is only valid for fields with message type.");
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder newBuilderForField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        private void populateMapEntry() {
            for(Object object0: this.type.getFields()) {
                FieldDescriptor descriptors$FieldDescriptor0 = (FieldDescriptor)object0;
                if(descriptors$FieldDescriptor0.getJavaType() == JavaType.MESSAGE) {
                    this.fields.setField(descriptors$FieldDescriptor0, DynamicMessage.getDefaultInstance(descriptors$FieldDescriptor0.getMessageType()));
                    continue;
                }
                this.fields.setField(descriptors$FieldDescriptor0, descriptors$FieldDescriptor0.getDefaultValue());
            }
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            this.verifyContainingType(descriptors$FieldDescriptor0);
            this.ensureIsMutable();
            this.fields.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
            return this;
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        private void verifyContainingType(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        private void verifyOneofContainingType(OneofDescriptor descriptors$OneofDescriptor0) {
        }
    }

    private final FieldSet fields;
    private int memoizedSize;
    private final FieldDescriptor[] oneofCases;
    private final Descriptor type;
    private final UnknownFieldSet unknownFields;

    DynamicMessage(Descriptor descriptors$Descriptor0, FieldSet fieldSet0, FieldDescriptor[] arr_descriptors$FieldDescriptor, UnknownFieldSet unknownFieldSet0) {
    }

    static Descriptor access$200(DynamicMessage dynamicMessage0) {
    }

    static FieldSet access$300(DynamicMessage dynamicMessage0) {
    }

    static UnknownFieldSet access$400(DynamicMessage dynamicMessage0) {
        return dynamicMessage0.unknownFields;
    }

    static FieldDescriptor[] access$500(DynamicMessage dynamicMessage0) {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Map getAllFields() {
    }

    public static DynamicMessage getDefaultInstance(Descriptor descriptors$Descriptor0) {
    }

    public DynamicMessage getDefaultInstanceForType() {
        return DynamicMessage.getDefaultInstance(this.type);
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Message getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public MessageLite getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Descriptor getDescriptorForType() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Object getField(FieldDescriptor descriptors$FieldDescriptor0) {
        this.verifyContainingType(descriptors$FieldDescriptor0);
        Object object0 = this.fields.getField(descriptors$FieldDescriptor0);
        if(object0 == null) {
            if(descriptors$FieldDescriptor0.isRepeated()) {
                return Collections.emptyList();
            }
            return descriptors$FieldDescriptor0.getJavaType() == JavaType.MESSAGE ? DynamicMessage.getDefaultInstance(descriptors$FieldDescriptor0.getMessageType()) : descriptors$FieldDescriptor0.getDefaultValue();
        }
        return object0;
    }

    @Override  // com.google.protobuf.AbstractMessage
    public FieldDescriptor getOneofFieldDescriptor(OneofDescriptor descriptors$OneofDescriptor0) {
    }

    @Override  // com.google.protobuf.Message, com.google.protobuf.MessageLite
    public Parser getParserForType() {

        class com.google.protobuf.DynamicMessage.1 extends AbstractParser {
            com.google.protobuf.DynamicMessage.1(DynamicMessage dynamicMessage0) {
            }

            public DynamicMessage parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            }

            @Override  // com.google.protobuf.Parser
            public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            }
        }

    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Object getRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v) {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public int getRepeatedFieldCount(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public int getSerializedSize() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
        this.verifyContainingType(descriptors$FieldDescriptor0);
        return this.fields.hasField(descriptors$FieldDescriptor0);
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean hasOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        this.verifyOneofContainingType(descriptors$OneofDescriptor0);
        return this.oneofCases[descriptors$OneofDescriptor0.getIndex()] != null;
    }

    static boolean isInitialized(Descriptor descriptors$Descriptor0, FieldSet fieldSet0) {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean isInitialized() {
        return DynamicMessage.isInitialized(this.type, this.fields);
    }

    public static Builder newBuilder(Descriptor descriptors$Descriptor0) {
    }

    public static Builder newBuilder(Message message0) {
    }

    public Builder newBuilderForType() {
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder newBuilderForType() {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder newBuilderForType() {
    }

    public static DynamicMessage parseFrom(Descriptor descriptors$Descriptor0, ByteString byteString0) throws InvalidProtocolBufferException {
        return ((Builder)DynamicMessage.newBuilder(descriptors$Descriptor0).mergeFrom(byteString0)).buildParsed();
    }

    public static DynamicMessage parseFrom(Descriptor descriptors$Descriptor0, ByteString byteString0, ExtensionRegistry extensionRegistry0) throws InvalidProtocolBufferException {
    }

    public static DynamicMessage parseFrom(Descriptor descriptors$Descriptor0, CodedInputStream codedInputStream0) throws IOException {
    }

    public static DynamicMessage parseFrom(Descriptor descriptors$Descriptor0, CodedInputStream codedInputStream0, ExtensionRegistry extensionRegistry0) throws IOException {
    }

    public static DynamicMessage parseFrom(Descriptor descriptors$Descriptor0, InputStream inputStream0) throws IOException {
    }

    public static DynamicMessage parseFrom(Descriptor descriptors$Descriptor0, InputStream inputStream0, ExtensionRegistry extensionRegistry0) throws IOException {
    }

    public static DynamicMessage parseFrom(Descriptor descriptors$Descriptor0, byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public static DynamicMessage parseFrom(Descriptor descriptors$Descriptor0, byte[] arr_b, ExtensionRegistry extensionRegistry0) throws InvalidProtocolBufferException {
        return ((Builder)DynamicMessage.newBuilder(descriptors$Descriptor0).mergeFrom(arr_b, extensionRegistry0)).buildParsed();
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

    private void verifyContainingType(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    private void verifyOneofContainingType(OneofDescriptor descriptors$OneofDescriptor0) {
        if(descriptors$OneofDescriptor0.getContainingType() == this.type) {
            return;
        }
        throw new IllegalArgumentException("OneofDescriptor does not match message type.");
    }

    @Override  // com.google.protobuf.AbstractMessage
    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
        if(this.type.getOptions().getMessageSetWireFormat()) {
            this.fields.writeMessageSetTo(codedOutputStream0);
            this.unknownFields.writeAsMessageSetTo(codedOutputStream0);
            return;
        }
        this.fields.writeTo(codedOutputStream0);
        this.unknownFields.writeTo(codedOutputStream0);
    }
}

