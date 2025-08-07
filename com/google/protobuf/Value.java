package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Value extends GeneratedMessageV3 implements ValueOrBuilder {
    public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements ValueOrBuilder {
        private int kindCase_;
        private Object kind_;
        private SingleFieldBuilderV3 listValueBuilder_;
        private SingleFieldBuilderV3 structValueBuilder_;

        private Builder() {
            this.kindCase_ = 0;
        }

        private Builder(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.Value.1 value$10) {
            this(generatedMessageV3$BuilderParent0);
        }

        Builder(com.google.protobuf.Value.1 value$10) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message build() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
        }

        public Value build() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message buildPartial() {
            return this.buildPartial();
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite buildPartial() {
        }

        public Value buildPartial() {
            Value value0 = new Value(this, null);
            if(this.kindCase_ == 1) {
                Value.access$302(value0, this.kind_);
            }
            if(this.kindCase_ == 2) {
                Value.access$302(value0, this.kind_);
            }
            if(this.kindCase_ == 3) {
                Value.access$302(value0, this.kind_);
            }
            if(this.kindCase_ == 4) {
                Value.access$302(value0, this.kind_);
            }
            if(this.kindCase_ == 5) {
                SingleFieldBuilderV3 singleFieldBuilderV30 = this.structValueBuilder_;
                if(singleFieldBuilderV30 == null) {
                    Value.access$302(value0, this.kind_);
                }
                else {
                    Value.access$302(value0, singleFieldBuilderV30.build());
                }
            }
            if(this.kindCase_ == 6) {
                SingleFieldBuilderV3 singleFieldBuilderV31 = this.listValueBuilder_;
                if(singleFieldBuilderV31 == null) {
                    Value.access$302(value0, this.kind_);
                }
                else {
                    Value.access$302(value0, singleFieldBuilderV31.build());
                }
            }
            Value.access$402(value0, this.kindCase_);
            this.onBuilt();
            return value0;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clear() {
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

        public Builder clear() {
        }

        public Builder clearBoolValue() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            return this.clearField(descriptors$FieldDescriptor0);
        }

        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public Builder clearKind() {
        }

        public Builder clearListValue() {
        }

        public Builder clearNullValue() {
            if(this.kindCase_ == 1) {
                this.kindCase_ = 0;
                this.kind_ = null;
                this.onChanged();
            }
            return this;
        }

        public Builder clearNumberValue() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clearStringValue() {
        }

        public Builder clearStructValue() {
            if(this.structValueBuilder_ != null) {
                if(this.kindCase_ == 5) {
                    this.kindCase_ = 0;
                    this.kind_ = null;
                }
                this.structValueBuilder_.clear();
            }
            else if(this.kindCase_ == 5) {
                this.kindCase_ = 0;
                this.kind_ = null;
                this.onChanged();
                return this;
            }
            return this;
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

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.MessageLite.Builder clone() {
        }

        public Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public Object clone() throws CloneNotSupportedException {
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public boolean getBoolValue() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        public Value getDefaultInstanceForType() {
        }

        public static final Descriptor getDescriptor() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
        public Descriptor getDescriptorForType() {
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public KindCase getKindCase() {
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public ListValue getListValue() {
        }

        public com.google.protobuf.ListValue.Builder getListValueBuilder() {
        }

        private SingleFieldBuilderV3 getListValueFieldBuilder() {
            if(this.listValueBuilder_ == null) {
                if(this.kindCase_ != 6) {
                    this.kind_ = ListValue.getDefaultInstance();
                }
                this.listValueBuilder_ = new SingleFieldBuilderV3(((ListValue)this.kind_), this.getParentForChildren(), this.isClean());
                this.kind_ = null;
            }
            this.kindCase_ = 6;
            this.onChanged();
            return this.listValueBuilder_;
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public ListValueOrBuilder getListValueOrBuilder() {
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public NullValue getNullValue() {
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public int getNullValueValue() {
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public double getNumberValue() {
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public String getStringValue() {
            Object object0 = this.kindCase_ == 3 ? this.kind_ : "";
            if(!(object0 instanceof String)) {
                String s = ((ByteString)object0).toStringUtf8();
                if(this.kindCase_ == 3) {
                    this.kind_ = s;
                }
                return s;
            }
            return (String)object0;
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public ByteString getStringValueBytes() {
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public Struct getStructValue() {
            SingleFieldBuilderV3 singleFieldBuilderV30 = this.structValueBuilder_;
            if(singleFieldBuilderV30 == null) {
                return this.kindCase_ == 5 ? ((Struct)this.kind_) : Struct.getDefaultInstance();
            }
            return this.kindCase_ == 5 ? ((Struct)singleFieldBuilderV30.getMessage()) : Struct.getDefaultInstance();
        }

        public com.google.protobuf.Struct.Builder getStructValueBuilder() {
        }

        private SingleFieldBuilderV3 getStructValueFieldBuilder() {
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public StructOrBuilder getStructValueOrBuilder() {
            if(this.kindCase_ == 5) {
                SingleFieldBuilderV3 singleFieldBuilderV30 = this.structValueBuilder_;
                if(singleFieldBuilderV30 != null) {
                    return (StructOrBuilder)singleFieldBuilderV30.getMessageOrBuilder();
                }
            }
            return this.kindCase_ == 5 ? ((Struct)this.kind_) : Struct.getDefaultInstance();
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public boolean hasListValue() {
        }

        @Override  // com.google.protobuf.ValueOrBuilder
        public boolean hasStructValue() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        protected FieldAccessorTable internalGetFieldAccessorTable() {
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
            return this.mergeFrom(message0);
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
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

        public Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(Message message0) {
        }

        public Builder mergeFrom(Value value0) {
        }

        public Builder mergeListValue(ListValue listValue0) {
        }

        public Builder mergeStructValue(Struct struct0) {
            SingleFieldBuilderV3 singleFieldBuilderV30 = this.structValueBuilder_;
            if(singleFieldBuilderV30 == null) {
                this.kind_ = this.kindCase_ == 5 && this.kind_ != Struct.getDefaultInstance() ? Struct.newBuilder(((Struct)this.kind_)).mergeFrom(struct0).buildPartial() : struct0;
                this.onChanged();
            }
            else {
                if(this.kindCase_ == 5) {
                    singleFieldBuilderV30.mergeFrom(struct0);
                }
                this.structValueBuilder_.setMessage(struct0);
            }
            this.kindCase_ = 5;
            return this;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.mergeUnknownFields(unknownFieldSet0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.mergeUnknownFields(unknownFieldSet0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return (Builder)super.mergeUnknownFields(unknownFieldSet0);
        }

        public Builder setBoolValue(boolean z) {
            this.kindCase_ = 4;
            this.kind_ = Boolean.valueOf(z);
            this.onChanged();
            return this;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.setField(descriptors$FieldDescriptor0, object0);
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder setListValue(com.google.protobuf.ListValue.Builder listValue$Builder0) {
        }

        public Builder setListValue(ListValue listValue0) {
        }

        public Builder setNullValue(NullValue nullValue0) {
        }

        public Builder setNullValueValue(int v) {
        }

        public Builder setNumberValue(double f) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            return (Builder)super.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
        }

        public Builder setStringValue(String s) {
        }

        public Builder setStringValueBytes(ByteString byteString0) {
        }

        public Builder setStructValue(com.google.protobuf.Struct.Builder struct$Builder0) {
            SingleFieldBuilderV3 singleFieldBuilderV30 = this.structValueBuilder_;
            if(singleFieldBuilderV30 == null) {
                this.kind_ = struct$Builder0.build();
                this.onChanged();
            }
            else {
                singleFieldBuilderV30.setMessage(struct$Builder0.build());
            }
            this.kindCase_ = 5;
            return this;
        }

        public Builder setStructValue(Struct struct0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.setUnknownFields(unknownFieldSet0);
        }

        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class KindCase extends Enum implements EnumLite {
        private static final KindCase[] $VALUES;
        public static final enum KindCase BOOL_VALUE;
        public static final enum KindCase KIND_NOT_SET;
        public static final enum KindCase LIST_VALUE;
        public static final enum KindCase NULL_VALUE;
        public static final enum KindCase NUMBER_VALUE;
        public static final enum KindCase STRING_VALUE;
        public static final enum KindCase STRUCT_VALUE;
        private final int value;

        static {
            KindCase.NULL_VALUE = new KindCase("NULL_VALUE", 0, 1);
            KindCase.NUMBER_VALUE = new KindCase("NUMBER_VALUE", 1, 2);
            KindCase.STRING_VALUE = new KindCase("STRING_VALUE", 2, 3);
            KindCase.BOOL_VALUE = new KindCase("BOOL_VALUE", 3, 4);
            KindCase.STRUCT_VALUE = new KindCase("STRUCT_VALUE", 4, 5);
            KindCase.LIST_VALUE = new KindCase("LIST_VALUE", 5, 6);
            KindCase.KIND_NOT_SET = new KindCase("KIND_NOT_SET", 6, 0);
            KindCase.$VALUES = new KindCase[]{KindCase.NULL_VALUE, KindCase.NUMBER_VALUE, KindCase.STRING_VALUE, KindCase.BOOL_VALUE, KindCase.STRUCT_VALUE, KindCase.LIST_VALUE, KindCase.KIND_NOT_SET};
        }

        private KindCase(String s, int v, int v1) {
        }

        public static KindCase forNumber(int v) {
        }

        @Override  // com.google.protobuf.Internal$EnumLite
        public int getNumber() {
        }

        public static KindCase valueOf(int v) {
        }

        public static KindCase valueOf(String s) {
        }

        public static KindCase[] values() {
        }
    }

    public static final int BOOL_VALUE_FIELD_NUMBER;
    private static final Value DEFAULT_INSTANCE;
    public static final int LIST_VALUE_FIELD_NUMBER;
    public static final int NULL_VALUE_FIELD_NUMBER;
    public static final int NUMBER_VALUE_FIELD_NUMBER;
    private static final Parser PARSER;
    public static final int STRING_VALUE_FIELD_NUMBER;
    public static final int STRUCT_VALUE_FIELD_NUMBER;
    private int kindCase_;
    private Object kind_;
    private byte memoizedIsInitialized;
    private static final long serialVersionUID;

    static {
    }

    private Value() {
        this.kindCase_ = 0;
        this.memoizedIsInitialized = -1;
    }

    private Value(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    Value(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.Value.1 value$10) throws InvalidProtocolBufferException {
        this(codedInputStream0, extensionRegistryLite0);
    }

    private Value(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
    }

    Value(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.Value.1 value$10) {
    }

    static Object access$300(Value value0) {
    }

    static Object access$302(Value value0, Object object0) {
    }

    static int access$402(Value value0, int v) {
    }

    static Parser access$500() {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean equals(Object object0) {
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public boolean getBoolValue() {
    }

    public static Value getDefaultInstance() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Message getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public MessageLite getDefaultInstanceForType() {
    }

    public Value getDefaultInstanceForType() {
    }

    public static final Descriptor getDescriptor() {
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public KindCase getKindCase() {
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public ListValue getListValue() {
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public ListValueOrBuilder getListValueOrBuilder() {
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public NullValue getNullValue() {
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public int getNullValueValue() {
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public double getNumberValue() {
        return this.kindCase_ == 2 ? ((double)(((Double)this.kind_))) : 0.0;
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public Parser getParserForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public int getSerializedSize() {
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public String getStringValue() {
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public ByteString getStringValueBytes() {
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public Struct getStructValue() {
        return this.kindCase_ == 5 ? ((Struct)this.kind_) : Struct.getDefaultInstance();
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public StructOrBuilder getStructValueOrBuilder() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public boolean hasListValue() {
    }

    @Override  // com.google.protobuf.ValueOrBuilder
    public boolean hasStructValue() {
        return this.kindCase_ == 5;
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
        return Value.DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Value value0) {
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

    public Builder newBuilderForType() {
    }

    protected Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
    }

    public static Value parseDelimitedFrom(InputStream inputStream0) throws IOException {
    }

    public static Value parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Value parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    public static Value parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Value parseFrom(CodedInputStream codedInputStream0) throws IOException {
    }

    public static Value parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Value parseFrom(InputStream inputStream0) throws IOException {
    }

    public static Value parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Value parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
    }

    public static Value parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        return (Value)Value.PARSER.parseFrom(byteBuffer0, extensionRegistryLite0);
    }

    public static Value parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public static Value parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Parser parser() {
        return Value.PARSER;
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder toBuilder() {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder toBuilder() {
    }

    public Builder toBuilder() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
    }

    class com.google.protobuf.Value.2 {
        static final int[] $SwitchMap$com$google$protobuf$Value$KindCase;

        static {
        }
    }


    final class com.google.protobuf.Value.1 extends AbstractParser {
        public Value parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return new Value(codedInputStream0, extensionRegistryLite0, null);
        }

        @Override  // com.google.protobuf.Parser
        public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }
    }

}

