package com.google.protobuf;

import java.io.IOException;
import java.util.Map;

public final class MapEntry extends AbstractMessage {
    public static class Builder extends com.google.protobuf.AbstractMessage.Builder {
        private boolean hasKey;
        private boolean hasValue;
        private Object key;
        private final Metadata metadata;
        private Object value;

        private Builder(Metadata mapEntry$Metadata0) {
        }

        Builder(Metadata mapEntry$Metadata0, com.google.protobuf.MapEntry.1 mapEntry$10) {
        }

        private Builder(Metadata mapEntry$Metadata0, Object object0, Object object1, boolean z, boolean z1) {
        }

        Builder(Metadata mapEntry$Metadata0, Object object0, Object object1, boolean z, boolean z1, com.google.protobuf.MapEntry.1 mapEntry$10) {
        }

        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public MapEntry build() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message build() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
        }

        public MapEntry buildPartial() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message buildPartial() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite buildPartial() {
        }

        private void checkFieldDescriptor(FieldDescriptor descriptors$FieldDescriptor0) {
            if(descriptors$FieldDescriptor0.getContainingType() == this.metadata.descriptor) {
                return;
            }
            throw new RuntimeException("Wrong FieldDescriptor \"" + descriptors$FieldDescriptor0.getFullName() + "\" used in message \"" + this.metadata.descriptor.getFullName());
        }

        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public Builder clearKey() {
        }

        public Builder clearValue() {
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

        @Override  // com.google.protobuf.MessageOrBuilder
        public Map getAllFields() {
        }

        public MapEntry getDefaultInstanceForType() {
            return new MapEntry(this.metadata, this.metadata.defaultKey, this.metadata.defaultValue, null);
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Descriptor getDescriptorForType() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Object getField(FieldDescriptor descriptors$FieldDescriptor0) {
            this.checkFieldDescriptor(descriptors$FieldDescriptor0);
            Object object0 = descriptors$FieldDescriptor0.getNumber() == 1 ? this.getKey() : this.getValue();
            return descriptors$FieldDescriptor0.getType() == Type.ENUM ? descriptors$FieldDescriptor0.getEnumType().findValueByNumberCreatingIfUnknown(((Integer)object0).intValue()) : object0;
        }

        public Object getKey() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Object getRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v) {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public UnknownFieldSet getUnknownFields() {
        }

        public Object getValue() {
            return this.value;
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
            return MapEntry.access$600(this.metadata, this.value);
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder newBuilderForField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder setKey(Object object0) {
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder setValue(Object object0) {
        }
    }

    static final class Metadata extends com.google.protobuf.MapEntryLite.Metadata {
        public final Descriptor descriptor;
        public final Parser parser;

        public Metadata(Descriptor descriptors$Descriptor0, MapEntry mapEntry0, FieldType wireFormat$FieldType0, FieldType wireFormat$FieldType1) {

            class com.google.protobuf.MapEntry.Metadata.1 extends AbstractParser {
                com.google.protobuf.MapEntry.Metadata.1() {
                    Metadata.this = mapEntry$Metadata0;
                }

                public MapEntry parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
                }

                @Override  // com.google.protobuf.Parser
                public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
                }
            }

        }
    }

    private volatile int cachedSerializedSize;
    private final Object key;
    private final Metadata metadata;
    private final Object value;

    private MapEntry(Descriptor descriptors$Descriptor0, FieldType wireFormat$FieldType0, Object object0, FieldType wireFormat$FieldType1, Object object1) {
    }

    private MapEntry(Metadata mapEntry$Metadata0, CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    MapEntry(Metadata mapEntry$Metadata0, CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.MapEntry.1 mapEntry$10) throws InvalidProtocolBufferException {
    }

    private MapEntry(Metadata mapEntry$Metadata0, Object object0, Object object1) {
    }

    MapEntry(Metadata mapEntry$Metadata0, Object object0, Object object1, com.google.protobuf.MapEntry.1 mapEntry$10) {
    }

    static Object access$000(MapEntry mapEntry0) {
        return mapEntry0.key;
    }

    static Object access$100(MapEntry mapEntry0) {
    }

    static boolean access$600(Metadata mapEntry$Metadata0, Object object0) {
    }

    private void checkFieldDescriptor(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Map getAllFields() {
    }

    public MapEntry getDefaultInstanceForType() {
        return new MapEntry(this.metadata, this.metadata.defaultKey, this.metadata.defaultValue);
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
    }

    public Object getKey() {
    }

    final Metadata getMetadata() {
    }

    @Override  // com.google.protobuf.Message, com.google.protobuf.MessageLite
    public Parser getParserForType() {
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
    }

    public Object getValue() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public boolean hasField(FieldDescriptor descriptors$FieldDescriptor0) {
    }

    private static boolean isInitialized(Metadata mapEntry$Metadata0, Object object0) {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean isInitialized() {
    }

    public Builder newBuilderForType() {
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder newBuilderForType() {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder newBuilderForType() {
    }

    public static MapEntry newDefaultInstance(Descriptor descriptors$Descriptor0, FieldType wireFormat$FieldType0, Object object0, FieldType wireFormat$FieldType1, Object object1) {
    }

    public Builder toBuilder() {
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder toBuilder() {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder toBuilder() {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
    }

    class com.google.protobuf.MapEntry.1 {
    }

}

