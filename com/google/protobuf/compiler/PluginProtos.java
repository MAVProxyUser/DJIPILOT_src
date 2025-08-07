package com.google.protobuf.compiler;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.DescriptorProtos.FileDescriptorProto;
import com.google.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder;
import com.google.protobuf.Descriptors.Descriptor;
import com.google.protobuf.Descriptors.FieldDescriptor;
import com.google.protobuf.Descriptors.FileDescriptor;
import com.google.protobuf.Descriptors.OneofDescriptor;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3.BuilderParent;
import com.google.protobuf.GeneratedMessageV3.FieldAccessorTable;
import com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.LazyStringList;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class PluginProtos {
    public static final class CodeGeneratorRequest extends GeneratedMessageV3 implements CodeGeneratorRequestOrBuilder {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements CodeGeneratorRequestOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3 compilerVersionBuilder_;
            private Version compilerVersion_;
            private LazyStringList fileToGenerate_;
            private Object parameter_;
            private RepeatedFieldBuilderV3 protoFileBuilder_;
            private List protoFile_;

            private Builder() {
            }

            private Builder(BuilderParent generatedMessageV3$BuilderParent0) {
            }

            Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) {
            }

            Builder(com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) {
            }

            public Builder addAllFileToGenerate(Iterable iterable0) {
                this.ensureFileToGenerateIsMutable();
                com.google.protobuf.AbstractMessageLite.Builder.addAll(iterable0, this.fileToGenerate_);
                this.onChanged();
                return this;
            }

            public Builder addAllProtoFile(Iterable iterable0) {
            }

            public Builder addFileToGenerate(String s) {
                if(s != null) {
                    this.ensureFileToGenerateIsMutable();
                    this.fileToGenerate_.add(s);
                    this.onChanged();
                    return this;
                }
                throw new NullPointerException();
            }

            public Builder addFileToGenerateBytes(ByteString byteString0) {
            }

            public Builder addProtoFile(int v, com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder descriptorProtos$FileDescriptorProto$Builder0) {
            }

            public Builder addProtoFile(int v, FileDescriptorProto descriptorProtos$FileDescriptorProto0) {
            }

            public Builder addProtoFile(com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder descriptorProtos$FileDescriptorProto$Builder0) {
            }

            public Builder addProtoFile(FileDescriptorProto descriptorProtos$FileDescriptorProto0) {
                RepeatedFieldBuilderV3 repeatedFieldBuilderV30 = this.protoFileBuilder_;
                if(repeatedFieldBuilderV30 == null) {
                    if(descriptorProtos$FileDescriptorProto0 != null) {
                        this.ensureProtoFileIsMutable();
                        this.protoFile_.add(descriptorProtos$FileDescriptorProto0);
                        this.onChanged();
                        return this;
                    }
                    throw new NullPointerException();
                }
                repeatedFieldBuilderV30.addMessage(descriptorProtos$FileDescriptorProto0);
                return this;
            }

            public com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder addProtoFileBuilder() {
            }

            public com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder addProtoFileBuilder(int v) {
                return (com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder)this.getProtoFileFieldBuilder().addBuilder(v, FileDescriptorProto.getDefaultInstance());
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

            public CodeGeneratorRequest build() {
            }

            @Override  // com.google.protobuf.Message$Builder
            public Message buildPartial() {
            }

            @Override  // com.google.protobuf.MessageLite$Builder
            public MessageLite buildPartial() {
                return this.buildPartial();
            }

            public CodeGeneratorRequest buildPartial() {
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

            public Builder clearCompilerVersion() {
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

            public Builder clearFileToGenerate() {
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
                return (Builder)super.clearOneof(descriptors$OneofDescriptor0);
            }

            public Builder clearParameter() {
            }

            public Builder clearProtoFile() {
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
                return (Builder)super.clone();
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public Object clone() throws CloneNotSupportedException {
            }

            private void ensureFileToGenerateIsMutable() {
            }

            private void ensureProtoFileIsMutable() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public Version getCompilerVersion() {
                SingleFieldBuilderV3 singleFieldBuilderV30 = this.compilerVersionBuilder_;
                if(singleFieldBuilderV30 == null) {
                    return this.compilerVersion_ == null ? Version.getDefaultInstance() : this.compilerVersion_;
                }
                return (Version)singleFieldBuilderV30.getMessage();
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder getCompilerVersionBuilder() {
                this.bitField0_ |= 8;
                this.onChanged();
                return (com.google.protobuf.compiler.PluginProtos.Version.Builder)this.getCompilerVersionFieldBuilder().getBuilder();
            }

            private SingleFieldBuilderV3 getCompilerVersionFieldBuilder() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public VersionOrBuilder getCompilerVersionOrBuilder() {
            }

            @Override  // com.google.protobuf.MessageOrBuilder
            public Message getDefaultInstanceForType() {
                return this.getDefaultInstanceForType();
            }

            @Override  // com.google.protobuf.MessageLiteOrBuilder
            public MessageLite getDefaultInstanceForType() {
            }

            public CodeGeneratorRequest getDefaultInstanceForType() {
            }

            public static final Descriptor getDescriptor() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
            public Descriptor getDescriptorForType() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public String getFileToGenerate(int v) {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public ByteString getFileToGenerateBytes(int v) {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public int getFileToGenerateCount() {
            }

            public ProtocolStringList getFileToGenerateList() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public List getFileToGenerateList() {
                return this.getFileToGenerateList();
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public String getParameter() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public ByteString getParameterBytes() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public FileDescriptorProto getProtoFile(int v) {
            }

            public com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder getProtoFileBuilder(int v) {
            }

            public List getProtoFileBuilderList() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public int getProtoFileCount() {
            }

            private RepeatedFieldBuilderV3 getProtoFileFieldBuilder() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public List getProtoFileList() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public FileDescriptorProtoOrBuilder getProtoFileOrBuilder(int v) {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public List getProtoFileOrBuilderList() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public boolean hasCompilerVersion() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
            public boolean hasParameter() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public FieldAccessorTable internalGetFieldAccessorTable() {
                return PluginProtos.access$1400().ensureFieldAccessorsInitialized(CodeGeneratorRequest.class, Builder.class);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                for(int v = 0; v < this.getProtoFileCount(); ++v) {
                    if(!this.getProtoFile(v).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            private void maybeForceBuilderInitialization() {
            }

            public Builder mergeCompilerVersion(Version pluginProtos$Version0) {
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
                return this.mergeFrom(message0);
            }

            @Override  // com.google.protobuf.AbstractMessage$Builder
            public com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            }

            public Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            }

            public Builder mergeFrom(Message message0) {
            }

            public Builder mergeFrom(CodeGeneratorRequest pluginProtos$CodeGeneratorRequest0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
                return this.mergeUnknownFields(unknownFieldSet0);
            }

            public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }

            public Builder removeProtoFile(int v) {
            }

            public Builder setCompilerVersion(com.google.protobuf.compiler.PluginProtos.Version.Builder pluginProtos$Version$Builder0) {
            }

            public Builder setCompilerVersion(Version pluginProtos$Version0) {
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

            public Builder setFileToGenerate(int v, String s) {
            }

            public Builder setParameter(String s) {
            }

            public Builder setParameterBytes(ByteString byteString0) {
            }

            public Builder setProtoFile(int v, com.google.protobuf.DescriptorProtos.FileDescriptorProto.Builder descriptorProtos$FileDescriptorProto$Builder0) {
            }

            public Builder setProtoFile(int v, FileDescriptorProto descriptorProtos$FileDescriptorProto0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            }

            public Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
                return this.setUnknownFields(unknownFieldSet0);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
                return this.setUnknownFields(unknownFieldSet0);
            }

            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }
        }

        public static final int COMPILER_VERSION_FIELD_NUMBER;
        private static final CodeGeneratorRequest DEFAULT_INSTANCE;
        public static final int FILE_TO_GENERATE_FIELD_NUMBER;
        public static final int PARAMETER_FIELD_NUMBER;
        public static final Parser PARSER;
        public static final int PROTO_FILE_FIELD_NUMBER;
        private int bitField0_;
        private Version compilerVersion_;
        private LazyStringList fileToGenerate_;
        private byte memoizedIsInitialized;
        private volatile Object parameter_;
        private List protoFile_;
        private static final long serialVersionUID;

        static {
        }

        private CodeGeneratorRequest() {
        }

        private CodeGeneratorRequest(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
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
                            case 18: {
                                goto label_18;
                            }
                            case 26: {
                                goto label_22;
                            }
                            case 0x7A: {
                                goto label_29;
                            }
                        }
                        if(this.parseUnknownField(codedInputStream0, unknownFieldSet$Builder0, extensionRegistryLite0, v2)) {
                            continue;
                        }
                        v1 = 1;
                        continue;
                    label_12:
                        ByteString byteString0 = codedInputStream0.readBytes();
                        if((v & 1) == 0) {
                            this.fileToGenerate_ = new LazyStringArrayList();
                            v |= 1;
                        }
                        this.fileToGenerate_.add(byteString0);
                    }
                    catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                        throw invalidProtocolBufferException0.setUnfinishedMessage(this);
                    }
                    catch(IOException iOException0) {
                        throw new InvalidProtocolBufferException(iOException0).setUnfinishedMessage(this);
                    }
                    catch(Throwable throwable0) {
                        goto label_40;
                    }
                    continue;
                    try {
                        try {
                        label_18:
                            ByteString byteString1 = codedInputStream0.readBytes();
                            this.bitField0_ |= 1;
                            this.parameter_ = byteString1;
                            continue;
                        label_22:
                            com.google.protobuf.compiler.PluginProtos.Version.Builder pluginProtos$Version$Builder0 = (this.bitField0_ & 2) == 0 ? null : this.compilerVersion_.toBuilder();
                            this.compilerVersion_ = (Version)codedInputStream0.readMessage(Version.PARSER, extensionRegistryLite0);
                            if(pluginProtos$Version$Builder0 != null) {
                                pluginProtos$Version$Builder0.mergeFrom(this.compilerVersion_);
                                this.compilerVersion_ = pluginProtos$Version$Builder0.buildPartial();
                            }
                            this.bitField0_ |= 2;
                            continue;
                        label_29:
                            if((v & 4) == 0) {
                                this.protoFile_ = new ArrayList();
                                v |= 4;
                            }
                            this.protoFile_.add(codedInputStream0.readMessage(FileDescriptorProto.PARSER, extensionRegistryLite0));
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
                label_40:
                    if((v & 1) != 0) {
                        this.fileToGenerate_ = this.fileToGenerate_.getUnmodifiableView();
                    }
                    if((v & 4) != 0) {
                        this.protoFile_ = Collections.unmodifiableList(this.protoFile_);
                    }
                    this.unknownFields = unknownFieldSet$Builder0.build();
                    throw throwable0;
                }
                if((v & 1) != 0) {
                    this.fileToGenerate_ = this.fileToGenerate_.getUnmodifiableView();
                }
                if((v & 4) != 0) {
                    this.protoFile_ = Collections.unmodifiableList(this.protoFile_);
                }
                this.unknownFields = unknownFieldSet$Builder0.build();
                return;
            }
            throw new NullPointerException();
        }

        CodeGeneratorRequest(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) throws InvalidProtocolBufferException {
        }

        private CodeGeneratorRequest(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
        }

        CodeGeneratorRequest(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) {
            this(generatedMessageV3$Builder0);
        }

        // String Decryptor: 1 succeeded, 0 failed
        static boolean access$1700() {
            return CodeGeneratorRequest.alwaysUseFieldBuilders;
        }

        static LazyStringList access$1900(CodeGeneratorRequest pluginProtos$CodeGeneratorRequest0) {
        }

        static LazyStringList access$1902(CodeGeneratorRequest pluginProtos$CodeGeneratorRequest0, LazyStringList lazyStringList0) {
            pluginProtos$CodeGeneratorRequest0.fileToGenerate_ = lazyStringList0;
            return lazyStringList0;
        }

        static Object access$2000(CodeGeneratorRequest pluginProtos$CodeGeneratorRequest0) {
        }

        static Object access$2002(CodeGeneratorRequest pluginProtos$CodeGeneratorRequest0, Object object0) {
        }

        static List access$2100(CodeGeneratorRequest pluginProtos$CodeGeneratorRequest0) {
            return pluginProtos$CodeGeneratorRequest0.protoFile_;
        }

        static List access$2102(CodeGeneratorRequest pluginProtos$CodeGeneratorRequest0, List list0) {
        }

        static Version access$2202(CodeGeneratorRequest pluginProtos$CodeGeneratorRequest0, Version pluginProtos$Version0) {
            pluginProtos$CodeGeneratorRequest0.compilerVersion_ = pluginProtos$Version0;
            return pluginProtos$Version0;
        }

        static int access$2302(CodeGeneratorRequest pluginProtos$CodeGeneratorRequest0, int v) {
        }

        static boolean access$2400() {
            return CodeGeneratorRequest.alwaysUseFieldBuilders;
        }

        static UnknownFieldSet access$2500(CodeGeneratorRequest pluginProtos$CodeGeneratorRequest0) {
        }

        @Override  // com.google.protobuf.AbstractMessage
        public boolean equals(Object object0) {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public Version getCompilerVersion() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public VersionOrBuilder getCompilerVersionOrBuilder() {
        }

        public static CodeGeneratorRequest getDefaultInstance() {
            return CodeGeneratorRequest.DEFAULT_INSTANCE;
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        public CodeGeneratorRequest getDefaultInstanceForType() {
        }

        public static final Descriptor getDescriptor() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public String getFileToGenerate(int v) {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public ByteString getFileToGenerateBytes(int v) {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public int getFileToGenerateCount() {
        }

        public ProtocolStringList getFileToGenerateList() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public List getFileToGenerateList() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public String getParameter() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public ByteString getParameterBytes() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public Parser getParserForType() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public FileDescriptorProto getProtoFile(int v) {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public int getProtoFileCount() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public List getProtoFileList() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public FileDescriptorProtoOrBuilder getProtoFileOrBuilder(int v) {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public List getProtoFileOrBuilderList() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public int getSerializedSize() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public boolean hasCompilerVersion() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorRequestOrBuilder
        public boolean hasParameter() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override  // com.google.protobuf.AbstractMessage
        public int hashCode() {
            if(this.memoizedHashCode != 0) {
                return this.memoizedHashCode;
            }
            int v = this.getFileToGenerateCount() <= 0 ? 0x30B + CodeGeneratorRequest.getDescriptor().hashCode() : ((0x30B + CodeGeneratorRequest.getDescriptor().hashCode()) * 37 + 1) * 53 + this.getFileToGenerateList().hashCode();
            if(this.hasParameter()) {
                v = (v * 37 + 2) * 53 + this.getParameter().hashCode();
            }
            if(this.getProtoFileCount() > 0) {
                v = (v * 37 + 15) * 53 + this.getProtoFileList().hashCode();
            }
            if(this.hasCompilerVersion()) {
                v = (v * 37 + 3) * 53 + this.getCompilerVersion().hashCode();
            }
            int v1 = v * 29 + this.unknownFields.hashCode();
            this.memoizedHashCode = v1;
            return v1;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public FieldAccessorTable internalGetFieldAccessorTable() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
        }

        public static Builder newBuilder() {
        }

        public static Builder newBuilder(CodeGeneratorRequest pluginProtos$CodeGeneratorRequest0) {
        }

        @Override  // com.google.protobuf.Message
        public com.google.protobuf.Message.Builder newBuilderForType() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public com.google.protobuf.Message.Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        @Override  // com.google.protobuf.MessageLite
        public com.google.protobuf.MessageLite.Builder newBuilderForType() {
        }

        public Builder newBuilderForType() {
        }

        protected Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
            return new CodeGeneratorRequest();
        }

        public static CodeGeneratorRequest parseDelimitedFrom(InputStream inputStream0) throws IOException {
        }

        public static CodeGeneratorRequest parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public static CodeGeneratorRequest parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
        }

        public static CodeGeneratorRequest parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public static CodeGeneratorRequest parseFrom(CodedInputStream codedInputStream0) throws IOException {
            return (CodeGeneratorRequest)GeneratedMessageV3.parseWithIOException(CodeGeneratorRequest.PARSER, codedInputStream0);
        }

        public static CodeGeneratorRequest parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            return (CodeGeneratorRequest)GeneratedMessageV3.parseWithIOException(CodeGeneratorRequest.PARSER, codedInputStream0, extensionRegistryLite0);
        }

        public static CodeGeneratorRequest parseFrom(InputStream inputStream0) throws IOException {
        }

        public static CodeGeneratorRequest parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            return (CodeGeneratorRequest)GeneratedMessageV3.parseWithIOException(CodeGeneratorRequest.PARSER, inputStream0, extensionRegistryLite0);
        }

        public static CodeGeneratorRequest parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
            return (CodeGeneratorRequest)CodeGeneratorRequest.PARSER.parseFrom(byteBuffer0);
        }

        public static CodeGeneratorRequest parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public static CodeGeneratorRequest parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
        }

        public static CodeGeneratorRequest parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public static Parser parser() {
        }

        @Override  // com.google.protobuf.Message
        public com.google.protobuf.Message.Builder toBuilder() {
            return this.toBuilder();
        }

        @Override  // com.google.protobuf.MessageLite
        public com.google.protobuf.MessageLite.Builder toBuilder() {
        }

        public Builder toBuilder() {
            return this == CodeGeneratorRequest.DEFAULT_INSTANCE ? new Builder(null) : new Builder(null).mergeFrom(this);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
        }

        final class com.google.protobuf.compiler.PluginProtos.CodeGeneratorRequest.1 extends AbstractParser {
            public CodeGeneratorRequest parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            }

            @Override  // com.google.protobuf.Parser
            public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            }
        }

    }

    public interface CodeGeneratorRequestOrBuilder extends MessageOrBuilder {
        Version getCompilerVersion();

        VersionOrBuilder getCompilerVersionOrBuilder();

        String getFileToGenerate(int arg1);

        ByteString getFileToGenerateBytes(int arg1);

        int getFileToGenerateCount();

        List getFileToGenerateList();

        String getParameter();

        ByteString getParameterBytes();

        FileDescriptorProto getProtoFile(int arg1);

        int getProtoFileCount();

        List getProtoFileList();

        FileDescriptorProtoOrBuilder getProtoFileOrBuilder(int arg1);

        List getProtoFileOrBuilderList();

        boolean hasCompilerVersion();

        boolean hasParameter();
    }

    public static final class CodeGeneratorResponse extends GeneratedMessageV3 implements CodeGeneratorResponseOrBuilder {
        public static final class com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements CodeGeneratorResponseOrBuilder {
            private int bitField0_;
            private Object error_;
            private RepeatedFieldBuilderV3 fileBuilder_;
            private List file_;

            private com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder() {
            }

            private com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder(BuilderParent generatedMessageV3$BuilderParent0) {
            }

            com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) {
            }

            com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder(com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder addAllFile(Iterable iterable0) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder addFile(int v, com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder pluginProtos$CodeGeneratorResponse$File$Builder0) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder addFile(int v, File pluginProtos$CodeGeneratorResponse$File0) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder addFile(com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder pluginProtos$CodeGeneratorResponse$File$Builder0) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder addFile(File pluginProtos$CodeGeneratorResponse$File0) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder addFileBuilder() {
                return (com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder)this.getFileFieldBuilder().addBuilder(File.getDefaultInstance());
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder addFileBuilder(int v) {
                return (com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder)this.getFileFieldBuilder().addBuilder(v, File.getDefaultInstance());
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
                return this.addRepeatedField(descriptors$FieldDescriptor0, object0);
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            @Override  // com.google.protobuf.Message$Builder
            public Message build() {
            }

            @Override  // com.google.protobuf.MessageLite$Builder
            public MessageLite build() {
            }

            public CodeGeneratorResponse build() {
            }

            @Override  // com.google.protobuf.Message$Builder
            public Message buildPartial() {
            }

            @Override  // com.google.protobuf.MessageLite$Builder
            public MessageLite buildPartial() {
            }

            public CodeGeneratorResponse buildPartial() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.AbstractMessage.Builder clear() {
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

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder clear() {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder clearError() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
                return this.clearField(descriptors$FieldDescriptor0);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
                return (com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder)super.clearField(descriptors$FieldDescriptor0);
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder clearFile() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.AbstractMessage.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
                return this.clearOneof(descriptors$OneofDescriptor0);
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.AbstractMessage.Builder clone() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.AbstractMessageLite.Builder clone() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder clone() {
                return this.clone();
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder clone() {
                return this.clone();
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.MessageLite.Builder clone() {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder clone() {
                return (com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder)super.clone();
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public Object clone() throws CloneNotSupportedException {
                return this.clone();
            }

            private void ensureFileIsMutable() {
            }

            @Override  // com.google.protobuf.MessageOrBuilder
            public Message getDefaultInstanceForType() {
            }

            @Override  // com.google.protobuf.MessageLiteOrBuilder
            public MessageLite getDefaultInstanceForType() {
            }

            public CodeGeneratorResponse getDefaultInstanceForType() {
            }

            public static final Descriptor getDescriptor() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
            public Descriptor getDescriptorForType() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
            public String getError() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
            public ByteString getErrorBytes() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
            public File getFile(int v) {
                return this.fileBuilder_ == null ? ((File)this.file_.get(v)) : ((File)this.fileBuilder_.getMessage(v));
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder getFileBuilder(int v) {
            }

            public List getFileBuilderList() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
            public int getFileCount() {
            }

            private RepeatedFieldBuilderV3 getFileFieldBuilder() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
            public List getFileList() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
            public FileOrBuilder getFileOrBuilder(int v) {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
            public List getFileOrBuilderList() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
            public boolean hasError() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public FieldAccessorTable internalGetFieldAccessorTable() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                return true;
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

            @Override  // com.google.protobuf.AbstractMessage$Builder
            public com.google.protobuf.Message.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            }

            @Override  // com.google.protobuf.AbstractMessage$Builder
            public com.google.protobuf.Message.Builder mergeFrom(Message message0) {
                return this.mergeFrom(message0);
            }

            @Override  // com.google.protobuf.AbstractMessage$Builder
            public com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder mergeFrom(Message message0) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder mergeFrom(CodeGeneratorResponse pluginProtos$CodeGeneratorResponse0) {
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

            public final com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder removeFile(int v) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setError(String s) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setErrorBytes(ByteString byteString0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setFile(int v, com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder pluginProtos$CodeGeneratorResponse$File$Builder0) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setFile(int v, File pluginProtos$CodeGeneratorResponse$File0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
                return this.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }

            public final com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }
        }

        public static final class File extends GeneratedMessageV3 implements FileOrBuilder {
            public static final class com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements FileOrBuilder {
                private int bitField0_;
                private Object content_;
                private Object insertionPoint_;
                private Object name_;

                private com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder() {
                }

                private com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder(BuilderParent generatedMessageV3$BuilderParent0) {
                }

                com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) {
                }

                com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder(com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
                    return this.addRepeatedField(descriptors$FieldDescriptor0, object0);
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
                }

                @Override  // com.google.protobuf.Message$Builder
                public Message build() {
                }

                @Override  // com.google.protobuf.MessageLite$Builder
                public MessageLite build() {
                }

                public File build() {
                }

                @Override  // com.google.protobuf.Message$Builder
                public Message buildPartial() {
                    return this.buildPartial();
                }

                @Override  // com.google.protobuf.MessageLite$Builder
                public MessageLite buildPartial() {
                }

                public File buildPartial() {
                    File pluginProtos$CodeGeneratorResponse$File0 = new File(this, null);
                    int v = this.bitField0_;
                    int v1 = (v & 1) == 0 ? 0 : 1;
                    File.access$3502(pluginProtos$CodeGeneratorResponse$File0, this.name_);
                    if((v & 2) != 0) {
                        v1 |= 2;
                    }
                    File.access$3602(pluginProtos$CodeGeneratorResponse$File0, this.insertionPoint_);
                    if((v & 4) != 0) {
                        v1 |= 4;
                    }
                    pluginProtos$CodeGeneratorResponse$File0.content_ = this.content_;
                    File.access$3802(pluginProtos$CodeGeneratorResponse$File0, v1);
                    this.onBuilt();
                    return pluginProtos$CodeGeneratorResponse$File0;
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.AbstractMessage.Builder clear() {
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
                    return this.clear();
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clear() {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clearContent() {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clearInsertionPoint() {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clearName() {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.AbstractMessage.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.GeneratedMessageV3.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
                    return this.clearOneof(descriptors$OneofDescriptor0);
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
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

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clone() {
                    return (com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder)super.clone();
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public Object clone() throws CloneNotSupportedException {
                }

                @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
                public String getContent() {
                    Object object0 = this.content_;
                    if(!(object0 instanceof String)) {
                        String s = ((ByteString)object0).toStringUtf8();
                        if(((ByteString)object0).isValidUtf8()) {
                            this.content_ = s;
                        }
                        return s;
                    }
                    return (String)object0;
                }

                @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
                public ByteString getContentBytes() {
                }

                @Override  // com.google.protobuf.MessageOrBuilder
                public Message getDefaultInstanceForType() {
                }

                @Override  // com.google.protobuf.MessageLiteOrBuilder
                public MessageLite getDefaultInstanceForType() {
                }

                public File getDefaultInstanceForType() {
                    return File.getDefaultInstance();
                }

                public static final Descriptor getDescriptor() {
                    return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
                public Descriptor getDescriptorForType() {
                    return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
                }

                @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
                public String getInsertionPoint() {
                }

                @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
                public ByteString getInsertionPointBytes() {
                }

                @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
                public String getName() {
                    Object object0 = this.name_;
                    if(!(object0 instanceof String)) {
                        String s = ((ByteString)object0).toStringUtf8();
                        if(((ByteString)object0).isValidUtf8()) {
                            this.name_ = s;
                        }
                        return s;
                    }
                    return (String)object0;
                }

                @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
                public ByteString getNameBytes() {
                }

                @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
                public boolean hasContent() {
                }

                @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
                public boolean hasInsertionPoint() {
                    return (this.bitField0_ & 2) != 0;
                }

                @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
                public boolean hasName() {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public FieldAccessorTable internalGetFieldAccessorTable() {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageLiteOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                private void maybeForceBuilderInitialization() {
                }

                @Override  // com.google.protobuf.AbstractMessage$Builder
                public com.google.protobuf.AbstractMessage.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
                    return this.mergeFrom(codedInputStream0, extensionRegistryLite0);
                }

                @Override  // com.google.protobuf.AbstractMessage$Builder
                public com.google.protobuf.AbstractMessage.Builder mergeFrom(Message message0) {
                    return this.mergeFrom(message0);
                }

                @Override  // com.google.protobuf.AbstractMessage$Builder
                public com.google.protobuf.AbstractMessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
                    return this.mergeFrom(codedInputStream0, extensionRegistryLite0);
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

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
                    File pluginProtos$CodeGeneratorResponse$File2;
                    File pluginProtos$CodeGeneratorResponse$File1;
                    File pluginProtos$CodeGeneratorResponse$File0 = null;
                    try {
                        pluginProtos$CodeGeneratorResponse$File1 = (File)File.PARSER.parsePartialFrom(codedInputStream0, extensionRegistryLite0);
                        goto label_14;
                    }
                    catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                        try {
                            pluginProtos$CodeGeneratorResponse$File2 = (File)invalidProtocolBufferException0.getUnfinishedMessage();
                        }
                        catch(Throwable throwable0) {
                            goto label_11;
                        }
                        try {
                            throw invalidProtocolBufferException0.unwrapIOException();
                        }
                        catch(Throwable throwable0) {
                        }
                        pluginProtos$CodeGeneratorResponse$File0 = pluginProtos$CodeGeneratorResponse$File2;
                    }
                    catch(Throwable throwable0) {
                    }
                label_11:
                    if(pluginProtos$CodeGeneratorResponse$File0 != null) {
                        this.mergeFrom(pluginProtos$CodeGeneratorResponse$File0);
                    }
                    throw throwable0;
                label_14:
                    if(pluginProtos$CodeGeneratorResponse$File1 != null) {
                        this.mergeFrom(pluginProtos$CodeGeneratorResponse$File1);
                    }
                    return this;
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder mergeFrom(Message message0) {
                    if((message0 instanceof File)) {
                        return this.mergeFrom(((File)message0));
                    }
                    super.mergeFrom(message0);
                    return this;
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder mergeFrom(File pluginProtos$CodeGeneratorResponse$File0) {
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

                public final com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setContent(String s) {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setContentBytes(ByteString byteString0) {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
                    return this.setField(descriptors$FieldDescriptor0, object0);
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setInsertionPoint(String s) {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setInsertionPointBytes(ByteString byteString0) {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setName(String s) {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setNameBytes(ByteString byteString0) {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
                }

                public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
                }

                @Override  // com.google.protobuf.GeneratedMessageV3$Builder
                public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
                    return this.setUnknownFields(unknownFieldSet0);
                }

                public final com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
                }
            }

            public static final int CONTENT_FIELD_NUMBER;
            private static final File DEFAULT_INSTANCE;
            public static final int INSERTION_POINT_FIELD_NUMBER;
            public static final int NAME_FIELD_NUMBER;
            public static final Parser PARSER;
            private int bitField0_;
            private volatile Object content_;
            private volatile Object insertionPoint_;
            private byte memoizedIsInitialized;
            private volatile Object name_;
            private static final long serialVersionUID;

            static {
            }

            private File() {
            }

            private File(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            }

            File(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) throws InvalidProtocolBufferException {
            }

            private File(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
                super(generatedMessageV3$Builder0);
                this.memoizedIsInitialized = -1;
            }

            File(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) {
            }

            static boolean access$3300() {
            }

            static Object access$3500(File pluginProtos$CodeGeneratorResponse$File0) {
                return pluginProtos$CodeGeneratorResponse$File0.name_;
            }

            static Object access$3502(File pluginProtos$CodeGeneratorResponse$File0, Object object0) {
            }

            static Object access$3600(File pluginProtos$CodeGeneratorResponse$File0) {
            }

            static Object access$3602(File pluginProtos$CodeGeneratorResponse$File0, Object object0) {
            }

            static Object access$3700(File pluginProtos$CodeGeneratorResponse$File0) {
            }

            static int access$3802(File pluginProtos$CodeGeneratorResponse$File0, int v) {
                pluginProtos$CodeGeneratorResponse$File0.bitField0_ = v;
                return v;
            }

            static UnknownFieldSet access$3900(File pluginProtos$CodeGeneratorResponse$File0) {
                return pluginProtos$CodeGeneratorResponse$File0.unknownFields;
            }

            @Override  // com.google.protobuf.AbstractMessage
            public boolean equals(Object object0) {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
            public String getContent() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
            public ByteString getContentBytes() {
                Object object0 = this.content_;
                if((object0 instanceof String)) {
                    ByteString byteString0 = ByteString.copyFromUtf8(((String)object0));
                    this.content_ = byteString0;
                    return byteString0;
                }
                return (ByteString)object0;
            }

            public static File getDefaultInstance() {
            }

            @Override  // com.google.protobuf.MessageOrBuilder
            public Message getDefaultInstanceForType() {
                return this.getDefaultInstanceForType();
            }

            @Override  // com.google.protobuf.MessageLiteOrBuilder
            public MessageLite getDefaultInstanceForType() {
            }

            public File getDefaultInstanceForType() {
            }

            public static final Descriptor getDescriptor() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
            public String getInsertionPoint() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
            public ByteString getInsertionPointBytes() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
            public String getName() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
            public ByteString getNameBytes() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3
            public Parser getParserForType() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3
            public int getSerializedSize() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
            public boolean hasContent() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
            public boolean hasInsertionPoint() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponse$FileOrBuilder
            public boolean hasName() {
            }

            @Override  // com.google.protobuf.AbstractMessage
            public int hashCode() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3
            public FieldAccessorTable internalGetFieldAccessorTable() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
            }

            public static com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder newBuilder() {
            }

            public static com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder newBuilder(File pluginProtos$CodeGeneratorResponse$File0) {
            }

            @Override  // com.google.protobuf.Message
            public com.google.protobuf.Message.Builder newBuilderForType() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3
            public com.google.protobuf.Message.Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
            }

            @Override  // com.google.protobuf.MessageLite
            public com.google.protobuf.MessageLite.Builder newBuilderForType() {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder newBuilderForType() {
                return File.newBuilder();
            }

            protected com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
                return new File();
            }

            public static File parseDelimitedFrom(InputStream inputStream0) throws IOException {
            }

            public static File parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            }

            public static File parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
            }

            public static File parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            }

            public static File parseFrom(CodedInputStream codedInputStream0) throws IOException {
                return (File)GeneratedMessageV3.parseWithIOException(File.PARSER, codedInputStream0);
            }

            public static File parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            }

            public static File parseFrom(InputStream inputStream0) throws IOException {
                return (File)GeneratedMessageV3.parseWithIOException(File.PARSER, inputStream0);
            }

            public static File parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            }

            public static File parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
            }

            public static File parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
                return (File)File.PARSER.parseFrom(byteBuffer0, extensionRegistryLite0);
            }

            public static File parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
            }

            public static File parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
                return (File)File.PARSER.parseFrom(arr_b, extensionRegistryLite0);
            }

            public static Parser parser() {
            }

            @Override  // com.google.protobuf.Message
            public com.google.protobuf.Message.Builder toBuilder() {
                return this.toBuilder();
            }

            @Override  // com.google.protobuf.MessageLite
            public com.google.protobuf.MessageLite.Builder toBuilder() {
            }

            public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder toBuilder() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3
            public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
            }

            final class com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.1 extends AbstractParser {
                public File parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
                }

                @Override  // com.google.protobuf.Parser
                public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
                }
            }

        }

        public interface FileOrBuilder extends MessageOrBuilder {
            String getContent();

            ByteString getContentBytes();

            String getInsertionPoint();

            ByteString getInsertionPointBytes();

            String getName();

            ByteString getNameBytes();

            boolean hasContent();

            boolean hasInsertionPoint();

            boolean hasName();
        }

        private static final CodeGeneratorResponse DEFAULT_INSTANCE;
        public static final int ERROR_FIELD_NUMBER;
        public static final int FILE_FIELD_NUMBER;
        public static final Parser PARSER;
        private int bitField0_;
        private volatile Object error_;
        private List file_;
        private byte memoizedIsInitialized;
        private static final long serialVersionUID;

        static {
            CodeGeneratorResponse.DEFAULT_INSTANCE = new CodeGeneratorResponse();
            CodeGeneratorResponse.PARSER = new AbstractParser() {
                public CodeGeneratorResponse parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
                }

                @Override  // com.google.protobuf.Parser
                public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
                }
            };
        }

        private CodeGeneratorResponse() {
        }

        private CodeGeneratorResponse(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        CodeGeneratorResponse(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) throws InvalidProtocolBufferException {
            this(codedInputStream0, extensionRegistryLite0);
        }

        private CodeGeneratorResponse(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
        }

        CodeGeneratorResponse(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) {
        }

        static boolean access$4300() {
        }

        static Object access$4500(CodeGeneratorResponse pluginProtos$CodeGeneratorResponse0) {
        }

        static Object access$4502(CodeGeneratorResponse pluginProtos$CodeGeneratorResponse0, Object object0) {
        }

        static List access$4600(CodeGeneratorResponse pluginProtos$CodeGeneratorResponse0) {
            return pluginProtos$CodeGeneratorResponse0.file_;
        }

        static List access$4602(CodeGeneratorResponse pluginProtos$CodeGeneratorResponse0, List list0) {
        }

        static int access$4702(CodeGeneratorResponse pluginProtos$CodeGeneratorResponse0, int v) {
        }

        static boolean access$4800() {
        }

        static UnknownFieldSet access$4900(CodeGeneratorResponse pluginProtos$CodeGeneratorResponse0) {
            return pluginProtos$CodeGeneratorResponse0.unknownFields;
        }

        @Override  // com.google.protobuf.AbstractMessage
        public boolean equals(Object object0) {
        }

        public static CodeGeneratorResponse getDefaultInstance() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
            return this.getDefaultInstanceForType();
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        public CodeGeneratorResponse getDefaultInstanceForType() {
        }

        public static final Descriptor getDescriptor() {
            return PluginProtos.access$2700();
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
        public String getError() {
            Object object0 = this.error_;
            if((object0 instanceof String)) {
                return (String)object0;
            }
            String s = ((ByteString)object0).toStringUtf8();
            if(((ByteString)object0).isValidUtf8()) {
                this.error_ = s;
            }
            return s;
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
        public ByteString getErrorBytes() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
        public File getFile(int v) {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
        public int getFileCount() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
        public List getFileList() {
            return this.file_;
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
        public FileOrBuilder getFileOrBuilder(int v) {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
        public List getFileOrBuilderList() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public Parser getParserForType() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public int getSerializedSize() {
            int v = this.memoizedSize;
            if(v != -1) {
                return v;
            }
            int v2 = (this.bitField0_ & 1) == 0 ? 0 : GeneratedMessageV3.computeStringSize(1, this.error_);
            for(int v1 = 0; v1 < this.file_.size(); ++v1) {
                v2 += CodedOutputStream.computeMessageSize(15, ((MessageLite)this.file_.get(v1)));
            }
            int v3 = v2 + this.unknownFields.getSerializedSize();
            this.memoizedSize = v3;
            return v3;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$CodeGeneratorResponseOrBuilder
        public boolean hasError() {
        }

        @Override  // com.google.protobuf.AbstractMessage
        public int hashCode() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public FieldAccessorTable internalGetFieldAccessorTable() {
            return PluginProtos.access$2800().ensureFieldAccessorsInitialized(CodeGeneratorResponse.class, com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder.class);
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
        }

        public static com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder newBuilder() {
        }

        public static com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder newBuilder(CodeGeneratorResponse pluginProtos$CodeGeneratorResponse0) {
        }

        @Override  // com.google.protobuf.Message
        public com.google.protobuf.Message.Builder newBuilderForType() {
            return this.newBuilderForType();
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public com.google.protobuf.Message.Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        @Override  // com.google.protobuf.MessageLite
        public com.google.protobuf.MessageLite.Builder newBuilderForType() {
            return this.newBuilderForType();
        }

        public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder newBuilderForType() {
        }

        protected com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
        }

        public static CodeGeneratorResponse parseDelimitedFrom(InputStream inputStream0) throws IOException {
            return (CodeGeneratorResponse)GeneratedMessageV3.parseDelimitedWithIOException(CodeGeneratorResponse.PARSER, inputStream0);
        }

        public static CodeGeneratorResponse parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public static CodeGeneratorResponse parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
        }

        public static CodeGeneratorResponse parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public static CodeGeneratorResponse parseFrom(CodedInputStream codedInputStream0) throws IOException {
        }

        public static CodeGeneratorResponse parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public static CodeGeneratorResponse parseFrom(InputStream inputStream0) throws IOException {
            return (CodeGeneratorResponse)GeneratedMessageV3.parseWithIOException(CodeGeneratorResponse.PARSER, inputStream0);
        }

        public static CodeGeneratorResponse parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public static CodeGeneratorResponse parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
            return (CodeGeneratorResponse)CodeGeneratorResponse.PARSER.parseFrom(byteBuffer0);
        }

        public static CodeGeneratorResponse parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public static CodeGeneratorResponse parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
            return (CodeGeneratorResponse)CodeGeneratorResponse.PARSER.parseFrom(arr_b);
        }

        public static CodeGeneratorResponse parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public static Parser parser() {
            return CodeGeneratorResponse.PARSER;
        }

        @Override  // com.google.protobuf.Message
        public com.google.protobuf.Message.Builder toBuilder() {
        }

        @Override  // com.google.protobuf.MessageLite
        public com.google.protobuf.MessageLite.Builder toBuilder() {
        }

        public com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder toBuilder() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
        }
    }

    public interface CodeGeneratorResponseOrBuilder extends MessageOrBuilder {
        String getError();

        ByteString getErrorBytes();

        File getFile(int arg1);

        int getFileCount();

        List getFileList();

        FileOrBuilder getFileOrBuilder(int arg1);

        List getFileOrBuilderList();

        boolean hasError();
    }

    public static final class Version extends GeneratedMessageV3 implements VersionOrBuilder {
        public static final class com.google.protobuf.compiler.PluginProtos.Version.Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements VersionOrBuilder {
            private int bitField0_;
            private int major_;
            private int minor_;
            private int patch_;
            private Object suffix_;

            private com.google.protobuf.compiler.PluginProtos.Version.Builder() {
            }

            private com.google.protobuf.compiler.PluginProtos.Version.Builder(BuilderParent generatedMessageV3$BuilderParent0) {
            }

            com.google.protobuf.compiler.PluginProtos.Version.Builder(BuilderParent generatedMessageV3$BuilderParent0, com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) {
                this(generatedMessageV3$BuilderParent0);
            }

            com.google.protobuf.compiler.PluginProtos.Version.Builder(com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            @Override  // com.google.protobuf.Message$Builder
            public Message build() {
            }

            @Override  // com.google.protobuf.MessageLite$Builder
            public MessageLite build() {
            }

            public Version build() {
            }

            @Override  // com.google.protobuf.Message$Builder
            public Message buildPartial() {
            }

            @Override  // com.google.protobuf.MessageLite$Builder
            public MessageLite buildPartial() {
                return this.buildPartial();
            }

            public Version buildPartial() {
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

            public com.google.protobuf.compiler.PluginProtos.Version.Builder clear() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
                return this.clearField(descriptors$FieldDescriptor0);
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
                return (com.google.protobuf.compiler.PluginProtos.Version.Builder)super.clearField(descriptors$FieldDescriptor0);
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder clearMajor() {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder clearMinor() {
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

            public com.google.protobuf.compiler.PluginProtos.Version.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder clearPatch() {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder clearSuffix() {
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
                return this.clone();
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.MessageLite.Builder clone() {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder clone() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public Object clone() throws CloneNotSupportedException {
            }

            @Override  // com.google.protobuf.MessageOrBuilder
            public Message getDefaultInstanceForType() {
            }

            @Override  // com.google.protobuf.MessageLiteOrBuilder
            public MessageLite getDefaultInstanceForType() {
            }

            public Version getDefaultInstanceForType() {
            }

            public static final Descriptor getDescriptor() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
            public Descriptor getDescriptorForType() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
            public int getMajor() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
            public int getMinor() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
            public int getPatch() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
            public String getSuffix() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
            public ByteString getSuffixBytes() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
            public boolean hasMajor() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
            public boolean hasMinor() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
            public boolean hasPatch() {
            }

            @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
            public boolean hasSuffix() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public FieldAccessorTable internalGetFieldAccessorTable() {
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

            public com.google.protobuf.compiler.PluginProtos.Version.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder mergeFrom(Message message0) {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder mergeFrom(Version pluginProtos$Version0) {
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

            public final com.google.protobuf.compiler.PluginProtos.Version.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder setMajor(int v) {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder setMinor(int v) {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder setPatch(int v) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
                return this.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
                return (com.google.protobuf.compiler.PluginProtos.Version.Builder)super.setRepeatedField(descriptors$FieldDescriptor0, v, object0);
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder setSuffix(String s) {
            }

            public com.google.protobuf.compiler.PluginProtos.Version.Builder setSuffixBytes(ByteString byteString0) {
                if(byteString0 != null) {
                    this.bitField0_ |= 8;
                    this.suffix_ = byteString0;
                    this.onChanged();
                    return this;
                }
                throw new NullPointerException();
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
                return this.setUnknownFields(unknownFieldSet0);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }

            public final com.google.protobuf.compiler.PluginProtos.Version.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }
        }

        private static final Version DEFAULT_INSTANCE;
        public static final int MAJOR_FIELD_NUMBER;
        public static final int MINOR_FIELD_NUMBER;
        public static final Parser PARSER;
        public static final int PATCH_FIELD_NUMBER;
        public static final int SUFFIX_FIELD_NUMBER;
        private int bitField0_;
        private int major_;
        private byte memoizedIsInitialized;
        private int minor_;
        private int patch_;
        private static final long serialVersionUID;
        private volatile Object suffix_;

        static {
        }

        private Version() {
        }

        private Version(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        Version(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) throws InvalidProtocolBufferException {
        }

        private Version(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
        }

        Version(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, com.google.protobuf.compiler.PluginProtos.1 pluginProtos$10) {
            this(generatedMessageV3$Builder0);
        }

        static int access$1002(Version pluginProtos$Version0, int v) {
            pluginProtos$Version0.bitField0_ = v;
            return v;
        }

        static UnknownFieldSet access$1100(Version pluginProtos$Version0) {
        }

        static boolean access$400() {
        }

        static int access$602(Version pluginProtos$Version0, int v) {
        }

        static int access$702(Version pluginProtos$Version0, int v) {
            pluginProtos$Version0.minor_ = v;
            return v;
        }

        static int access$802(Version pluginProtos$Version0, int v) {
        }

        static Object access$900(Version pluginProtos$Version0) {
        }

        static Object access$902(Version pluginProtos$Version0, Object object0) {
        }

        @Override  // com.google.protobuf.AbstractMessage
        public boolean equals(Object object0) {
        }

        public static Version getDefaultInstance() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
            return this.getDefaultInstanceForType();
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
        }

        public Version getDefaultInstanceForType() {
        }

        public static final Descriptor getDescriptor() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
        public int getMajor() {
            return this.major_;
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
        public int getMinor() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public Parser getParserForType() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
        public int getPatch() {
            return this.patch_;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public int getSerializedSize() {
        }

        // String Decryptor: 1 succeeded, 0 failed
        @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
        public String getSuffix() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
        public ByteString getSuffixBytes() {
            Object object0 = this.suffix_;
            if((object0 instanceof String)) {
                ByteString byteString0 = ByteString.copyFromUtf8(((String)object0));
                this.suffix_ = byteString0;
                return byteString0;
            }
            return (ByteString)object0;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
        public boolean hasMajor() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
        public boolean hasMinor() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
        public boolean hasPatch() {
        }

        @Override  // com.google.protobuf.compiler.PluginProtos$VersionOrBuilder
        public boolean hasSuffix() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override  // com.google.protobuf.AbstractMessage
        public int hashCode() {
            if(this.memoizedHashCode != 0) {
                return this.memoizedHashCode;
            }
            int v = this.hasMajor() ? ((0x30B + Version.getDescriptor().hashCode()) * 37 + 1) * 53 + this.getMajor() : 0x30B + Version.getDescriptor().hashCode();
            if(this.hasMinor()) {
                v = (v * 37 + 2) * 53 + this.getMinor();
            }
            if(this.hasPatch()) {
                v = (v * 37 + 3) * 53 + this.getPatch();
            }
            if(this.hasSuffix()) {
                v = (v * 37 + 4) * 53;
            }
            int v1 = v * 29 + this.unknownFields.hashCode();
            this.memoizedHashCode = v1;
            return v1;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public FieldAccessorTable internalGetFieldAccessorTable() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
        }

        public static com.google.protobuf.compiler.PluginProtos.Version.Builder newBuilder() {
        }

        public static com.google.protobuf.compiler.PluginProtos.Version.Builder newBuilder(Version pluginProtos$Version0) {
        }

        @Override  // com.google.protobuf.Message
        public com.google.protobuf.Message.Builder newBuilderForType() {
            return this.newBuilderForType();
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public com.google.protobuf.Message.Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        @Override  // com.google.protobuf.MessageLite
        public com.google.protobuf.MessageLite.Builder newBuilderForType() {
        }

        public com.google.protobuf.compiler.PluginProtos.Version.Builder newBuilderForType() {
        }

        protected com.google.protobuf.compiler.PluginProtos.Version.Builder newBuilderForType(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public Object newInstance(UnusedPrivateParameter generatedMessageV3$UnusedPrivateParameter0) {
        }

        public static Version parseDelimitedFrom(InputStream inputStream0) throws IOException {
        }

        public static Version parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public static Version parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
            return (Version)Version.PARSER.parseFrom(byteString0);
        }

        public static Version parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return (Version)Version.PARSER.parseFrom(byteString0, extensionRegistryLite0);
        }

        public static Version parseFrom(CodedInputStream codedInputStream0) throws IOException {
        }

        public static Version parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public static Version parseFrom(InputStream inputStream0) throws IOException {
        }

        public static Version parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public static Version parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
            return (Version)Version.PARSER.parseFrom(byteBuffer0);
        }

        public static Version parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public static Version parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
        }

        public static Version parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public static Parser parser() {
        }

        @Override  // com.google.protobuf.Message
        public com.google.protobuf.Message.Builder toBuilder() {
        }

        @Override  // com.google.protobuf.MessageLite
        public com.google.protobuf.MessageLite.Builder toBuilder() {
            return this.toBuilder();
        }

        public com.google.protobuf.compiler.PluginProtos.Version.Builder toBuilder() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public void writeTo(CodedOutputStream codedOutputStream0) throws IOException {
            if((this.bitField0_ & 1) != 0) {
                codedOutputStream0.writeInt32(1, this.major_);
            }
            if((this.bitField0_ & 2) != 0) {
                codedOutputStream0.writeInt32(2, this.minor_);
            }
            if((this.bitField0_ & 4) != 0) {
                codedOutputStream0.writeInt32(3, this.patch_);
            }
            if((this.bitField0_ & 8) != 0) {
                GeneratedMessageV3.writeString(codedOutputStream0, 4, this.suffix_);
            }
            this.unknownFields.writeTo(codedOutputStream0);
        }

        final class com.google.protobuf.compiler.PluginProtos.Version.1 extends AbstractParser {
            public Version parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            }

            @Override  // com.google.protobuf.Parser
            public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
                return this.parsePartialFrom(codedInputStream0, extensionRegistryLite0);
            }
        }

    }

    public interface VersionOrBuilder extends MessageOrBuilder {
        int getMajor();

        int getMinor();

        int getPatch();

        String getSuffix();

        ByteString getSuffixBytes();

        boolean hasMajor();

        boolean hasMinor();

        boolean hasPatch();

        boolean hasSuffix();
    }

    private static FileDescriptor descriptor;
    private static final Descriptor internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
    private static final FieldAccessorTable internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable;
    private static final Descriptor internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
    private static final FieldAccessorTable internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable;
    private static final Descriptor internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
    private static final FieldAccessorTable internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable;
    private static final Descriptor internal_static_google_protobuf_compiler_Version_descriptor;
    private static final FieldAccessorTable internal_static_google_protobuf_compiler_Version_fieldAccessorTable;

    static {
    }

    static Descriptor access$000() {
    }

    static FieldAccessorTable access$100() {
        return PluginProtos.internal_static_google_protobuf_compiler_Version_fieldAccessorTable;
    }

    static Descriptor access$1300() {
        return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
    }

    static FieldAccessorTable access$1400() {
    }

    static Descriptor access$2700() {
    }

    static FieldAccessorTable access$2800() {
    }

    static FieldAccessorTable access$3000() {
        return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable;
    }

    public static FileDescriptor getDescriptor() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry0) {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite0) {
    }

    class com.google.protobuf.compiler.PluginProtos.1 {
    }

}

