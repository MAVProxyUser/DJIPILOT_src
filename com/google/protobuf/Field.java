package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class Field extends GeneratedMessageV3 implements FieldOrBuilder {
    public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements FieldOrBuilder {
        private int bitField0_;
        private int cardinality_;
        private Object defaultValue_;
        private Object jsonName_;
        private int kind_;
        private Object name_;
        private int number_;
        private int oneofIndex_;
        private RepeatedFieldBuilderV3 optionsBuilder_;
        private List options_;
        private boolean packed_;
        private Object typeUrl_;

        private Builder() {
            this.kind_ = 0;
            this.cardinality_ = 0;
            this.name_ = "";
            this.typeUrl_ = "";
            this.options_ = Collections.emptyList();
            this.jsonName_ = "";
            this.defaultValue_ = "";
            this.maybeForceBuilderInitialization();
        }

        Builder(com.google.protobuf.Field.1 field$10) {
        }

        private Builder(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.Field.1 field$10) {
        }

        public Builder addAllOptions(Iterable iterable0) {
        }

        public Builder addOptions(int v, com.google.protobuf.Option.Builder option$Builder0) {
        }

        public Builder addOptions(int v, Option option0) {
        }

        public Builder addOptions(com.google.protobuf.Option.Builder option$Builder0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.optionsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.ensureOptionsIsMutable();
                this.options_.add(option$Builder0.build());
                this.onChanged();
                return this;
            }
            repeatedFieldBuilderV30.addMessage(option$Builder0.build());
            return this;
        }

        public Builder addOptions(Option option0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.optionsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                if(option0 != null) {
                    this.ensureOptionsIsMutable();
                    this.options_.add(option0);
                    this.onChanged();
                    return this;
                }
                throw new NullPointerException();
            }
            repeatedFieldBuilderV30.addMessage(option0);
            return this;
        }

        public com.google.protobuf.Option.Builder addOptionsBuilder() {
        }

        public com.google.protobuf.Option.Builder addOptionsBuilder(int v) {
        }

        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return (Builder)super.addRepeatedField(descriptors$FieldDescriptor0, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.addRepeatedField(descriptors$FieldDescriptor0, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Field build() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message build() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
        }

        public Field buildPartial() {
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

        public Builder clear() {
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

        public Builder clearCardinality() {
            this.cardinality_ = 0;
            this.onChanged();
            return this;
        }

        public Builder clearDefaultValue() {
        }

        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            return this.clearField(descriptors$FieldDescriptor0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public Builder clearJsonName() {
        }

        public Builder clearKind() {
        }

        public Builder clearName() {
        }

        public Builder clearNumber() {
            this.number_ = 0;
            this.onChanged();
            return this;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clearOneofIndex() {
            this.oneofIndex_ = 0;
            this.onChanged();
            return this;
        }

        public Builder clearOptions() {
        }

        public Builder clearPacked() {
        }

        public Builder clearTypeUrl() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessageLite.Builder clone() {
        }

        public Builder clone() {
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

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public Object clone() throws CloneNotSupportedException {
        }

        private void ensureOptionsIsMutable() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public Cardinality getCardinality() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public int getCardinalityValue() {
        }

        public Field getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public String getDefaultValue() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public ByteString getDefaultValueBytes() {
            Object object0 = this.defaultValue_;
            if((object0 instanceof String)) {
                ByteString byteString0 = ByteString.copyFromUtf8(((String)object0));
                this.defaultValue_ = byteString0;
                return byteString0;
            }
            return (ByteString)object0;
        }

        public static final Descriptor getDescriptor() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
        public Descriptor getDescriptorForType() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public String getJsonName() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public ByteString getJsonNameBytes() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public Kind getKind() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public int getKindValue() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public String getName() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public ByteString getNameBytes() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public int getNumber() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public int getOneofIndex() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public Option getOptions(int v) {
            return this.optionsBuilder_ == null ? ((Option)this.options_.get(v)) : ((Option)this.optionsBuilder_.getMessage(v));
        }

        public com.google.protobuf.Option.Builder getOptionsBuilder(int v) {
        }

        public List getOptionsBuilderList() {
            return this.getOptionsFieldBuilder().getBuilderList();
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public int getOptionsCount() {
        }

        private RepeatedFieldBuilderV3 getOptionsFieldBuilder() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public List getOptionsList() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public OptionOrBuilder getOptionsOrBuilder(int v) {
            return this.optionsBuilder_ == null ? ((OptionOrBuilder)this.options_.get(v)) : ((OptionOrBuilder)this.optionsBuilder_.getMessageOrBuilder(v));
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public List getOptionsOrBuilderList() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public boolean getPacked() {
            return this.packed_;
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public String getTypeUrl() {
        }

        @Override  // com.google.protobuf.FieldOrBuilder
        public ByteString getTypeUrlBytes() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        protected FieldAccessorTable internalGetFieldAccessorTable() {
            return TypeProto.internal_static_google_protobuf_Field_fieldAccessorTable.ensureFieldAccessorsInitialized(Field.class, Builder.class);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
        }

        private void maybeForceBuilderInitialization() {
            if(GeneratedMessageV3.alwaysUseFieldBuilders) {
                this.getOptionsFieldBuilder();
            }
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            return this.mergeFrom(codedInputStream0, extensionRegistryLite0);
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message0) {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(Field field0) {
            if(field0 == Field.getDefaultInstance()) {
                return this;
            }
            if(Field.access$300(field0) != 0) {
                this.setKindValue(field0.getKindValue());
            }
            if(Field.access$400(field0) != 0) {
                this.setCardinalityValue(field0.getCardinalityValue());
            }
            if(field0.getNumber() != 0) {
                this.setNumber(field0.getNumber());
            }
            if(!field0.getName().isEmpty()) {
                this.name_ = Field.access$600(field0);
                this.onChanged();
            }
            if(!field0.getTypeUrl().isEmpty()) {
                this.typeUrl_ = Field.access$700(field0);
                this.onChanged();
            }
            if(field0.getOneofIndex() != 0) {
                this.setOneofIndex(field0.getOneofIndex());
            }
            if(field0.getPacked()) {
                this.setPacked(field0.getPacked());
            }
            if(this.optionsBuilder_ != null) {
                if(!Field.access$1000(field0).isEmpty()) {
                    if(this.optionsBuilder_.isEmpty()) {
                        this.optionsBuilder_.dispose();
                        RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = null;
                        this.optionsBuilder_ = null;
                        this.options_ = Field.access$1000(field0);
                        this.bitField0_ &= -2;
                        if(GeneratedMessageV3.alwaysUseFieldBuilders) {
                            repeatedFieldBuilderV30 = this.getOptionsFieldBuilder();
                        }
                        this.optionsBuilder_ = repeatedFieldBuilderV30;
                    }
                    else {
                        this.optionsBuilder_.addAllMessages(Field.access$1000(field0));
                    }
                }
            }
            else if(!Field.access$1000(field0).isEmpty()) {
                if(this.options_.isEmpty()) {
                    this.options_ = Field.access$1000(field0);
                    this.bitField0_ &= -2;
                }
                else {
                    this.ensureOptionsIsMutable();
                    this.options_.addAll(Field.access$1000(field0));
                }
                this.onChanged();
            }
            if(!field0.getJsonName().isEmpty()) {
                this.jsonName_ = Field.access$1100(field0);
                this.onChanged();
            }
            if(!field0.getDefaultValue().isEmpty()) {
                this.defaultValue_ = field0.defaultValue_;
                this.onChanged();
            }
            this.mergeUnknownFields(field0.unknownFields);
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
            return this.mergeFrom(message0);
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder removeOptions(int v) {
        }

        public Builder setCardinality(Cardinality field$Cardinality0) {
        }

        public Builder setCardinalityValue(int v) {
        }

        public Builder setDefaultValue(String s) {
        }

        public Builder setDefaultValueBytes(ByteString byteString0) {
            if(byteString0 != null) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString0);
                this.defaultValue_ = byteString0;
                this.onChanged();
                return this;
            }
            throw new NullPointerException();
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder setJsonName(String s) {
        }

        public Builder setJsonNameBytes(ByteString byteString0) {
        }

        public Builder setKind(Kind field$Kind0) {
        }

        public Builder setKindValue(int v) {
            this.kind_ = v;
            this.onChanged();
            return this;
        }

        public Builder setName(String s) {
        }

        public Builder setNameBytes(ByteString byteString0) {
        }

        public Builder setNumber(int v) {
        }

        public Builder setOneofIndex(int v) {
        }

        public Builder setOptions(int v, com.google.protobuf.Option.Builder option$Builder0) {
        }

        public Builder setOptions(int v, Option option0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.optionsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                if(option0 != null) {
                    this.ensureOptionsIsMutable();
                    this.options_.set(v, option0);
                    this.onChanged();
                    return this;
                }
                throw new NullPointerException();
            }
            repeatedFieldBuilderV30.setMessage(v, option0);
            return this;
        }

        public Builder setPacked(boolean z) {
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            return (Builder)super.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            return this.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
        }

        public Builder setTypeUrl(String s) {
        }

        public Builder setTypeUrlBytes(ByteString byteString0) {
        }

        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Cardinality extends Enum implements ProtocolMessageEnum {
        private static final Cardinality[] $VALUES;
        public static final enum Cardinality CARDINALITY_OPTIONAL;
        public static final int CARDINALITY_OPTIONAL_VALUE;
        public static final enum Cardinality CARDINALITY_REPEATED;
        public static final int CARDINALITY_REPEATED_VALUE;
        public static final enum Cardinality CARDINALITY_REQUIRED;
        public static final int CARDINALITY_REQUIRED_VALUE;
        public static final enum Cardinality CARDINALITY_UNKNOWN;
        public static final int CARDINALITY_UNKNOWN_VALUE;
        public static final enum Cardinality UNRECOGNIZED;
        private static final Cardinality[] VALUES;
        private static final EnumLiteMap internalValueMap;
        private final int value;

        static {
        }

        private Cardinality(String s, int v, int v1) {
        }

        public static Cardinality forNumber(int v) {
        }

        public static final EnumDescriptor getDescriptor() {
            return (EnumDescriptor)Field.getDescriptor().getEnumTypes().get(1);
        }

        @Override  // com.google.protobuf.ProtocolMessageEnum
        public final EnumDescriptor getDescriptorForType() {
        }

        @Override  // com.google.protobuf.ProtocolMessageEnum
        public final int getNumber() {
        }

        @Override  // com.google.protobuf.ProtocolMessageEnum
        public final EnumValueDescriptor getValueDescriptor() {
        }

        public static EnumLiteMap internalGetValueMap() {
        }

        public static Cardinality valueOf(int v) {
        }

        public static Cardinality valueOf(EnumValueDescriptor descriptors$EnumValueDescriptor0) {
            if(descriptors$EnumValueDescriptor0.getType() == Cardinality.getDescriptor()) {
                return descriptors$EnumValueDescriptor0.getIndex() == -1 ? Cardinality.UNRECOGNIZED : Cardinality.VALUES[descriptors$EnumValueDescriptor0.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }

        public static Cardinality valueOf(String s) {
        }

        public static Cardinality[] values() {
        }

        final class com.google.protobuf.Field.Cardinality.1 implements EnumLiteMap {
            public Cardinality findValueByNumber(int v) {
            }

            @Override  // com.google.protobuf.Internal$EnumLiteMap
            public EnumLite findValueByNumber(int v) {
            }
        }

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Kind extends Enum implements ProtocolMessageEnum {
        private static final Kind[] $VALUES;
        public static final enum Kind TYPE_BOOL;
        public static final int TYPE_BOOL_VALUE;
        public static final enum Kind TYPE_BYTES;
        public static final int TYPE_BYTES_VALUE;
        public static final enum Kind TYPE_DOUBLE;
        public static final int TYPE_DOUBLE_VALUE;
        public static final enum Kind TYPE_ENUM;
        public static final int TYPE_ENUM_VALUE;
        public static final enum Kind TYPE_FIXED32;
        public static final int TYPE_FIXED32_VALUE;
        public static final enum Kind TYPE_FIXED64;
        public static final int TYPE_FIXED64_VALUE;
        public static final enum Kind TYPE_FLOAT;
        public static final int TYPE_FLOAT_VALUE;
        public static final enum Kind TYPE_GROUP;
        public static final int TYPE_GROUP_VALUE;
        public static final enum Kind TYPE_INT32;
        public static final int TYPE_INT32_VALUE;
        public static final enum Kind TYPE_INT64;
        public static final int TYPE_INT64_VALUE;
        public static final enum Kind TYPE_MESSAGE;
        public static final int TYPE_MESSAGE_VALUE;
        public static final enum Kind TYPE_SFIXED32;
        public static final int TYPE_SFIXED32_VALUE;
        public static final enum Kind TYPE_SFIXED64;
        public static final int TYPE_SFIXED64_VALUE;
        public static final enum Kind TYPE_SINT32;
        public static final int TYPE_SINT32_VALUE;
        public static final enum Kind TYPE_SINT64;
        public static final int TYPE_SINT64_VALUE;
        public static final enum Kind TYPE_STRING;
        public static final int TYPE_STRING_VALUE;
        public static final enum Kind TYPE_UINT32;
        public static final int TYPE_UINT32_VALUE;
        public static final enum Kind TYPE_UINT64;
        public static final int TYPE_UINT64_VALUE;
        public static final enum Kind TYPE_UNKNOWN;
        public static final int TYPE_UNKNOWN_VALUE;
        public static final enum Kind UNRECOGNIZED;
        private static final Kind[] VALUES;
        private static final EnumLiteMap internalValueMap;
        private final int value;

        static {
        }

        private Kind(String s, int v, int v1) {
        }

        public static Kind forNumber(int v) {
        }

        public static final EnumDescriptor getDescriptor() {
        }

        @Override  // com.google.protobuf.ProtocolMessageEnum
        public final EnumDescriptor getDescriptorForType() {
            return Kind.getDescriptor();
        }

        @Override  // com.google.protobuf.ProtocolMessageEnum
        public final int getNumber() {
            if(this != Kind.UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can\'t get the number of an unknown enum value.");
        }

        @Override  // com.google.protobuf.ProtocolMessageEnum
        public final EnumValueDescriptor getValueDescriptor() {
        }

        public static EnumLiteMap internalGetValueMap() {
        }

        public static Kind valueOf(int v) {
        }

        public static Kind valueOf(EnumValueDescriptor descriptors$EnumValueDescriptor0) {
        }

        public static Kind valueOf(String s) {
        }

        public static Kind[] values() {
        }

        final class com.google.protobuf.Field.Kind.1 implements EnumLiteMap {
            public Kind findValueByNumber(int v) {
            }

            @Override  // com.google.protobuf.Internal$EnumLiteMap
            public EnumLite findValueByNumber(int v) {
            }
        }

    }

    public static final int CARDINALITY_FIELD_NUMBER;
    private static final Field DEFAULT_INSTANCE;
    public static final int DEFAULT_VALUE_FIELD_NUMBER;
    public static final int JSON_NAME_FIELD_NUMBER;
    public static final int KIND_FIELD_NUMBER;
    public static final int NAME_FIELD_NUMBER;
    public static final int NUMBER_FIELD_NUMBER;
    public static final int ONEOF_INDEX_FIELD_NUMBER;
    public static final int OPTIONS_FIELD_NUMBER;
    public static final int PACKED_FIELD_NUMBER;
    private static final Parser PARSER;
    public static final int TYPE_URL_FIELD_NUMBER;
    private int cardinality_;
    private volatile Object defaultValue_;
    private volatile Object jsonName_;
    private int kind_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private int number_;
    private int oneofIndex_;
    private List options_;
    private boolean packed_;
    private static final long serialVersionUID;
    private volatile Object typeUrl_;

    static {
    }

    private Field() {
    }

    private Field(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    Field(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.Field.1 field$10) throws InvalidProtocolBufferException {
    }

    private Field(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
    }

    Field(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.Field.1 field$10) {
    }

    static List access$1000(Field field0) {
    }

    static List access$1002(Field field0, List list0) {
    }

    static Object access$1100(Field field0) {
    }

    static Object access$1102(Field field0, Object object0) {
    }

    static Object access$1202(Field field0, Object object0) {
    }

    static Parser access$1300() {
    }

    static int access$300(Field field0) {
    }

    static int access$302(Field field0, int v) {
    }

    static int access$400(Field field0) {
        return field0.cardinality_;
    }

    static int access$402(Field field0, int v) {
    }

    static int access$502(Field field0, int v) {
    }

    static Object access$600(Field field0) {
    }

    static Object access$602(Field field0, Object object0) {
    }

    static Object access$700(Field field0) {
    }

    static Object access$702(Field field0, Object object0) {
    }

    static int access$802(Field field0, int v) {
    }

    static boolean access$902(Field field0, boolean z) {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean equals(Object object0) {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public Cardinality getCardinality() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public int getCardinalityValue() {
        return this.cardinality_;
    }

    public static Field getDefaultInstance() {
    }

    public Field getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Message getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public MessageLite getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public String getDefaultValue() {
        Object object0 = this.defaultValue_;
        if((object0 instanceof String)) {
            return (String)object0;
        }
        String s = ((ByteString)object0).toStringUtf8();
        this.defaultValue_ = s;
        return s;
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public ByteString getDefaultValueBytes() {
    }

    public static final Descriptor getDescriptor() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public String getJsonName() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public ByteString getJsonNameBytes() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public Kind getKind() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public int getKindValue() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public String getName() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public ByteString getNameBytes() {
        Object object0 = this.name_;
        if((object0 instanceof String)) {
            ByteString byteString0 = ByteString.copyFromUtf8(((String)object0));
            this.name_ = byteString0;
            return byteString0;
        }
        return (ByteString)object0;
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public int getNumber() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public int getOneofIndex() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public Option getOptions(int v) {
        return (Option)this.options_.get(v);
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public int getOptionsCount() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public List getOptionsList() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public OptionOrBuilder getOptionsOrBuilder(int v) {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public List getOptionsOrBuilderList() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public boolean getPacked() {
        return this.packed_;
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public Parser getParserForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public int getSerializedSize() {
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public String getTypeUrl() {
        Object object0 = this.typeUrl_;
        if((object0 instanceof String)) {
            return (String)object0;
        }
        String s = ((ByteString)object0).toStringUtf8();
        this.typeUrl_ = s;
        return s;
    }

    @Override  // com.google.protobuf.FieldOrBuilder
    public ByteString getTypeUrlBytes() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    @Override  // com.google.protobuf.AbstractMessage
    public int hashCode() {
        if(this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int v = this.getNumber();
        int v1 = ((((((((((((((0x30B + Field.getDescriptor().hashCode()) * 37 + 1) * 53 + this.kind_) * 37 + 2) * 53 + this.cardinality_) * 37 + 3) * 53 + v) * 37 + 4) * 53 + this.getName().hashCode()) * 37 + 6) * 53 + this.getTypeUrl().hashCode()) * 37 + 7) * 53 + this.getOneofIndex()) * 37 + 8) * 53 + Internal.hashBoolean(this.getPacked());
        if(this.getOptionsCount() > 0) {
            v1 = (v1 * 37 + 9) * 53 + this.getOptionsList().hashCode();
        }
        int v2 = ((((v1 * 37 + 10) * 53 + this.getJsonName().hashCode()) * 37 + 11) * 53 + this.getDefaultValue().hashCode()) * 29 + this.unknownFields.hashCode();
        this.memoizedHashCode = v2;
        return v2;
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected FieldAccessorTable internalGetFieldAccessorTable() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
    }

    public static Builder newBuilder() {
    }

    public static Builder newBuilder(Field field0) {
        return Field.DEFAULT_INSTANCE.toBuilder().mergeFrom(field0);
    }

    public Builder newBuilderForType() {
        return Field.newBuilder();
    }

    protected Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder newBuilderForType() {
        return this.newBuilderForType();
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected com.google.protobuf.Message.Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder newBuilderForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
    }

    public static Field parseDelimitedFrom(InputStream inputStream0) throws IOException {
    }

    public static Field parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Field parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    public static Field parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Field parseFrom(CodedInputStream codedInputStream0) throws IOException {
        return (Field)GeneratedMessageV3.parseWithIOException(Field.PARSER, codedInputStream0);
    }

    public static Field parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Field parseFrom(InputStream inputStream0) throws IOException {
    }

    public static Field parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Field parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
    }

    public static Field parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Field parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public static Field parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        return (Field)Field.PARSER.parseFrom(arr_b, extensionRegistryLite0);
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
        if(this.kind_ != Kind.TYPE_UNKNOWN.getNumber()) {
            codedOutputStream0.writeEnum(1, this.kind_);
        }
        if(this.cardinality_ != Cardinality.CARDINALITY_UNKNOWN.getNumber()) {
            codedOutputStream0.writeEnum(2, this.cardinality_);
        }
        int v = this.number_;
        if(v != 0) {
            codedOutputStream0.writeInt32(3, v);
        }
        if(!this.getNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream0, 4, this.name_);
        }
        if(!this.getTypeUrlBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream0, 6, this.typeUrl_);
        }
        int v1 = this.oneofIndex_;
        if(v1 != 0) {
            codedOutputStream0.writeInt32(7, v1);
        }
        boolean z = this.packed_;
        if(z) {
            codedOutputStream0.writeBool(8, z);
        }
        for(int v2 = 0; v2 < this.options_.size(); ++v2) {
            codedOutputStream0.writeMessage(9, ((MessageLite)this.options_.get(v2)));
        }
        if(!this.getJsonNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream0, 10, this.jsonName_);
        }
        if(!this.getDefaultValueBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream0, 11, this.defaultValue_);
        }
        this.unknownFields.writeTo(codedOutputStream0);
    }

    final class com.google.protobuf.Field.1 extends AbstractParser {
        public Field parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Parser
        public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }
    }

}

