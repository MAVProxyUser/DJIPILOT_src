package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public abstract class AbstractMessage extends AbstractMessageLite implements Message {
    public static abstract class Builder extends com.google.protobuf.AbstractMessageLite.Builder implements com.google.protobuf.Message.Builder {
        public Builder clear() {
            for(Object object0: this.getAllFields().entrySet()) {
                this.clearField(((FieldDescriptor)((Map.Entry)object0).getKey()));
            }
            return this;
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder clear() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder clear() {
            return this.clear();
        }

        public Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            throw new UnsupportedOperationException("clearOneof() is not implemented.");
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder clone() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder clone() {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public Object clone() throws CloneNotSupportedException {
        }

        void dispose() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public List findInitializationErrors() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder getFieldBuilder(FieldDescriptor descriptors$FieldDescriptor0) {
            throw new UnsupportedOperationException("getFieldBuilder() called on an unsupported message type.");
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public String getInitializationErrorString() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public FieldDescriptor getOneofFieldDescriptor(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder getRepeatedFieldBuilder(FieldDescriptor descriptors$FieldDescriptor0, int v) {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on an unsupported message type.");
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public boolean hasOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        protected Builder internalMergeFrom(AbstractMessageLite abstractMessageLite0) {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        protected com.google.protobuf.AbstractMessageLite.Builder internalMergeFrom(AbstractMessageLite abstractMessageLite0) {
        }

        void markClean() {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.Message$Builder
        public boolean mergeDelimitedFrom(InputStream inputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.Message$Builder
        public boolean mergeDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(ByteString byteString0) throws InvalidProtocolBufferException {
            return (Builder)super.mergeFrom(byteString0);
        }

        public Builder mergeFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return (Builder)super.mergeFrom(byteString0, extensionRegistryLite0);
        }

        public Builder mergeFrom(CodedInputStream codedInputStream0) throws IOException {
        }

        public Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            com.google.protobuf.UnknownFieldSet.Builder unknownFieldSet$Builder0 = codedInputStream0.shouldDiscardUnknownFields() ? null : UnknownFieldSet.newBuilder(this.getUnknownFields());
            do {
                int v = codedInputStream0.readTag();
                if(v == 0) {
                    break;
                }
                BuilderAdapter messageReflection$BuilderAdapter0 = new BuilderAdapter(this);
            }
            while(MessageReflection.mergeFieldFrom(codedInputStream0, unknownFieldSet$Builder0, extensionRegistryLite0, this.getDescriptorForType(), messageReflection$BuilderAdapter0, v));
            if(unknownFieldSet$Builder0 != null) {
                this.setUnknownFields(unknownFieldSet$Builder0.build());
            }
            return this;
        }

        public Builder mergeFrom(Message message0) {
        }

        Builder mergeFrom(Message message0, Map map0) {
        }

        public Builder mergeFrom(InputStream inputStream0) throws IOException {
        }

        public Builder mergeFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(byte[] arr_b) throws InvalidProtocolBufferException {
        }

        public Builder mergeFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
        }

        public Builder mergeFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public Builder mergeFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(ByteString byteString0) throws InvalidProtocolBufferException {
            return this.mergeFrom(byteString0);
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(InputStream inputStream0) throws IOException {
            return this.mergeFrom(inputStream0);
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(byte[] arr_b) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return this.mergeFrom(arr_b, v, v1, extensionRegistryLite0);
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder mergeFrom(ByteString byteString0) throws InvalidProtocolBufferException {
            return this.mergeFrom(byteString0);
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder mergeFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedInputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder mergeFrom(Message message0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder mergeFrom(InputStream inputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder mergeFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder mergeFrom(byte[] arr_b) throws InvalidProtocolBufferException {
            return this.mergeFrom(arr_b);
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder mergeFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder mergeFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder mergeFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(ByteString byteString0) throws InvalidProtocolBufferException {
            return this.mergeFrom(byteString0);
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return this.mergeFrom(byteString0, extensionRegistryLite0);
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedInputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(InputStream inputStream0) throws IOException {
            return this.mergeFrom(inputStream0);
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            return this.mergeFrom(inputStream0, extensionRegistryLite0);
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.AbstractMessageLite$Builder, com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return this.mergeFrom(arr_b, extensionRegistryLite0);
        }

        public Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        protected static UninitializedMessageException newUninitializedMessageException(Message message0) {
        }

        @Override
        public String toString() {
        }
    }

    public interface BuilderParent {
        void markDirty();
    }

    protected int memoizedSize;

    private static boolean compareBytes(Object object0, Object object1) {
    }

    static boolean compareFields(Map map0, Map map1) {
        if(map0.size() != map1.size()) {
            return false;
        }
        Iterator iterator0 = map0.keySet().iterator();
    label_3:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            FieldDescriptor descriptors$FieldDescriptor0 = (FieldDescriptor)object0;
            if(!map1.containsKey(descriptors$FieldDescriptor0)) {
                return false;
            }
            Object object1 = map0.get(descriptors$FieldDescriptor0);
            Object object2 = map1.get(descriptors$FieldDescriptor0);
            if(descriptors$FieldDescriptor0.getType() == Type.BYTES) {
                if(descriptors$FieldDescriptor0.isRepeated()) {
                    if(((List)object1).size() != ((List)object2).size()) {
                        return false;
                    }
                    int v = 0;
                    while(true) {
                        if(v >= ((List)object1).size()) {
                            continue label_3;
                        }
                        if(!AbstractMessage.compareBytes(((List)object1).get(v), ((List)object2).get(v))) {
                            return false;
                        }
                        ++v;
                    }
                }
                if(AbstractMessage.compareBytes(object1, object2)) {
                    continue;
                }
                return false;
            }
            if(descriptors$FieldDescriptor0.isMapField()) {
                if(AbstractMessage.compareMapField(object1, object2)) {
                    continue;
                }
                return false;
            }
            if(object1.equals(object2)) {
                continue;
            }
            return false;
        }
        return true;
    }

    private static boolean compareMapField(Object object0, Object object1) {
    }

    private static Map convertMapEntryListToMap(List list0) {
    }

    @Override  // com.google.protobuf.Message
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Message)) {
            return false;
        }
        return this.getDescriptorForType() != ((Message)object0).getDescriptorForType() ? false : (AbstractMessage.compareFields(this.getAllFields(), ((Message)object0).getAllFields())) && (this.getUnknownFields().equals(((Message)object0).getUnknownFields()));
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public List findInitializationErrors() {
        return MessageReflection.findMissingFields(this);
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public String getInitializationErrorString() {
        return MessageReflection.delimitWithCommas(this.findInitializationErrors());
    }

    @Override  // com.google.protobuf.AbstractMessageLite
    int getMemoizedSerializedSize() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public FieldDescriptor getOneofFieldDescriptor(OneofDescriptor descriptors$OneofDescriptor0) {
    }

    @Override  // com.google.protobuf.MessageLite
    public int getSerializedSize() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public boolean hasOneof(OneofDescriptor descriptors$OneofDescriptor0) {
    }

    @Deprecated
    protected static int hashBoolean(boolean z) {
        return z ? 0x4CF : 0x4D5;
    }

    @Override  // com.google.protobuf.Message
    public int hashCode() {
    }

    @Deprecated
    protected static int hashEnum(EnumLite internal$EnumLite0) {
        return internal$EnumLite0.getNumber();
    }

    protected static int hashEnumList(List list0) {
    }

    protected static int hashFields(int v, Map map0) {
    }

    @Deprecated
    protected static int hashLong(long v) {
        return (int)(v ^ v >>> 0x20);
    }

    private static int hashMapField(Object object0) {
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public boolean isInitialized() {
    }

    protected com.google.protobuf.Message.Builder newBuilderForType(BuilderParent abstractMessage$BuilderParent0) {
    }

    @Override  // com.google.protobuf.AbstractMessageLite
    UninitializedMessageException newUninitializedMessageException() {
    }

    @Override  // com.google.protobuf.AbstractMessageLite
    void setMemoizedSerializedSize(int v) {
    }

    private static ByteString toByteString(Object object0) {
    }

    @Override  // com.google.protobuf.Message
    public final String toString() {
        return TextFormat.printToString(this);
    }

    @Override  // com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
        MessageReflection.writeMessageTo(this, this.getAllFields(), codedOutputStream0, false);
    }
}

