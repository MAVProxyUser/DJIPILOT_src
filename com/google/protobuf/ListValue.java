package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ListValue extends GeneratedMessageV3 implements ListValueOrBuilder {
    public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements ListValueOrBuilder {
        private int bitField0_;
        private RepeatedFieldBuilderV3 valuesBuilder_;
        private List values_;

        private Builder() {
        }

        private Builder(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.ListValue.1 listValue$10) {
        }

        Builder(com.google.protobuf.ListValue.1 listValue$10) {
        }

        public Builder addAllValues(Iterable iterable0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder addValues(int v, com.google.protobuf.Value.Builder value$Builder0) {
        }

        public Builder addValues(int v, Value value0) {
        }

        public Builder addValues(com.google.protobuf.Value.Builder value$Builder0) {
        }

        public Builder addValues(Value value0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.valuesBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                if(value0 != null) {
                    this.ensureValuesIsMutable();
                    this.values_.add(value0);
                    this.onChanged();
                    return this;
                }
                throw new NullPointerException();
            }
            repeatedFieldBuilderV30.addMessage(value0);
            return this;
        }

        public com.google.protobuf.Value.Builder addValuesBuilder() {
        }

        public com.google.protobuf.Value.Builder addValuesBuilder(int v) {
        }

        public ListValue build() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message build() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
        }

        public ListValue buildPartial() {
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

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clear() {
        }

        public Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clear() {
            return this.clear();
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
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            return this.clearOneof(descriptors$OneofDescriptor0);
        }

        public Builder clearValues() {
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
            return this.clone();
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.MessageLite.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public Object clone() throws CloneNotSupportedException {
        }

        private void ensureValuesIsMutable() {
        }

        public ListValue getDefaultInstanceForType() {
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

        @Override  // com.google.protobuf.ListValueOrBuilder
        public Value getValues(int v) {
            return this.valuesBuilder_ == null ? ((Value)this.values_.get(v)) : ((Value)this.valuesBuilder_.getMessage(v));
        }

        public com.google.protobuf.Value.Builder getValuesBuilder(int v) {
            return (com.google.protobuf.Value.Builder)this.getValuesFieldBuilder().getBuilder(v);
        }

        public List getValuesBuilderList() {
        }

        @Override  // com.google.protobuf.ListValueOrBuilder
        public int getValuesCount() {
            return this.valuesBuilder_ == null ? this.values_.size() : this.valuesBuilder_.getCount();
        }

        private RepeatedFieldBuilderV3 getValuesFieldBuilder() {
        }

        @Override  // com.google.protobuf.ListValueOrBuilder
        public List getValuesList() {
        }

        @Override  // com.google.protobuf.ListValueOrBuilder
        public ValueOrBuilder getValuesOrBuilder(int v) {
        }

        @Override  // com.google.protobuf.ListValueOrBuilder
        public List getValuesOrBuilderList() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        protected FieldAccessorTable internalGetFieldAccessorTable() {
            return StructProto.internal_static_google_protobuf_ListValue_fieldAccessorTable.ensureFieldAccessorsInitialized(ListValue.class, Builder.class);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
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
        }

        public Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(ListValue listValue0) {
            if(listValue0 == ListValue.getDefaultInstance()) {
                return this;
            }
            if(this.valuesBuilder_ != null) {
                if(!ListValue.access$300(listValue0).isEmpty()) {
                    if(this.valuesBuilder_.isEmpty()) {
                        this.valuesBuilder_.dispose();
                        RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = null;
                        this.valuesBuilder_ = null;
                        this.values_ = ListValue.access$300(listValue0);
                        this.bitField0_ &= -2;
                        if(GeneratedMessageV3.alwaysUseFieldBuilders) {
                            repeatedFieldBuilderV30 = this.getValuesFieldBuilder();
                        }
                        this.valuesBuilder_ = repeatedFieldBuilderV30;
                    }
                    else {
                        this.valuesBuilder_.addAllMessages(ListValue.access$300(listValue0));
                    }
                }
            }
            else if(!ListValue.access$300(listValue0).isEmpty()) {
                if(this.values_.isEmpty()) {
                    this.values_ = ListValue.access$300(listValue0);
                    this.bitField0_ &= -2;
                }
                else {
                    this.ensureValuesIsMutable();
                    this.values_.addAll(ListValue.access$300(listValue0));
                }
                this.onChanged();
            }
            this.mergeUnknownFields(listValue0.unknownFields);
            this.onChanged();
            return this;
        }

        public Builder mergeFrom(Message message0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            return this.mergeFrom(codedInputStream0, extensionRegistryLite0);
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

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.mergeUnknownFields(unknownFieldSet0);
        }

        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder removeValues(int v) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.valuesBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.ensureValuesIsMutable();
                this.values_.remove(v);
                this.onChanged();
                return this;
            }
            repeatedFieldBuilderV30.remove(v);
            return this;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            return (Builder)super.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.setUnknownFields(unknownFieldSet0);
        }

        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder setValues(int v, com.google.protobuf.Value.Builder value$Builder0) {
        }

        public Builder setValues(int v, Value value0) {
        }
    }

    private static final ListValue DEFAULT_INSTANCE;
    private static final Parser PARSER;
    public static final int VALUES_FIELD_NUMBER;
    private byte memoizedIsInitialized;
    private static final long serialVersionUID;
    private List values_;

    static {
        ListValue.DEFAULT_INSTANCE = new ListValue();
        ListValue.PARSER = new AbstractParser() {
            public ListValue parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
                return new ListValue(codedInputStream0, extensionRegistryLite0, null);
            }

            @Override  // com.google.protobuf.Parser
            public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            }
        };
    }

    private ListValue() {
    }

    private ListValue(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        if(extensionRegistryLite0 != null) {
            com.google.protobuf.UnknownFieldSet.Builder unknownFieldSet$Builder0 = UnknownFieldSet.newBuilder();
            int v = 0;
            int v1 = 0;
            while(v1 == 0) {
                try {
                    int v2 = codedInputStream0.readTag();
                    switch(v2) {
                        case 0: {
                            v1 = 1;
                            continue;
                        }
                        case 10: {
                            goto label_12;
                        }
                    }
                    if(this.parseUnknownField(codedInputStream0, unknownFieldSet$Builder0, extensionRegistryLite0, v2)) {
                        continue;
                    }
                }
                catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                    throw invalidProtocolBufferException0.setUnfinishedMessage(this);
                }
                catch(IOException iOException0) {
                    throw new InvalidProtocolBufferException(iOException0).setUnfinishedMessage(this);
                }
                catch(Throwable throwable0) {
                    goto label_23;
                }
                v1 = 1;
                continue;
                try {
                    try {
                    label_12:
                        if((v & 1) == 0) {
                            this.values_ = new ArrayList();
                            v |= 1;
                        }
                        this.values_.add(codedInputStream0.readMessage(Value.parser(), extensionRegistryLite0));
                        continue;
                    }
                    catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                    }
                    catch(IOException iOException0) {
                        throw new InvalidProtocolBufferException(iOException0).setUnfinishedMessage(this);
                    }
                    throw invalidProtocolBufferException0.setUnfinishedMessage(this);
                }
                catch(Throwable throwable0) {
                }
            label_23:
                if((v & 1) != 0) {
                    this.values_ = Collections.unmodifiableList(this.values_);
                }
                this.unknownFields = unknownFieldSet$Builder0.build();
                throw throwable0;
            }
            if((v & 1) != 0) {
                this.values_ = Collections.unmodifiableList(this.values_);
            }
            this.unknownFields = unknownFieldSet$Builder0.build();
            return;
        }
        throw new NullPointerException();
    }

    ListValue(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.ListValue.1 listValue$10) throws InvalidProtocolBufferException {
    }

    private ListValue(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
    }

    ListValue(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.ListValue.1 listValue$10) {
    }

    static List access$300(ListValue listValue0) {
    }

    static List access$302(ListValue listValue0, List list0) {
    }

    static Parser access$400() {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean equals(Object object0) {
    }

    public static ListValue getDefaultInstance() {
    }

    public ListValue getDefaultInstanceForType() {
        return ListValue.DEFAULT_INSTANCE;
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Message getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public MessageLite getDefaultInstanceForType() {
    }

    public static final Descriptor getDescriptor() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public Parser getParserForType() {
        return ListValue.PARSER;
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public int getSerializedSize() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    @Override  // com.google.protobuf.ListValueOrBuilder
    public Value getValues(int v) {
    }

    @Override  // com.google.protobuf.ListValueOrBuilder
    public int getValuesCount() {
    }

    @Override  // com.google.protobuf.ListValueOrBuilder
    public List getValuesList() {
    }

    @Override  // com.google.protobuf.ListValueOrBuilder
    public ValueOrBuilder getValuesOrBuilder(int v) {
    }

    @Override  // com.google.protobuf.ListValueOrBuilder
    public List getValuesOrBuilderList() {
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

    public static Builder newBuilder(ListValue listValue0) {
    }

    public Builder newBuilderForType() {
    }

    protected Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
        return new Builder(generatedMessageV3$BuilderParent0, null);
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder newBuilderForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected com.google.protobuf.Message.Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder newBuilderForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
        return new ListValue();
    }

    public static ListValue parseDelimitedFrom(InputStream inputStream0) throws IOException {
    }

    public static ListValue parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static ListValue parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    public static ListValue parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static ListValue parseFrom(CodedInputStream codedInputStream0) throws IOException {
    }

    public static ListValue parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static ListValue parseFrom(InputStream inputStream0) throws IOException {
    }

    public static ListValue parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static ListValue parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
    }

    public static ListValue parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static ListValue parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public static ListValue parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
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
        for(int v = 0; v < this.values_.size(); ++v) {
            codedOutputStream0.writeMessage(1, ((MessageLite)this.values_.get(v)));
        }
        this.unknownFields.writeTo(codedOutputStream0);
    }
}

