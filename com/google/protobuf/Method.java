package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class Method extends GeneratedMessageV3 implements MethodOrBuilder {
    public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements MethodOrBuilder {
        private int bitField0_;
        private Object name_;
        private RepeatedFieldBuilderV3 optionsBuilder_;
        private List options_;
        private boolean requestStreaming_;
        private Object requestTypeUrl_;
        private boolean responseStreaming_;
        private Object responseTypeUrl_;
        private int syntax_;

        private Builder() {
        }

        private Builder(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.Method.1 method$10) {
        }

        Builder(com.google.protobuf.Method.1 method$10) {
        }

        public Builder addAllOptions(Iterable iterable0) {
        }

        public Builder addOptions(int v, com.google.protobuf.Option.Builder option$Builder0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.optionsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.ensureOptionsIsMutable();
                this.options_.add(v, option$Builder0.build());
                this.onChanged();
                return this;
            }
            repeatedFieldBuilderV30.addMessage(v, option$Builder0.build());
            return this;
        }

        public Builder addOptions(int v, Option option0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.optionsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                if(option0 != null) {
                    this.ensureOptionsIsMutable();
                    this.options_.add(v, option0);
                    this.onChanged();
                    return this;
                }
                throw new NullPointerException();
            }
            repeatedFieldBuilderV30.addMessage(v, option0);
            return this;
        }

        public Builder addOptions(com.google.protobuf.Option.Builder option$Builder0) {
        }

        public Builder addOptions(Option option0) {
        }

        public com.google.protobuf.Option.Builder addOptionsBuilder() {
            return (com.google.protobuf.Option.Builder)this.getOptionsFieldBuilder().addBuilder(Option.getDefaultInstance());
        }

        public com.google.protobuf.Option.Builder addOptionsBuilder(int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.addRepeatedField(descriptors$FieldDescriptor0, object0);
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
            return this.build();
        }

        public Method build() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message buildPartial() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite buildPartial() {
        }

        public Method buildPartial() {
            Method method0 = new Method(this, null);
            Method.access$302(method0, this.name_);
            Method.access$402(method0, this.requestTypeUrl_);
            Method.access$502(method0, this.requestStreaming_);
            Method.access$602(method0, this.responseTypeUrl_);
            method0.responseStreaming_ = this.responseStreaming_;
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.optionsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                if((this.bitField0_ & 1) != 0) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                    this.bitField0_ &= -2;
                }
                Method.access$802(method0, this.options_);
            }
            else {
                Method.access$802(method0, repeatedFieldBuilderV30.build());
            }
            Method.access$902(method0, this.syntax_);
            this.onBuilt();
            return method0;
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
            return this.clear();
        }

        public Builder clear() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            return this.clearField(descriptors$FieldDescriptor0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            return this.clearField(descriptors$FieldDescriptor0);
        }

        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            return (Builder)super.clearField(descriptors$FieldDescriptor0);
        }

        public Builder clearName() {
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

        public Builder clearOptions() {
        }

        public Builder clearRequestStreaming() {
            this.requestStreaming_ = false;
            this.onChanged();
            return this;
        }

        public Builder clearRequestTypeUrl() {
        }

        public Builder clearResponseStreaming() {
        }

        public Builder clearResponseTypeUrl() {
            this.responseTypeUrl_ = Method.getDefaultInstance().getResponseTypeUrl();
            this.onChanged();
            return this;
        }

        public Builder clearSyntax() {
            this.syntax_ = 0;
            this.onChanged();
            return this;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clone() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessageLite.Builder clone() {
            return this.clone();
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

        private void ensureOptionsIsMutable() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
            return this.getDefaultInstanceForType();
        }

        public Method getDefaultInstanceForType() {
        }

        public static final Descriptor getDescriptor() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
        public Descriptor getDescriptorForType() {
            return ApiProto.internal_static_google_protobuf_Method_descriptor;
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public String getName() {
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public ByteString getNameBytes() {
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public Option getOptions(int v) {
        }

        public com.google.protobuf.Option.Builder getOptionsBuilder(int v) {
        }

        public List getOptionsBuilderList() {
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public int getOptionsCount() {
        }

        private RepeatedFieldBuilderV3 getOptionsFieldBuilder() {
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public List getOptionsList() {
            return this.optionsBuilder_ == null ? Collections.unmodifiableList(this.options_) : this.optionsBuilder_.getMessageList();
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public OptionOrBuilder getOptionsOrBuilder(int v) {
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public List getOptionsOrBuilderList() {
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public boolean getRequestStreaming() {
            return this.requestStreaming_;
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public String getRequestTypeUrl() {
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public ByteString getRequestTypeUrlBytes() {
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public boolean getResponseStreaming() {
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public String getResponseTypeUrl() {
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public ByteString getResponseTypeUrlBytes() {
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public Syntax getSyntax() {
        }

        @Override  // com.google.protobuf.MethodOrBuilder
        public int getSyntaxValue() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        protected FieldAccessorTable internalGetFieldAccessorTable() {
            return ApiProto.internal_static_google_protobuf_Method_fieldAccessorTable.ensureFieldAccessorsInitialized(Method.class, Builder.class);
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

        public Builder mergeFrom(Method method0) {
            if(method0 == Method.getDefaultInstance()) {
                return this;
            }
            if(!method0.getName().isEmpty()) {
                this.name_ = Method.access$300(method0);
                this.onChanged();
            }
            if(!method0.getRequestTypeUrl().isEmpty()) {
                this.requestTypeUrl_ = Method.access$400(method0);
                this.onChanged();
            }
            if(method0.getRequestStreaming()) {
                this.setRequestStreaming(method0.getRequestStreaming());
            }
            if(!method0.getResponseTypeUrl().isEmpty()) {
                this.responseTypeUrl_ = Method.access$600(method0);
                this.onChanged();
            }
            if(method0.getResponseStreaming()) {
                this.setResponseStreaming(method0.getResponseStreaming());
            }
            if(this.optionsBuilder_ != null) {
                if(!Method.access$800(method0).isEmpty()) {
                    if(this.optionsBuilder_.isEmpty()) {
                        this.optionsBuilder_.dispose();
                        RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = null;
                        this.optionsBuilder_ = null;
                        this.options_ = Method.access$800(method0);
                        this.bitField0_ &= -2;
                        if(GeneratedMessageV3.alwaysUseFieldBuilders) {
                            repeatedFieldBuilderV30 = this.getOptionsFieldBuilder();
                        }
                        this.optionsBuilder_ = repeatedFieldBuilderV30;
                    }
                    else {
                        this.optionsBuilder_.addAllMessages(Method.access$800(method0));
                    }
                }
            }
            else if(!Method.access$800(method0).isEmpty()) {
                if(this.options_.isEmpty()) {
                    this.options_ = Method.access$800(method0);
                    this.bitField0_ &= -2;
                }
                else {
                    this.ensureOptionsIsMutable();
                    this.options_.addAll(Method.access$800(method0));
                }
                this.onChanged();
            }
            if(Method.access$900(method0) != 0) {
                this.setSyntaxValue(method0.getSyntaxValue());
            }
            this.mergeUnknownFields(method0.unknownFields);
            this.onChanged();
            return this;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.mergeUnknownFields(unknownFieldSet0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.mergeUnknownFields(unknownFieldSet0);
        }

        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder removeOptions(int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.setField(descriptors$FieldDescriptor0, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder setName(String s) {
            if(s != null) {
                this.name_ = s;
                this.onChanged();
                return this;
            }
            throw new NullPointerException();
        }

        public Builder setNameBytes(ByteString byteString0) {
            if(byteString0 != null) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString0);
                this.name_ = byteString0;
                this.onChanged();
                return this;
            }
            throw new NullPointerException();
        }

        public Builder setOptions(int v, com.google.protobuf.Option.Builder option$Builder0) {
        }

        public Builder setOptions(int v, Option option0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public Builder setRequestStreaming(boolean z) {
        }

        public Builder setRequestTypeUrl(String s) {
        }

        public Builder setRequestTypeUrlBytes(ByteString byteString0) {
        }

        public Builder setResponseStreaming(boolean z) {
            this.responseStreaming_ = z;
            this.onChanged();
            return this;
        }

        public Builder setResponseTypeUrl(String s) {
        }

        public Builder setResponseTypeUrlBytes(ByteString byteString0) {
        }

        public Builder setSyntax(Syntax syntax0) {
        }

        public Builder setSyntaxValue(int v) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return (Builder)super.setUnknownFields(unknownFieldSet0);
        }
    }

    private static final Method DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER;
    public static final int OPTIONS_FIELD_NUMBER;
    private static final Parser PARSER;
    public static final int REQUEST_STREAMING_FIELD_NUMBER;
    public static final int REQUEST_TYPE_URL_FIELD_NUMBER;
    public static final int RESPONSE_STREAMING_FIELD_NUMBER;
    public static final int RESPONSE_TYPE_URL_FIELD_NUMBER;
    public static final int SYNTAX_FIELD_NUMBER;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private List options_;
    private boolean requestStreaming_;
    private volatile Object requestTypeUrl_;
    private boolean responseStreaming_;
    private volatile Object responseTypeUrl_;
    private static final long serialVersionUID;
    private int syntax_;

    static {
    }

    private Method() {
    }

    private Method(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    Method(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.Method.1 method$10) throws InvalidProtocolBufferException {
    }

    private Method(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
    }

    Method(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.Method.1 method$10) {
        this(generatedMessageV3$Builder0);
    }

    static Parser access$1000() {
    }

    static Object access$300(Method method0) {
    }

    static Object access$302(Method method0, Object object0) {
    }

    static Object access$400(Method method0) {
    }

    static Object access$402(Method method0, Object object0) {
    }

    static boolean access$502(Method method0, boolean z) {
    }

    static Object access$600(Method method0) {
    }

    static Object access$602(Method method0, Object object0) {
    }

    static List access$800(Method method0) {
    }

    static List access$802(Method method0, List list0) {
    }

    static int access$900(Method method0) {
    }

    static int access$902(Method method0, int v) {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean equals(Object object0) {
    }

    public static Method getDefaultInstance() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Message getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public MessageLite getDefaultInstanceForType() {
    }

    public Method getDefaultInstanceForType() {
    }

    public static final Descriptor getDescriptor() {
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public String getName() {
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public ByteString getNameBytes() {
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public Option getOptions(int v) {
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public int getOptionsCount() {
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public List getOptionsList() {
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public OptionOrBuilder getOptionsOrBuilder(int v) {
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public List getOptionsOrBuilderList() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public Parser getParserForType() {
        return Method.PARSER;
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public boolean getRequestStreaming() {
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public String getRequestTypeUrl() {
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public ByteString getRequestTypeUrlBytes() {
        Object object0 = this.requestTypeUrl_;
        if((object0 instanceof String)) {
            ByteString byteString0 = ByteString.copyFromUtf8(((String)object0));
            this.requestTypeUrl_ = byteString0;
            return byteString0;
        }
        return (ByteString)object0;
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public boolean getResponseStreaming() {
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public String getResponseTypeUrl() {
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public ByteString getResponseTypeUrlBytes() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public int getSerializedSize() {
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public Syntax getSyntax() {
        Syntax syntax0 = Syntax.valueOf(this.syntax_);
        return syntax0 == null ? Syntax.UNRECOGNIZED : syntax0;
    }

    @Override  // com.google.protobuf.MethodOrBuilder
    public int getSyntaxValue() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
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

    public static Builder newBuilder(Method method0) {
        return Method.DEFAULT_INSTANCE.toBuilder().mergeFrom(method0);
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
        return Method.newBuilder();
    }

    protected Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
        return new Method();
    }

    public static Method parseDelimitedFrom(InputStream inputStream0) throws IOException {
    }

    public static Method parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Method parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    public static Method parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Method parseFrom(CodedInputStream codedInputStream0) throws IOException {
        return (Method)GeneratedMessageV3.parseWithIOException(Method.PARSER, codedInputStream0);
    }

    public static Method parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        return (Method)GeneratedMessageV3.parseWithIOException(Method.PARSER, codedInputStream0, extensionRegistryLite0);
    }

    public static Method parseFrom(InputStream inputStream0) throws IOException {
    }

    public static Method parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Method parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
    }

    public static Method parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Method parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public static Method parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Parser parser() {
        return Method.PARSER;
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

    final class com.google.protobuf.Method.1 extends AbstractParser {
        public Method parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return new Method(codedInputStream0, extensionRegistryLite0, null);
        }

        @Override  // com.google.protobuf.Parser
        public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }
    }

}

