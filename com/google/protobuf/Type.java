package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Type extends GeneratedMessageV3 implements TypeOrBuilder {
    public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements TypeOrBuilder {
        private int bitField0_;
        private RepeatedFieldBuilderV3 fieldsBuilder_;
        private List fields_;
        private Object name_;
        private LazyStringList oneofs_;
        private RepeatedFieldBuilderV3 optionsBuilder_;
        private List options_;
        private SingleFieldBuilderV3 sourceContextBuilder_;
        private SourceContext sourceContext_;
        private int syntax_;

        private Builder() {
        }

        private Builder(BuilderParent generatedMessageV3$BuilderParent0) {
            super(generatedMessageV3$BuilderParent0);
            this.name_ = "";
            this.fields_ = Collections.emptyList();
            this.oneofs_ = LazyStringArrayList.EMPTY;
            this.options_ = Collections.emptyList();
            this.syntax_ = 0;
            this.maybeForceBuilderInitialization();
        }

        Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.Type.1 type$10) {
            this(generatedMessageV3$BuilderParent0);
        }

        Builder(com.google.protobuf.Type.1 type$10) {
        }

        public Builder addAllFields(Iterable iterable0) {
        }

        public Builder addAllOneofs(Iterable iterable0) {
        }

        public Builder addAllOptions(Iterable iterable0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.optionsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.ensureOptionsIsMutable();
                com.google.protobuf.AbstractMessageLite.Builder.addAll(iterable0, this.options_);
                this.onChanged();
                return this;
            }
            repeatedFieldBuilderV30.addAllMessages(iterable0);
            return this;
        }

        public Builder addFields(int v, com.google.protobuf.Field.Builder field$Builder0) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.fieldsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.ensureFieldsIsMutable();
                this.fields_.add(v, field$Builder0.build());
                this.onChanged();
                return this;
            }
            repeatedFieldBuilderV30.addMessage(v, field$Builder0.build());
            return this;
        }

        public Builder addFields(int v, Field field0) {
        }

        public Builder addFields(com.google.protobuf.Field.Builder field$Builder0) {
        }

        public Builder addFields(Field field0) {
        }

        public com.google.protobuf.Field.Builder addFieldsBuilder() {
        }

        public com.google.protobuf.Field.Builder addFieldsBuilder(int v) {
        }

        public Builder addOneofs(String s) {
            if(s != null) {
                this.ensureOneofsIsMutable();
                this.oneofs_.add(s);
                this.onChanged();
                return this;
            }
            throw new NullPointerException();
        }

        public Builder addOneofsBytes(ByteString byteString0) {
            if(byteString0 != null) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString0);
                this.ensureOneofsIsMutable();
                this.oneofs_.add(byteString0);
                this.onChanged();
                return this;
            }
            throw new NullPointerException();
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
        }

        public com.google.protobuf.Option.Builder addOptionsBuilder() {
        }

        public com.google.protobuf.Option.Builder addOptionsBuilder(int v) {
            return (com.google.protobuf.Option.Builder)this.getOptionsFieldBuilder().addBuilder(v, Option.getDefaultInstance());
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            return (Builder)super.addRepeatedField(descriptors$FieldDescriptor0, object0);
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message build() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite build() {
            return this.build();
        }

        public Type build() {
        }

        @Override  // com.google.protobuf.Message$Builder
        public Message buildPartial() {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public MessageLite buildPartial() {
        }

        public Type buildPartial() {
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

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            return this.clearField(descriptors$FieldDescriptor0);
        }

        public Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        public Builder clearFields() {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.fieldsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.fields_ = Collections.emptyList();
                this.bitField0_ &= -2;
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
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            return this.clearOneof(descriptors$OneofDescriptor0);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        public Builder clearOneofs() {
        }

        public Builder clearOptions() {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.optionsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.options_ = Collections.emptyList();
                this.bitField0_ &= -5;
                this.onChanged();
                return this;
            }
            repeatedFieldBuilderV30.clear();
            return this;
        }

        public Builder clearSourceContext() {
            if(this.sourceContextBuilder_ == null) {
                this.sourceContext_ = null;
                this.onChanged();
                return this;
            }
            this.sourceContext_ = null;
            this.sourceContextBuilder_ = null;
            return this;
        }

        public Builder clearSyntax() {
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
            return this.clone();
        }

        private void ensureFieldsIsMutable() {
            if((this.bitField0_ & 1) == 0) {
                this.fields_ = new ArrayList(this.fields_);
                this.bitField0_ |= 1;
            }
        }

        private void ensureOneofsIsMutable() {
        }

        private void ensureOptionsIsMutable() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        public Type getDefaultInstanceForType() {
        }

        public static final Descriptor getDescriptor() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
        public Descriptor getDescriptorForType() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public Field getFields(int v) {
        }

        public com.google.protobuf.Field.Builder getFieldsBuilder(int v) {
        }

        public List getFieldsBuilderList() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public int getFieldsCount() {
        }

        private RepeatedFieldBuilderV3 getFieldsFieldBuilder() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public List getFieldsList() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public FieldOrBuilder getFieldsOrBuilder(int v) {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public List getFieldsOrBuilderList() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public String getName() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public ByteString getNameBytes() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public String getOneofs(int v) {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public ByteString getOneofsBytes(int v) {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public int getOneofsCount() {
            return this.oneofs_.size();
        }

        public ProtocolStringList getOneofsList() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public List getOneofsList() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public Option getOptions(int v) {
        }

        public com.google.protobuf.Option.Builder getOptionsBuilder(int v) {
            return (com.google.protobuf.Option.Builder)this.getOptionsFieldBuilder().getBuilder(v);
        }

        public List getOptionsBuilderList() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public int getOptionsCount() {
            return this.optionsBuilder_ == null ? this.options_.size() : this.optionsBuilder_.getCount();
        }

        private RepeatedFieldBuilderV3 getOptionsFieldBuilder() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public List getOptionsList() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public OptionOrBuilder getOptionsOrBuilder(int v) {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public List getOptionsOrBuilderList() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public SourceContext getSourceContext() {
        }

        public com.google.protobuf.SourceContext.Builder getSourceContextBuilder() {
        }

        private SingleFieldBuilderV3 getSourceContextFieldBuilder() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public SourceContextOrBuilder getSourceContextOrBuilder() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public Syntax getSyntax() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public int getSyntaxValue() {
        }

        @Override  // com.google.protobuf.TypeOrBuilder
        public boolean hasSourceContext() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        protected FieldAccessorTable internalGetFieldAccessorTable() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
        }

        private void maybeForceBuilderInitialization() {
            if(GeneratedMessageV3.alwaysUseFieldBuilders) {
                this.getFieldsFieldBuilder();
                this.getOptionsFieldBuilder();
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
            if((message0 instanceof Type)) {
                return this.mergeFrom(((Type)message0));
            }
            super.mergeFrom(message0);
            return this;
        }

        public Builder mergeFrom(Type type0) {
        }

        public Builder mergeSourceContext(SourceContext sourceContext0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public Builder removeFields(int v) {
        }

        public Builder removeOptions(int v) {
            RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.optionsBuilder_;
            if(repeatedFieldBuilderV30 == null) {
                this.ensureOptionsIsMutable();
                this.options_.remove(v);
                this.onChanged();
                return this;
            }
            repeatedFieldBuilderV30.remove(v);
            return this;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        }

        public Builder setFields(int v, com.google.protobuf.Field.Builder field$Builder0) {
        }

        public Builder setFields(int v, Field field0) {
        }

        public Builder setName(String s) {
        }

        public Builder setNameBytes(ByteString byteString0) {
        }

        public Builder setOneofs(int v, String s) {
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
            return this.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
        }

        public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
        }

        public Builder setSourceContext(com.google.protobuf.SourceContext.Builder sourceContext$Builder0) {
        }

        public Builder setSourceContext(SourceContext sourceContext0) {
            SingleFieldBuilderV3 singleFieldBuilderV30 = this.sourceContextBuilder_;
            if(singleFieldBuilderV30 == null) {
                if(sourceContext0 != null) {
                    this.sourceContext_ = sourceContext0;
                    this.onChanged();
                    return this;
                }
                throw new NullPointerException();
            }
            singleFieldBuilderV30.setMessage(sourceContext0);
            return this;
        }

        public Builder setSyntax(Syntax syntax0) {
        }

        public Builder setSyntaxValue(int v) {
            this.syntax_ = v;
            this.onChanged();
            return this;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3$Builder
        public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }

        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
        }
    }

    private static final Type DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER;
    public static final int NAME_FIELD_NUMBER;
    public static final int ONEOFS_FIELD_NUMBER;
    public static final int OPTIONS_FIELD_NUMBER;
    private static final Parser PARSER;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER;
    public static final int SYNTAX_FIELD_NUMBER;
    private List fields_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private LazyStringList oneofs_;
    private List options_;
    private static final long serialVersionUID;
    private SourceContext sourceContext_;
    private int syntax_;

    static {
    }

    private Type() {
    }

    private Type(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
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
                            this.name_ = codedInputStream0.readStringRequireUtf8();
                            continue;
                        }
                        case 18: {
                            goto label_14;
                        }
                        case 26: {
                            goto label_19;
                        }
                        case 34: {
                            goto label_25;
                        }
                        case 42: {
                            goto label_30;
                        }
                        case 0x30: {
                            this.syntax_ = codedInputStream0.readEnum();
                            continue;
                        }
                    }
                    if(this.parseUnknownField(codedInputStream0, unknownFieldSet$Builder0, extensionRegistryLite0, v2)) {
                        continue;
                    }
                    v1 = 1;
                    continue;
                }
                catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                    throw invalidProtocolBufferException0.setUnfinishedMessage(this);
                }
                catch(IOException iOException0) {
                    throw new InvalidProtocolBufferException(iOException0).setUnfinishedMessage(this);
                }
                catch(Throwable throwable0) {
                    goto label_44;
                }
                continue;
                try {
                    try {
                    label_14:
                        if((v & 1) == 0) {
                            this.fields_ = new ArrayList();
                            v |= 1;
                        }
                        this.fields_.add(codedInputStream0.readMessage(Field.parser(), extensionRegistryLite0));
                        continue;
                    label_19:
                        String s = codedInputStream0.readStringRequireUtf8();
                        if((v & 2) == 0) {
                            this.oneofs_ = new LazyStringArrayList();
                            v |= 2;
                        }
                        this.oneofs_.add(s);
                        continue;
                    label_25:
                        if((v & 4) == 0) {
                            this.options_ = new ArrayList();
                            v |= 4;
                        }
                        this.options_.add(codedInputStream0.readMessage(Option.parser(), extensionRegistryLite0));
                        continue;
                    label_30:
                        com.google.protobuf.SourceContext.Builder sourceContext$Builder0 = this.sourceContext_ == null ? null : this.sourceContext_.toBuilder();
                        this.sourceContext_ = (SourceContext)codedInputStream0.readMessage(SourceContext.parser(), extensionRegistryLite0);
                        if(sourceContext$Builder0 == null) {
                            continue;
                        }
                        sourceContext$Builder0.mergeFrom(this.sourceContext_);
                        this.sourceContext_ = sourceContext$Builder0.buildPartial();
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
            label_44:
                if((v & 1) != 0) {
                    this.fields_ = Collections.unmodifiableList(this.fields_);
                }
                if((v & 2) != 0) {
                    this.oneofs_ = this.oneofs_.getUnmodifiableView();
                }
                if((v & 4) != 0) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                }
                this.unknownFields = unknownFieldSet$Builder0.build();
                throw throwable0;
            }
            if((v & 1) != 0) {
                this.fields_ = Collections.unmodifiableList(this.fields_);
            }
            if((v & 2) != 0) {
                this.oneofs_ = this.oneofs_.getUnmodifiableView();
            }
            if((v & 4) != 0) {
                this.options_ = Collections.unmodifiableList(this.options_);
            }
            this.unknownFields = unknownFieldSet$Builder0.build();
            return;
        }
        throw new NullPointerException();
    }

    Type(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.Type.1 type$10) throws InvalidProtocolBufferException {
    }

    private Type(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
    }

    Type(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.Type.1 type$10) {
        this(generatedMessageV3$Builder0);
    }

    static Object access$300(Type type0) {
    }

    static Object access$302(Type type0, Object object0) {
    }

    static List access$400(Type type0) {
    }

    static List access$402(Type type0, List list0) {
    }

    static LazyStringList access$500(Type type0) {
    }

    static LazyStringList access$502(Type type0, LazyStringList lazyStringList0) {
    }

    static List access$600(Type type0) {
    }

    static List access$602(Type type0, List list0) {
    }

    static SourceContext access$702(Type type0, SourceContext sourceContext0) {
    }

    static int access$800(Type type0) {
    }

    static int access$802(Type type0, int v) {
        type0.syntax_ = v;
        return v;
    }

    static Parser access$900() {
    }

    @Override  // com.google.protobuf.AbstractMessage
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Type)) {
            return super.equals(object0);
        }
        if(!this.getName().equals(((Type)object0).getName())) {
            return false;
        }
        if(!this.getFieldsList().equals(((Type)object0).getFieldsList())) {
            return false;
        }
        if(!this.getOneofsList().equals(((Type)object0).getOneofsList())) {
            return false;
        }
        if(!this.getOptionsList().equals(((Type)object0).getOptionsList())) {
            return false;
        }
        if(this.hasSourceContext() != ((Type)object0).hasSourceContext()) {
            return false;
        }
        if((this.hasSourceContext()) && !this.getSourceContext().equals(((Type)object0).getSourceContext())) {
            return false;
        }
        return this.syntax_ != ((Type)object0).syntax_ ? false : this.unknownFields.equals(((Type)object0).unknownFields);
    }

    public static Type getDefaultInstance() {
    }

    @Override  // com.google.protobuf.MessageOrBuilder
    public Message getDefaultInstanceForType() {
    }

    @Override  // com.google.protobuf.MessageLiteOrBuilder
    public MessageLite getDefaultInstanceForType() {
    }

    public Type getDefaultInstanceForType() {
    }

    public static final Descriptor getDescriptor() {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public Field getFields(int v) {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public int getFieldsCount() {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public List getFieldsList() {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public FieldOrBuilder getFieldsOrBuilder(int v) {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public List getFieldsOrBuilderList() {
        return this.fields_;
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public String getName() {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public ByteString getNameBytes() {
        Object object0 = this.name_;
        if((object0 instanceof String)) {
            ByteString byteString0 = ByteString.copyFromUtf8(((String)object0));
            this.name_ = byteString0;
            return byteString0;
        }
        return (ByteString)object0;
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public String getOneofs(int v) {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public ByteString getOneofsBytes(int v) {
        return this.oneofs_.getByteString(v);
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public int getOneofsCount() {
    }

    public ProtocolStringList getOneofsList() {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public List getOneofsList() {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public Option getOptions(int v) {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public int getOptionsCount() {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public List getOptionsList() {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public OptionOrBuilder getOptionsOrBuilder(int v) {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public List getOptionsOrBuilderList() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public Parser getParserForType() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    public int getSerializedSize() {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public SourceContext getSourceContext() {
        return this.sourceContext_ == null ? SourceContext.getDefaultInstance() : this.sourceContext_;
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public SourceContextOrBuilder getSourceContextOrBuilder() {
        return this.getSourceContext();
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public Syntax getSyntax() {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
    public int getSyntaxValue() {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
    }

    @Override  // com.google.protobuf.TypeOrBuilder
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
        return Type.DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Type type0) {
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

    public Builder newBuilderForType() {
    }

    protected Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
    }

    @Override  // com.google.protobuf.GeneratedMessageV3
    protected Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
    }

    public static Type parseDelimitedFrom(InputStream inputStream0) throws IOException {
        return (Type)GeneratedMessageV3.parseDelimitedWithIOException(Type.PARSER, inputStream0);
    }

    public static Type parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Type parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
    }

    public static Type parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        return (Type)Type.PARSER.parseFrom(byteString0, extensionRegistryLite0);
    }

    public static Type parseFrom(CodedInputStream codedInputStream0) throws IOException {
    }

    public static Type parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Type parseFrom(InputStream inputStream0) throws IOException {
        return (Type)GeneratedMessageV3.parseWithIOException(Type.PARSER, inputStream0);
    }

    public static Type parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    public static Type parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
    }

    public static Type parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Type parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
    }

    public static Type parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
    }

    public static Parser parser() {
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

    final class com.google.protobuf.Type.1 extends AbstractParser {
        public Type parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return new Type(codedInputStream0, extensionRegistryLite0, null);
        }

        @Override  // com.google.protobuf.Parser
        public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }
    }

}

