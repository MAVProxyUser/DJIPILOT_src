package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class Enum extends GeneratedMessageV3 implements EnumOrBuilder {
    public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements EnumOrBuilder {
        private int bitField0_;
        private RepeatedFieldBuilderV3 enumvalueBuilder_;
        private List enumvalue_;
        private Object name_;
        private RepeatedFieldBuilderV3 optionsBuilder_;
        private List options_;
        private SingleFieldBuilderV3 sourceContextBuilder_;
        private SourceContext sourceContext_;
        private int syntax_;

        private Builder() {
        }

        Builder(com.google.protobuf.Enum.1 enum$10) {
        }

        private Builder(BuilderParent generatedMessageV3$BuilderParent0) {
            super(generatedMessageV3$BuilderParent0);
            this.name_ = "";
            this.enumvalue_ = Collections.emptyList();
            this.options_ = Collections.emptyList();
            this.syntax_ = 0;
            this.maybeForceBuilderInitialization();
        }

        Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.Enum.1 enum$10) {
            this(generatedMessageV3$BuilderParent0);
        }

        public Builder addAllEnumvalue(Iterable iterable0) {
        }

        public Builder addAllOptions(Iterable iterable0) {
        }

        public Builder addEnumvalue(int v, com.google.protobuf.EnumValue.Builder enumValue$Builder0) {
        }

        public Builder addEnumvalue(int v, EnumValue enumValue0) {
        }

        public Builder addEnumvalue(com.google.protobuf.EnumValue.Builder enumValue$Builder0) {
        }

        public Builder addEnumvalue(EnumValue enumValue0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.enumvalueBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                if(enumValue0 != null) {
                    this.ensureEnumvalueIsMutable();
                    this.enumvalue_.add(enumValue0);
                    this.onChanged();
                    return this;
                }
                throw new NullPointerException();
            }
            repeatedFieldBuilderV30.addMessage(enumValue0);
            return this;
        }

        public com.google.protobuf.EnumValue.Builder addEnumvalueBuilder() {
        }

        public com.google.protobuf.EnumValue.Builder addEnumvalueBuilder(int v) {
        }

        public Builder addOptions(int v, com.google.protobuf.Option.Builder option$Builder0) {
        }

        public Builder addOptions(int v, Option option0) {
        }

        public Builder addOptions(com.google.protobuf.Option.Builder option$Builder0) {
        }

        public Builder addOptions(Option option0) {
        }

        public com.google.protobuf.Option.Builder addOptionsBuilder() {
            return (com.google.protobuf.Option.Builder)this.getOptionsFieldBuilder().addBuilder(Option.getDefaultInstance());
        }

        public com.google.protobuf.Option.Builder addOptionsBuilder(int v) {
            return (com.google.protobuf.Option.Builder)this.getOptionsFieldBuilder().addBuilder(v, Option.getDefaultInstance());
        }

        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Enum build() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message build() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
            return this.build();
        }

        public Enum buildPartial() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message buildPartial() {
            return this.buildPartial();
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite buildPartial() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clear() {
            return this.clear();
        }

        public Builder clear() {
            super.clear();
            this.name_ = "";
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.enumvalueBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.enumvalue_ = Collections.emptyList();
                this.bitField0_ &= -2;
            }
            else {
                repeatedFieldBuilderV30.clear();
            }
            RepeatedFieldBuilderV3 repeatedFieldBuilderV31 = this.optionsBuilder_;
            if(repeatedFieldBuilderV31 == null) {
                this.options_ = Collections.emptyList();
                this.bitField0_ &= -3;
            }
            else {
                repeatedFieldBuilderV31.clear();
            }
            if(this.sourceContextBuilder_ == null) {
                this.sourceContext_ = null;
            }
            else {
                this.sourceContext_ = null;
                this.sourceContextBuilder_ = null;
            }
            this.syntax_ = 0;
            return this;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clear() {
            return this.clear();
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.MessageLite.Builder clear() {
        }

        public Builder clearEnumvalue() {
        }

        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            return (Builder)super.clearField(descriptors$FieldDescriptor0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public Builder clearName() {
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

        public Builder clearOptions() {
        }

        public Builder clearSourceContext() {
        }

        public Builder clearSyntax() {
            this.syntax_ = 0;
            this.onChanged();
            return this;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clone() {
            return this.clone();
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

        private void ensureEnumvalueIsMutable() {
        }

        private void ensureOptionsIsMutable() {
        }

        public Enum getDefaultInstanceForType() {
            return Enum.getDefaultInstance();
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
            return TypeProto.internal_static_google_protobuf_Enum_descriptor;
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public EnumValue getEnumvalue(int v) {
        }

        public com.google.protobuf.EnumValue.Builder getEnumvalueBuilder(int v) {
        }

        public List getEnumvalueBuilderList() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public int getEnumvalueCount() {
        }

        private RepeatedFieldBuilderV3 getEnumvalueFieldBuilder() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public List getEnumvalueList() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public EnumValueOrBuilder getEnumvalueOrBuilder(int v) {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public List getEnumvalueOrBuilderList() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public String getName() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public ByteString getNameBytes() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public Option getOptions(int v) {
        }

        public com.google.protobuf.Option.Builder getOptionsBuilder(int v) {
        }

        public List getOptionsBuilderList() {
            return this.getOptionsFieldBuilder().getBuilderList();
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public int getOptionsCount() {
        }

        private RepeatedFieldBuilderV3 getOptionsFieldBuilder() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public List getOptionsList() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public OptionOrBuilder getOptionsOrBuilder(int v) {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public List getOptionsOrBuilderList() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public SourceContext getSourceContext() {
            SingleFieldBuilderV3 singleFieldBuilderV30 = this.sourceContextBuilder_;
            if(singleFieldBuilderV30 == null) {
                return this.sourceContext_ == null ? SourceContext.getDefaultInstance() : this.sourceContext_;
            }
            return (SourceContext)singleFieldBuilderV30.getMessage();
        }

        public com.google.protobuf.SourceContext.Builder getSourceContextBuilder() {
        }

        private SingleFieldBuilderV3 getSourceContextFieldBuilder() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public SourceContextOrBuilder getSourceContextOrBuilder() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public Syntax getSyntax() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public int getSyntaxValue() {
        }

        @Override  // com.google.protobuf.EnumOrBuilder
        public boolean hasSourceContext() {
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

        public Builder mergeFrom(Enum enum0) {
        }

        public Builder mergeFrom(Message message0) {
            if((message0 instanceof Enum)) {
                return this.mergeFrom(((Enum)message0));
            }
            super.mergeFrom(message0);
            return this;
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
            return this.mergeFrom(codedInputStream0, extensionRegistryLite0);
        }

        public Builder mergeSourceContext(SourceContext sourceContext0) {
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
            return this.mergeUnknownFields(unknownFieldSet0);
        }

        public Builder removeEnumvalue(int v) {
        }

        public Builder removeOptions(int v) {
        }

        public Builder setEnumvalue(int v, com.google.protobuf.EnumValue.Builder enumValue$Builder0) {
        }

        public Builder setEnumvalue(int v, EnumValue enumValue0) {
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return (Builder)super.setField(descriptors$FieldDescriptor0, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.setField(descriptors$FieldDescriptor0, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.setField(descriptors$FieldDescriptor0, object0);
        }

        public Builder setName(String s) {
        }

        public Builder setNameBytes(ByteString byteString0) {
        }

        public Builder setOptions(int v, com.google.protobuf.Option.Builder option$Builder0) {
        }

        public Builder setOptions(int v, Option option0) {
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public Builder setSourceContext(com.google.protobuf.SourceContext.Builder sourceContext$Builder0) {
        }

        public Builder setSourceContext(SourceContext sourceContext0) {
        }

        public Builder setSyntax(Syntax syntax0) {
        }

        public Builder setSyntaxValue(int v) {
        }

        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.setUnknownFields(unknownFieldSet0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }
    }

    private static final Enum DEFAULT_INSTANCE;
    public static final int ENUMVALUE_FIELD_NUMBER;
    public static final int NAME_FIELD_NUMBER;
    public static final int OPTIONS_FIELD_NUMBER;
    private static final Parser PARSER;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER;
    public static final int SYNTAX_FIELD_NUMBER;
    private List enumvalue_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private List options_;
    private static final long serialVersionUID;
    private SourceContext sourceContext_;
    private int syntax_;

    static {
    }

    private Enum() {
    }

    private Enum(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    Enum(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.Enum.1 enum$10) throws InvalidProtocolBufferException {
    }

    private Enum(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
    }

    Enum(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.Enum.1 enum$10) {
        this(generatedMessageV3$Builder0);
    }

    static Object access$300(Enum enum0) {
        return enum0.name_;
    }

    static Object access$302(Enum enum0, Object object0) {
    }

    static List access$400(Enum enum0) {
    }

    static List access$402(Enum enum0, List list0) {
    }

    static List access$500(Enum enum0) {
    }

    static List access$502(Enum enum0, List list0) {
    }

    static SourceContext access$602(Enum enum0, SourceContext sourceContext0) {
        enum0.sourceContext_ = sourceContext0;
        return sourceContext0;
    }

    static int access$700(Enum enum0) {
        return enum0.syntax_;
    }

    static int access$702(Enum enum0, int v) {
    }

    static Parser access$800() {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean equals(Object object0) {
    }

    public static Enum getDefaultInstance() {
    }

    public Enum getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Message getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public MessageLite getDefaultInstanceForType() {
    }

    public static final Descriptor getDescriptor() {
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public EnumValue getEnumvalue(int v) {
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public int getEnumvalueCount() {
        return this.enumvalue_.size();
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public List getEnumvalueList() {
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public EnumValueOrBuilder getEnumvalueOrBuilder(int v) {
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public List getEnumvalueOrBuilderList() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override  // com.google.protobuf.EnumOrBuilder
    public String getName() {
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public ByteString getNameBytes() {
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public Option getOptions(int v) {
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public int getOptionsCount() {
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public List getOptionsList() {
        return this.options_;
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public OptionOrBuilder getOptionsOrBuilder(int v) {
        return (OptionOrBuilder)this.options_.get(v);
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public List getOptionsOrBuilderList() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public Parser getParserForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public int getSerializedSize() {
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public SourceContext getSourceContext() {
        return this.sourceContext_ == null ? SourceContext.getDefaultInstance() : this.sourceContext_;
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public SourceContextOrBuilder getSourceContextOrBuilder() {
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public Syntax getSyntax() {
        Syntax syntax0 = Syntax.valueOf(this.syntax_);
        return syntax0 == null ? Syntax.UNRECOGNIZED : syntax0;
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public int getSyntaxValue() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
    }

    @Override  // com.google.protobuf.EnumOrBuilder
    public boolean hasSourceContext() {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public int hashCode() {
        if(this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int v = this.getEnumvalueCount() <= 0 ? ((0x30B + Enum.getDescriptor().hashCode()) * 37 + 1) * 53 : (((0x30B + Enum.getDescriptor().hashCode()) * 37 + 1) * 53 * 37 + 2) * 53 + this.getEnumvalueList().hashCode();
        if(this.getOptionsCount() > 0) {
            v = (v * 37 + 3) * 53 + this.getOptionsList().hashCode();
        }
        if(this.hasSourceContext()) {
            v = (v * 37 + 4) * 53 + this.getSourceContext().hashCode();
        }
        int v1 = ((v * 37 + 5) * 53 + this.syntax_) * 29 + this.unknownFields.hashCode();
        this.memoizedHashCode = v1;
        return v1;
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected FieldAccessorTable internalGetFieldAccessorTable() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
    }

    public static Builder newBuilder() {
        return Enum.DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Enum enum0) {
    }

    public Builder newBuilderForType() {
    }

    protected Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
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
    }

    public static Enum parseDelimitedFrom(InputStream inputStream0) throws IOException {
    }

    public static Enum parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Enum parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    public static Enum parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Enum parseFrom(CodedInputStream codedInputStream0) throws IOException {
    }

    public static Enum parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Enum parseFrom(InputStream inputStream0) throws IOException {
    }

    public static Enum parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Enum parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
    }

    public static Enum parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Enum parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public static Enum parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        return (Enum)Enum.PARSER.parseFrom(arr_b, extensionRegistryLite0);
    }

    public static Parser parser() {
    }

    public Builder toBuilder() {
    }

    @Override  // com.google.protobuf.Message
    public com.google.protobuf.Message.Builder toBuilder() {
        return this.toBuilder();
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder toBuilder() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
    }

    final class com.google.protobuf.Enum.1 extends AbstractParser {
        public Enum parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return new Enum(codedInputStream0, extensionRegistryLite0, null);
        }

        @Override  // com.google.protobuf.Parser
        public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }
    }

}

