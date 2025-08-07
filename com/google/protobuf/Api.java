package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Api extends GeneratedMessageV3 implements ApiOrBuilder {
    public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements ApiOrBuilder {
        private int bitField0_;
        private RepeatedFieldBuilderV3 methodsBuilder_;
        private List methods_;
        private RepeatedFieldBuilderV3 mixinsBuilder_;
        private List mixins_;
        private Object name_;
        private RepeatedFieldBuilderV3 optionsBuilder_;
        private List options_;
        private SingleFieldBuilderV3 sourceContextBuilder_;
        private SourceContext sourceContext_;
        private int syntax_;
        private Object version_;

        private Builder() {
        }

        Builder(com.google.protobuf.Api.1 api$10) {
        }

        private Builder(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.Api.1 api$10) {
        }

        public Builder addAllMethods(Iterable iterable0) {
        }

        public Builder addAllMixins(Iterable iterable0) {
        }

        public Builder addAllOptions(Iterable iterable0) {
        }

        public Builder addMethods(int v, com.google.protobuf.Method.Builder method$Builder0) {
        }

        public Builder addMethods(int v, Method method0) {
        }

        public Builder addMethods(com.google.protobuf.Method.Builder method$Builder0) {
        }

        public Builder addMethods(Method method0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.methodsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                if(method0 != null) {
                    this.ensureMethodsIsMutable();
                    this.methods_.add(method0);
                    this.onChanged();
                    return this;
                }
                throw new NullPointerException();
            }
            repeatedFieldBuilderV30.addMessage(method0);
            return this;
        }

        public com.google.protobuf.Method.Builder addMethodsBuilder() {
            return (com.google.protobuf.Method.Builder)this.getMethodsFieldBuilder().addBuilder(Method.getDefaultInstance());
        }

        public com.google.protobuf.Method.Builder addMethodsBuilder(int v) {
            return (com.google.protobuf.Method.Builder)this.getMethodsFieldBuilder().addBuilder(v, Method.getDefaultInstance());
        }

        public Builder addMixins(int v, com.google.protobuf.Mixin.Builder mixin$Builder0) {
        }

        public Builder addMixins(int v, Mixin mixin0) {
        }

        public Builder addMixins(com.google.protobuf.Mixin.Builder mixin$Builder0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.mixinsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.ensureMixinsIsMutable();
                this.mixins_.add(mixin$Builder0.build());
                this.onChanged();
                return this;
            }
            repeatedFieldBuilderV30.addMessage(mixin$Builder0.build());
            return this;
        }

        public Builder addMixins(Mixin mixin0) {
        }

        public com.google.protobuf.Mixin.Builder addMixinsBuilder() {
            return (com.google.protobuf.Mixin.Builder)this.getMixinsFieldBuilder().addBuilder(Mixin.getDefaultInstance());
        }

        public com.google.protobuf.Mixin.Builder addMixinsBuilder(int v) {
        }

        public Builder addOptions(int v, com.google.protobuf.Option.Builder option$Builder0) {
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
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Api build() {
            Api api0 = this.buildPartial();
            if(api0.isInitialized()) {
                return api0;
            }
            throw Builder.newUninitializedMessageException(api0);
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message build() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
        }

        public Api buildPartial() {
            Api api0 = new Api(this, null);
            Api.access$302(api0, this.name_);
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.methodsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                if((this.bitField0_ & 1) != 0) {
                    this.methods_ = Collections.unmodifiableList(this.methods_);
                    this.bitField0_ &= -2;
                }
                Api.access$402(api0, this.methods_);
            }
            else {
                Api.access$402(api0, repeatedFieldBuilderV30.build());
            }
            RepeatedFieldBuilderV3 repeatedFieldBuilderV31 = this.optionsBuilder_;
            if(repeatedFieldBuilderV31 == null) {
                if((this.bitField0_ & 2) != 0) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                    this.bitField0_ &= -3;
                }
                Api.access$502(api0, this.options_);
            }
            else {
                Api.access$502(api0, repeatedFieldBuilderV31.build());
            }
            Api.access$602(api0, this.version_);
            SingleFieldBuilderV3 singleFieldBuilderV30 = this.sourceContextBuilder_;
            if(singleFieldBuilderV30 == null) {
                Api.access$702(api0, this.sourceContext_);
            }
            else {
                Api.access$702(api0, ((SourceContext)singleFieldBuilderV30.build()));
            }
            RepeatedFieldBuilderV3 repeatedFieldBuilderV32 = this.mixinsBuilder_;
            if(repeatedFieldBuilderV32 == null) {
                if((this.bitField0_ & 4) != 0) {
                    this.mixins_ = Collections.unmodifiableList(this.mixins_);
                    this.bitField0_ &= -5;
                }
                Api.access$802(api0, this.mixins_);
            }
            else {
                Api.access$802(api0, repeatedFieldBuilderV32.build());
            }
            Api.access$902(api0, this.syntax_);
            this.onBuilt();
            return api0;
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
            super.clear();
            this.name_ = "";
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.methodsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.methods_ = Collections.emptyList();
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
            this.version_ = "";
            if(this.sourceContextBuilder_ == null) {
                this.sourceContext_ = null;
            }
            else {
                this.sourceContext_ = null;
                this.sourceContextBuilder_ = null;
            }
            RepeatedFieldBuilderV3 repeatedFieldBuilderV32 = this.mixinsBuilder_;
            if(repeatedFieldBuilderV32 == null) {
                this.mixins_ = Collections.emptyList();
                this.bitField0_ &= -5;
            }
            else {
                repeatedFieldBuilderV32.clear();
            }
            this.syntax_ = 0;
            return this;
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

        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public Builder clearMethods() {
        }

        public Builder clearMixins() {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.mixinsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.mixins_ = Collections.emptyList();
                this.bitField0_ &= -5;
                this.onChanged();
                return this;
            }
            repeatedFieldBuilderV30.clear();
            return this;
        }

        public Builder clearName() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            return this.clearOneof(descriptors$OneofDescriptor0);
        }

        public Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            return this.clearOneof(descriptors$OneofDescriptor0);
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

        public Builder clearVersion() {
            this.version_ = "";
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

        private void ensureMethodsIsMutable() {
        }

        private void ensureMixinsIsMutable() {
        }

        private void ensureOptionsIsMutable() {
            if((this.bitField0_ & 2) == 0) {
                this.options_ = new ArrayList(this.options_);
                this.bitField0_ |= 2;
            }
        }

        public Api getDefaultInstanceForType() {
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

        @Override  // com.google.protobuf.ApiOrBuilder
        public Method getMethods(int v) {
        }

        public com.google.protobuf.Method.Builder getMethodsBuilder(int v) {
        }

        public List getMethodsBuilderList() {
            return this.getMethodsFieldBuilder().getBuilderList();
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public int getMethodsCount() {
        }

        private RepeatedFieldBuilderV3 getMethodsFieldBuilder() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public List getMethodsList() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public MethodOrBuilder getMethodsOrBuilder(int v) {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public List getMethodsOrBuilderList() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public Mixin getMixins(int v) {
        }

        public com.google.protobuf.Mixin.Builder getMixinsBuilder(int v) {
        }

        public List getMixinsBuilderList() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public int getMixinsCount() {
        }

        private RepeatedFieldBuilderV3 getMixinsFieldBuilder() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public List getMixinsList() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public MixinOrBuilder getMixinsOrBuilder(int v) {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public List getMixinsOrBuilderList() {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.mixinsBuilder_;
            return repeatedFieldBuilderV30 == null ? Collections.unmodifiableList(this.mixins_) : repeatedFieldBuilderV30.getMessageOrBuilderList();
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public String getName() {
            Object object0 = this.name_;
            if(!(object0 instanceof String)) {
                String s = ((ByteString)object0).toStringUtf8();
                this.name_ = s;
                return s;
            }
            return (String)object0;
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public ByteString getNameBytes() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public Option getOptions(int v) {
        }

        public com.google.protobuf.Option.Builder getOptionsBuilder(int v) {
        }

        public List getOptionsBuilderList() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public int getOptionsCount() {
        }

        private RepeatedFieldBuilderV3 getOptionsFieldBuilder() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public List getOptionsList() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public OptionOrBuilder getOptionsOrBuilder(int v) {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public List getOptionsOrBuilderList() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public SourceContext getSourceContext() {
        }

        public com.google.protobuf.SourceContext.Builder getSourceContextBuilder() {
        }

        private SingleFieldBuilderV3 getSourceContextFieldBuilder() {
            if(this.sourceContextBuilder_ == null) {
                this.sourceContextBuilder_ = new SingleFieldBuilderV3(this.getSourceContext(), this.getParentForChildren(), this.isClean());
                this.sourceContext_ = null;
            }
            return this.sourceContextBuilder_;
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public SourceContextOrBuilder getSourceContextOrBuilder() {
            SingleFieldBuilderV3 singleFieldBuilderV30 = this.sourceContextBuilder_;
            if(singleFieldBuilderV30 != null) {
                return (SourceContextOrBuilder)singleFieldBuilderV30.getMessageOrBuilder();
            }
            SourceContextOrBuilder sourceContextOrBuilder0 = this.sourceContext_;
            return sourceContextOrBuilder0 == null ? SourceContext.getDefaultInstance() : sourceContextOrBuilder0;
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public Syntax getSyntax() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public int getSyntaxValue() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public String getVersion() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public ByteString getVersionBytes() {
        }

        @Override  // com.google.protobuf.ApiOrBuilder
        public boolean hasSourceContext() {
            return this.sourceContextBuilder_ != null || this.sourceContext_ != null;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        protected FieldAccessorTable internalGetFieldAccessorTable() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
        }

        private void maybeForceBuilderInitialization() {
            if(GeneratedMessageV3.alwaysUseFieldBuilders) {
                this.getMethodsFieldBuilder();
                this.getOptionsFieldBuilder();
                this.getMixinsFieldBuilder();
            }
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

        public Builder mergeFrom(Api api0) {
        }

        public Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(Message message0) {
            if((message0 instanceof Api)) {
                return this.mergeFrom(((Api)message0));
            }
            super.mergeFrom(message0);
            return this;
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.AbstractMessage$Builder
        public com.google.protobuf.Message.Builder mergeFrom(Message message0) {
            return this.mergeFrom(message0);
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

        public Builder removeMethods(int v) {
        }

        public Builder removeMixins(int v) {
        }

        public Builder removeOptions(int v) {
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.setField(descriptors$FieldDescriptor0, object0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return this.setField(descriptors$FieldDescriptor0, object0);
        }

        public Builder setMethods(int v, com.google.protobuf.Method.Builder method$Builder0) {
        }

        public Builder setMethods(int v, Method method0) {
        }

        public Builder setMixins(int v, com.google.protobuf.Mixin.Builder mixin$Builder0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.mixinsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.ensureMixinsIsMutable();
                this.mixins_.set(v, mixin$Builder0.build());
                this.onChanged();
                return this;
            }
            repeatedFieldBuilderV30.setMessage(v, mixin$Builder0.build());
            return this;
        }

        public Builder setMixins(int v, Mixin mixin0) {
        }

        public Builder setName(String s) {
        }

        public Builder setNameBytes(ByteString byteString0) {
        }

        public Builder setOptions(int v, com.google.protobuf.Option.Builder option$Builder0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.optionsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.ensureOptionsIsMutable();
                this.options_.set(v, option$Builder0.build());
                this.onChanged();
                return this;
            }
            repeatedFieldBuilderV30.setMessage(v, option$Builder0.build());
            return this;
        }

        public Builder setOptions(int v, Option option0) {
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            return (Builder)super.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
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
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            return this.setUnknownFields(unknownFieldSet0);
        }

        public Builder setVersion(String s) {
        }

        public Builder setVersionBytes(ByteString byteString0) {
        }
    }

    private static final Api DEFAULT_INSTANCE;
    public static final int METHODS_FIELD_NUMBER;
    public static final int MIXINS_FIELD_NUMBER;
    public static final int NAME_FIELD_NUMBER;
    public static final int OPTIONS_FIELD_NUMBER;
    private static final Parser PARSER;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER;
    public static final int SYNTAX_FIELD_NUMBER;
    public static final int VERSION_FIELD_NUMBER;
    private byte memoizedIsInitialized;
    private List methods_;
    private List mixins_;
    private volatile Object name_;
    private List options_;
    private static final long serialVersionUID;
    private SourceContext sourceContext_;
    private int syntax_;
    private volatile Object version_;

    static {
    }

    private Api() {
    }

    private Api(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    Api(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.Api.1 api$10) throws InvalidProtocolBufferException {
        this(codedInputStream0, extensionRegistryLite0);
    }

    private Api(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
    }

    Api(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.Api.1 api$10) {
    }

    static Parser access$1000() {
    }

    static Object access$300(Api api0) {
    }

    static Object access$302(Api api0, Object object0) {
    }

    static List access$400(Api api0) {
    }

    static List access$402(Api api0, List list0) {
    }

    static List access$500(Api api0) {
        return api0.options_;
    }

    static List access$502(Api api0, List list0) {
        api0.options_ = list0;
        return list0;
    }

    static Object access$600(Api api0) {
    }

    static Object access$602(Api api0, Object object0) {
    }

    static SourceContext access$702(Api api0, SourceContext sourceContext0) {
    }

    static List access$800(Api api0) {
        return api0.mixins_;
    }

    static List access$802(Api api0, List list0) {
    }

    static int access$900(Api api0) {
    }

    static int access$902(Api api0, int v) {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean equals(Object object0) {
    }

    public static Api getDefaultInstance() {
    }

    public Api getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Message getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public MessageLite getDefaultInstanceForType() {
    }

    public static final Descriptor getDescriptor() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public Method getMethods(int v) {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public int getMethodsCount() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public List getMethodsList() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public MethodOrBuilder getMethodsOrBuilder(int v) {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public List getMethodsOrBuilderList() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public Mixin getMixins(int v) {
        return (Mixin)this.mixins_.get(v);
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public int getMixinsCount() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public List getMixinsList() {
        return this.mixins_;
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public MixinOrBuilder getMixinsOrBuilder(int v) {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public List getMixinsOrBuilderList() {
        return this.mixins_;
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public String getName() {
        Object object0 = this.name_;
        if((object0 instanceof String)) {
            return (String)object0;
        }
        String s = ((ByteString)object0).toStringUtf8();
        this.name_ = s;
        return s;
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public ByteString getNameBytes() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public Option getOptions(int v) {
        return (Option)this.options_.get(v);
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public int getOptionsCount() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public List getOptionsList() {
        return this.options_;
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public OptionOrBuilder getOptionsOrBuilder(int v) {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public List getOptionsOrBuilderList() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public Parser getParserForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public int getSerializedSize() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public SourceContext getSourceContext() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public SourceContextOrBuilder getSourceContextOrBuilder() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public Syntax getSyntax() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public int getSyntaxValue() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override  // com.google.protobuf.ApiOrBuilder
    public String getVersion() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public ByteString getVersionBytes() {
    }

    @Override  // com.google.protobuf.ApiOrBuilder
    public boolean hasSourceContext() {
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

    public static Builder newBuilder(Api api0) {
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
        return this.newBuilderForType(generatedMessageV3$BuilderParent0);
    }

    @Override  // com.google.protobuf.MessageLite
    public com.google.protobuf.MessageLite.Builder newBuilderForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
    }

    public static Api parseDelimitedFrom(InputStream inputStream0) throws IOException {
    }

    public static Api parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Api parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    public static Api parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Api parseFrom(CodedInputStream codedInputStream0) throws IOException {
    }

    public static Api parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Api parseFrom(InputStream inputStream0) throws IOException {
    }

    public static Api parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Api parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
    }

    public static Api parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        return (Api)Api.PARSER.parseFrom(byteBuffer0, extensionRegistryLite0);
    }

    public static Api parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public static Api parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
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
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
    }

    final class com.google.protobuf.Api.1 extends AbstractParser {
        public Api parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.Parser
        public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }
    }

}

