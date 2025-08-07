package dji.midware.data.manager.packplugin.record;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors.Descriptor;
import com.google.protobuf.Descriptors.FieldDescriptor;
import com.google.protobuf.Descriptors.FileDescriptor.InternalDescriptorAssigner;
import com.google.protobuf.Descriptors.FileDescriptor;
import com.google.protobuf.Descriptors.OneofDescriptor;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3.BuilderParent;
import com.google.protobuf.GeneratedMessageV3.FieldAccessorTable;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class CmdPackPlugin {
    public static final class DJIV1Pack4Save extends GeneratedMessageV3 implements DJIV1Pack4SaveOrBuilder {
        public static final class Builder extends com.google.protobuf.GeneratedMessageV3.Builder implements DJIV1Pack4SaveOrBuilder {
            private int cmdId_;
            private int cmdSet_;
            private int cmdtype_;
            private ByteString data_;
            private int senderId_;
            private int senderType_;
            private int seq_;
            private long timestamp_;

            private Builder() {
            }

            private Builder(BuilderParent generatedMessageV3$BuilderParent0) {
            }

            Builder(BuilderParent generatedMessageV3$BuilderParent0, dji.midware.data.manager.packplugin.record.CmdPackPlugin.1 cmdPackPlugin$10) {
            }

            Builder(dji.midware.data.manager.packplugin.record.CmdPackPlugin.1 cmdPackPlugin$10) {
            }

            public Builder IR(int v) {
            }

            public Builder IS(int v) {
            }

            public Builder IT(int v) {
            }

            public Builder IU(int v) {
                this.senderId_ = v;
                this.onChanged();
                return this;
            }

            public Builder IV(int v) {
            }

            public Builder IW(int v) {
            }

            public Builder P(long v) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            public final Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnknownFieldSet unknownFieldSet0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FieldDescriptor descriptors$FieldDescriptor0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OneofDescriptor descriptors$OneofDescriptor0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
            }

            public final Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnknownFieldSet unknownFieldSet0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(descriptors$FieldDescriptor0, object0);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder addRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            @Override  // com.google.protobuf.Message$Builder
            public Message build() {
            }

            @Override  // com.google.protobuf.MessageLite$Builder
            public MessageLite build() {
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

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder clear() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.MessageLite.Builder clear() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder clearField(FieldDescriptor descriptors$FieldDescriptor0) {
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

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder clearOneof(OneofDescriptor descriptors$OneofDescriptor0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.AbstractMessage.Builder clone() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.AbstractMessageLite.Builder clone() {
                return this.dqb();
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder clone() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder clone() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.MessageLite.Builder clone() {
                return this.dqb();
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public Object clone() throws CloneNotSupportedException {
                return this.dqb();
            }

            public Builder dpY() {
                super.clear();
                this.cmdSet_ = 0;
                this.cmdId_ = 0;
                this.senderType_ = 0;
                this.senderId_ = 0;
                this.data_ = ByteString.EMPTY;
                this.cmdtype_ = 0;
                this.timestamp_ = 0L;
                this.seq_ = 0;
                return this;
            }

            public DJIV1Pack4Save dpZ() {
            }

            public DJIV1Pack4Save dqa() {
            }

            public Builder dqb() {
            }

            public Builder dqc() {
            }

            public Builder dqd() {
                this.cmdId_ = 0;
                this.onChanged();
                return this;
            }

            public Builder dqe() {
            }

            public Builder dqf() {
            }

            public Builder dqg() {
            }

            public Builder dqh() {
            }

            public Builder dqi() {
            }

            public Builder dqj() {
            }

            @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
            public int getCmdId() {
            }

            @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
            public int getCmdSet() {
                return this.cmdSet_;
            }

            @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
            public int getCmdtype() {
            }

            @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
            public ByteString getData() {
            }

            @Override  // com.google.protobuf.MessageOrBuilder
            public Message getDefaultInstanceForType() {
            }

            @Override  // com.google.protobuf.MessageLiteOrBuilder
            public MessageLite getDefaultInstanceForType() {
            }

            public DJIV1Pack4Save getDefaultInstanceForType() {
                return DJIV1Pack4Save.getDefaultInstance();
            }

            public static final Descriptor getDescriptor() {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder, com.google.protobuf.MessageOrBuilder
            public Descriptor getDescriptorForType() {
            }

            @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
            public int getSenderId() {
                return this.senderId_;
            }

            @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
            public int getSenderType() {
            }

            @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
            public int getSeq() {
            }

            @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
            public long getTimestamp() {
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
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(codedInputStream0, extensionRegistryLite0);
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

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.AbstractMessage.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(unknownFieldSet0);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(descriptors$FieldDescriptor0, object0);
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder setField(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder setRepeatedField(FieldDescriptor descriptors$FieldDescriptor0, int v, Object object0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.GeneratedMessageV3.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
            }

            @Override  // com.google.protobuf.GeneratedMessageV3$Builder
            public com.google.protobuf.Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet0) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(unknownFieldSet0);
            }
        }

        public static final int CMDID_FIELD_NUMBER;
        public static final int CMDSET_FIELD_NUMBER;
        public static final int CMDTYPE_FIELD_NUMBER;
        public static final int DATA_FIELD_NUMBER;
        private static final Parser PARSER;
        public static final int SENDERID_FIELD_NUMBER;
        public static final int SENDERTYPE_FIELD_NUMBER;
        public static final int SEQ_FIELD_NUMBER;
        public static final int TIMESTAMP_FIELD_NUMBER;
        private int cmdId_;
        private int cmdSet_;
        private int cmdtype_;
        private ByteString data_;
        private static final DJIV1Pack4Save khB;
        private byte memoizedIsInitialized;
        private int senderId_;
        private int senderType_;
        private int seq_;
        private static final long serialVersionUID;
        private long timestamp_;

        static {
            DJIV1Pack4Save.khB = new DJIV1Pack4Save();
            DJIV1Pack4Save.PARSER = new AbstractParser() {
                public DJIV1Pack4Save Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
                }

                @Override  // com.google.protobuf.Parser
                public Object parsePartialFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
                }
            };
        }

        private DJIV1Pack4Save() {
            this.memoizedIsInitialized = -1;
            this.data_ = ByteString.EMPTY;
        }

        private DJIV1Pack4Save(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        DJIV1Pack4Save(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0, dji.midware.data.manager.packplugin.record.CmdPackPlugin.1 cmdPackPlugin$10) throws InvalidProtocolBufferException {
        }

        private DJIV1Pack4Save(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0) {
        }

        DJIV1Pack4Save(com.google.protobuf.GeneratedMessageV3.Builder generatedMessageV3$Builder0, dji.midware.data.manager.packplugin.record.CmdPackPlugin.1 cmdPackPlugin$10) {
            this(generatedMessageV3$Builder0);
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0, int v) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0, int v) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0, int v) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0, int v) {
            cmdPackPlugin$DJIV1Pack4Save0.senderType_ = v;
            return v;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0, int v) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0, int v) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0, long v) {
        }

        static ByteString Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0, ByteString byteString0) {
        }

        static UnknownFieldSet Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0) {
        }

        protected Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BuilderParent generatedMessageV3$BuilderParent0) {
        }

        static boolean access$400() {
        }

        static Parser dpX() {
        }

        @Override  // com.google.protobuf.AbstractMessage
        public boolean equals(Object object0) {
        }

        @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
        public int getCmdId() {
        }

        @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
        public int getCmdSet() {
        }

        @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
        public int getCmdtype() {
            return this.cmdtype_;
        }

        @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
        public ByteString getData() {
        }

        public static DJIV1Pack4Save getDefaultInstance() {
        }

        @Override  // com.google.protobuf.MessageOrBuilder
        public Message getDefaultInstanceForType() {
        }

        @Override  // com.google.protobuf.MessageLiteOrBuilder
        public MessageLite getDefaultInstanceForType() {
            return this.getDefaultInstanceForType();
        }

        public DJIV1Pack4Save getDefaultInstanceForType() {
            return DJIV1Pack4Save.khB;
        }

        public static final Descriptor getDescriptor() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public Parser getParserForType() {
        }

        @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
        public int getSenderId() {
        }

        @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
        public int getSenderType() {
        }

        @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
        public int getSeq() {
            return this.seq_;
        }

        @Override  // com.google.protobuf.GeneratedMessageV3
        public int getSerializedSize() {
            int v = this.memoizedSize;
            if(v != -1) {
                return v;
            }
            int v1 = 0;
            int v2 = this.cmdSet_;
            if(v2 != 0) {
                v1 = CodedOutputStream.computeUInt32Size(1, v2);
            }
            int v3 = this.cmdId_;
            if(v3 != 0) {
                v1 += CodedOutputStream.computeUInt32Size(2, v3);
            }
            int v4 = this.senderType_;
            if(v4 != 0) {
                v1 += CodedOutputStream.computeUInt32Size(3, v4);
            }
            int v5 = this.senderId_;
            if(v5 != 0) {
                v1 += CodedOutputStream.computeUInt32Size(4, v5);
            }
            if(!this.data_.isEmpty()) {
                v1 += CodedOutputStream.computeBytesSize(5, this.data_);
            }
            int v6 = this.cmdtype_;
            if(v6 != 0) {
                v1 += CodedOutputStream.computeUInt32Size(6, v6);
            }
            long v7 = this.timestamp_;
            if(v7 != 0L) {
                v1 += CodedOutputStream.computeUInt64Size(7, v7);
            }
            int v8 = this.seq_;
            if(v8 != 0) {
                v1 += CodedOutputStream.computeUInt32Size(8, v8);
            }
            int v9 = v1 + this.unknownFields.getSerializedSize();
            this.memoizedSize = v9;
            return v9;
        }

        @Override  // dji.midware.data.manager.packplugin.record.CmdPackPlugin$DJIV1Pack4SaveOrBuilder
        public long getTimestamp() {
        }

        @Override  // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
        public final UnknownFieldSet getUnknownFields() {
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

        public static Builder newBuilder() {
        }

        public static Builder newBuilder(DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0) {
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

        public static DJIV1Pack4Save parseDelimitedFrom(InputStream inputStream0) throws IOException {
            return (DJIV1Pack4Save)GeneratedMessageV3.parseDelimitedWithIOException(DJIV1Pack4Save.PARSER, inputStream0);
        }

        public static DJIV1Pack4Save parseDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public static DJIV1Pack4Save parseFrom(ByteString byteString0) throws InvalidProtocolBufferException {
            return (DJIV1Pack4Save)DJIV1Pack4Save.PARSER.parseFrom(byteString0);
        }

        public static DJIV1Pack4Save parseFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public static DJIV1Pack4Save parseFrom(CodedInputStream codedInputStream0) throws IOException {
            return (DJIV1Pack4Save)GeneratedMessageV3.parseWithIOException(DJIV1Pack4Save.PARSER, codedInputStream0);
        }

        public static DJIV1Pack4Save parseFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public static DJIV1Pack4Save parseFrom(InputStream inputStream0) throws IOException {
        }

        public static DJIV1Pack4Save parseFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
            return (DJIV1Pack4Save)GeneratedMessageV3.parseWithIOException(DJIV1Pack4Save.PARSER, inputStream0, extensionRegistryLite0);
        }

        public static DJIV1Pack4Save parseFrom(ByteBuffer byteBuffer0) throws InvalidProtocolBufferException {
        }

        public static DJIV1Pack4Save parseFrom(ByteBuffer byteBuffer0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public static DJIV1Pack4Save parseFrom(byte[] arr_b) throws InvalidProtocolBufferException {
        }

        public static DJIV1Pack4Save parseFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return (DJIV1Pack4Save)DJIV1Pack4Save.PARSER.parseFrom(arr_b, extensionRegistryLite0);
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
    }

    public interface DJIV1Pack4SaveOrBuilder extends MessageOrBuilder {
        int getCmdId();

        int getCmdSet();

        int getCmdtype();

        ByteString getData();

        int getSenderId();

        int getSenderType();

        int getSeq();

        long getTimestamp();
    }

    private static FileDescriptor descriptor;
    private static final FieldAccessorTable khA;
    private static final Descriptor khz;

    static {
    }

    static FileDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileDescriptor descriptors$FileDescriptor0) {
    }

    static Descriptor access$000() {
        return CmdPackPlugin.khz;
    }

    static FieldAccessorTable access$100() {
    }

    public static FileDescriptor getDescriptor() {
        return CmdPackPlugin.descriptor;
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry0) {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite0) {
    }

    final class dji.midware.data.manager.packplugin.record.CmdPackPlugin.1 implements InternalDescriptorAssigner {
        @Override  // com.google.protobuf.Descriptors$FileDescriptor$InternalDescriptorAssigner
        public ExtensionRegistry assignDescriptors(FileDescriptor descriptors$FileDescriptor0) {
        }
    }

}

