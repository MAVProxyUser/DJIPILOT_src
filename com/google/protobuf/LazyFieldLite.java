package com.google.protobuf;

import java.io.IOException;

public class LazyFieldLite {
    private static final ExtensionRegistryLite EMPTY_REGISTRY;
    private ByteString delayedBytes;
    private ExtensionRegistryLite extensionRegistry;
    private volatile ByteString memoizedBytes;
    protected volatile MessageLite value;

    static {
    }

    public LazyFieldLite() {
    }

    public LazyFieldLite(ExtensionRegistryLite extensionRegistryLite0, ByteString byteString0) {
    }

    private static void checkArguments(ExtensionRegistryLite extensionRegistryLite0, ByteString byteString0) {
    }

    public void clear() {
    }

    public boolean containsDefaultInstance() {
        return this.memoizedBytes == ByteString.EMPTY || this.value == null && (this.delayedBytes == null || this.delayedBytes == ByteString.EMPTY);
    }

    protected void ensureInitialized(MessageLite messageLite0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static LazyFieldLite fromValue(MessageLite messageLite0) {
    }

    public int getSerializedSize() {
    }

    public MessageLite getValue(MessageLite messageLite0) {
    }

    @Override
    public int hashCode() {
    }

    public void merge(LazyFieldLite lazyFieldLite0) {
    }

    public void mergeFrom(CodedInputStream codedInputStream0, ExtensionRegistryLite extensionRegistryLite0) throws IOException {
    }

    private static MessageLite mergeValueAndBytes(MessageLite messageLite0, ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) {
    }

    public void set(LazyFieldLite lazyFieldLite0) {
        this.delayedBytes = lazyFieldLite0.delayedBytes;
        this.value = lazyFieldLite0.value;
        this.memoizedBytes = lazyFieldLite0.memoizedBytes;
        ExtensionRegistryLite extensionRegistryLite0 = lazyFieldLite0.extensionRegistry;
        if(extensionRegistryLite0 != null) {
            this.extensionRegistry = extensionRegistryLite0;
        }
    }

    public void setByteString(ByteString byteString0, ExtensionRegistryLite extensionRegistryLite0) {
    }

    public MessageLite setValue(MessageLite messageLite0) {
    }

    public ByteString toByteString() {
        if(this.memoizedBytes != null) {
            return this.memoizedBytes;
        }
        ByteString byteString0 = this.delayedBytes;
        if(byteString0 != null) {
            return byteString0;
        }
        synchronized(this) {
            if(this.memoizedBytes != null) {
                return this.memoizedBytes;
            }
            this.memoizedBytes = this.value == null ? ByteString.EMPTY : this.value.toByteString();
            return this.memoizedBytes;
        }
    }

    void writeTo(Writer writer0, int v) throws IOException {
    }
}

