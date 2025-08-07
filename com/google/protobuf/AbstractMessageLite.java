package com.google.protobuf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collection;
import java.util.List;

public abstract class AbstractMessageLite implements MessageLite {
    public static abstract class Builder implements com.google.protobuf.MessageLite.Builder {
        static final class LimitedInputStream extends FilterInputStream {
            private int limit;

            LimitedInputStream(InputStream inputStream0, int v) {
            }

            @Override
            public int available() throws IOException {
            }

            @Override
            public int read() throws IOException {
            }

            @Override
            public int read(byte[] arr_b, int v, int v1) throws IOException {
            }

            @Override
            public long skip(long v) throws IOException {
            }
        }

        @Deprecated
        protected static void addAll(Iterable iterable0, Collection collection0) {
            Builder.addAll(iterable0, ((List)collection0));
        }

        protected static void addAll(Iterable iterable0, List list0) {
        }

        private static void addAllCheckingNulls(Iterable iterable0, List list0) {
        }

        public abstract Builder clone();

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder clone() {
            return this.clone();
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
            return this.clone();
        }

        private String getReadingExceptionMessage(String s) {
        }

        protected abstract Builder internalMergeFrom(AbstractMessageLite arg1);

        @Override  // com.google.protobuf.MessageLite$Builder
        public boolean mergeDelimitedFrom(InputStream inputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public boolean mergeDelimitedFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        public Builder mergeFrom(ByteString byteString0) throws InvalidProtocolBufferException {
        }

        public Builder mergeFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        public Builder mergeFrom(CodedInputStream codedInputStream0) throws IOException {
        }

        public abstract Builder mergeFrom(CodedInputStream arg1, ExtensionRegistryLite arg2) throws IOException;

        public Builder mergeFrom(MessageLite messageLite0) {
            if(this.getDefaultInstanceForType().getClass().isInstance(messageLite0)) {
                return this.internalMergeFrom(((AbstractMessageLite)messageLite0));
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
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

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(ByteString byteString0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedInputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(MessageLite messageLite0) {
            return this.mergeFrom(messageLite0);
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(InputStream inputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(InputStream inputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b, int v, int v1) throws InvalidProtocolBufferException {
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b, int v, int v1, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return this.mergeFrom(arr_b, v, v1, extensionRegistryLite0);
        }

        @Override  // com.google.protobuf.MessageLite$Builder
        public com.google.protobuf.MessageLite.Builder mergeFrom(byte[] arr_b, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
            return this.mergeFrom(arr_b, extensionRegistryLite0);
        }

        protected static UninitializedMessageException newUninitializedMessageException(MessageLite messageLite0) {
        }
    }

    protected int memoizedHashCode;

    public AbstractMessageLite() {
        this.memoizedHashCode = 0;
    }

    protected static void addAll(Iterable iterable0, Collection collection0) {
    }

    protected static void addAll(Iterable iterable0, List list0) {
    }

    protected static void checkByteStringIsUtf8(ByteString byteString0) throws IllegalArgumentException {
    }

    private Class getClassInternal() {
        return this.getClass();
    }

    int getMemoizedSerializedSize() {
    }

    int getSerializedSize(Schema schema0) {
    }

    protected final int getSerializedSizeInternal() {
    }

    private String getSerializingExceptionMessage(String s) {
    }

    protected final boolean isInitializedInternal() {
    }

    protected void makeImmutableInternal() {
    }

    protected void mergeFromInternal(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws InvalidProtocolBufferException {
        try {
            CodedInputStreamReader codedInputStreamReader0 = CodedInputStreamReader.forCodedInput(codedInputStream0);
            Protobuf.getInstance().schemaFor(this.getClassInternal()).mergeFrom(this, codedInputStreamReader0, extensionRegistryLite0);
            return;
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw invalidProtocolBufferException0.setUnfinishedMessage(this);
        }
        catch(IOException iOException0) {
            throw new InvalidProtocolBufferException(iOException0).setUnfinishedMessage(this);
        }
    }

    UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException(this);
    }

    void setMemoizedSerializedSize(int v) {
    }

    @Override  // com.google.protobuf.MessageLite
    public byte[] toByteArray() {
        try {
            byte[] arr_b = new byte[this.getSerializedSize()];
            CodedOutputStream codedOutputStream0 = CodedOutputStream.newInstance(arr_b);
            this.writeTo(codedOutputStream0);
            codedOutputStream0.checkNoSpaceLeft();
            return arr_b;
        }
        catch(IOException iOException0) {
            throw new RuntimeException(this.getSerializingExceptionMessage("byte array"), iOException0);
        }
    }

    @Override  // com.google.protobuf.MessageLite
    public ByteString toByteString() {
    }

    @Override  // com.google.protobuf.MessageLite
    public void writeDelimitedTo(OutputStream outputStream0) throws IOException {
    }

    @Override  // com.google.protobuf.MessageLite
    public void writeTo(OutputStream outputStream0) throws IOException {
    }

    protected final void writeToInternal(CodedOutputStream codedOutputStream0) throws IOException {
    }
}

