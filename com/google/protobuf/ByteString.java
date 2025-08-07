package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public abstract class ByteString implements Serializable, Iterable {
    static abstract class AbstractByteIterator implements ByteIterator {
        public final Byte next() {
        }

        @Override
        public Object next() {
        }

        @Override
        public final void remove() {
        }
    }

    static final class ArraysByteArrayCopier implements ByteArrayCopier {
        private ArraysByteArrayCopier() {
        }

        ArraysByteArrayCopier(com.google.protobuf.ByteString.1 byteString$10) {
        }

        @Override  // com.google.protobuf.ByteString$ByteArrayCopier
        public byte[] copyFrom(byte[] arr_b, int v, int v1) {
        }
    }

    static final class BoundedByteString extends LiteralByteString {
        private final int bytesLength;
        private final int bytesOffset;
        private static final long serialVersionUID;

        BoundedByteString(byte[] arr_b, int v, int v1) {
        }

        @Override  // com.google.protobuf.ByteString$LiteralByteString
        public byte byteAt(int v) {
        }

        @Override  // com.google.protobuf.ByteString$LiteralByteString
        protected void copyToInternal(byte[] arr_b, int v, int v1, int v2) {
        }

        @Override  // com.google.protobuf.ByteString$LiteralByteString
        protected int getOffsetIntoBytes() {
        }

        @Override  // com.google.protobuf.ByteString$LiteralByteString
        byte internalByteAt(int v) {
            return this.bytes[this.bytesOffset + v];
        }

        private void readObject(ObjectInputStream objectInputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.ByteString$LiteralByteString
        public int size() {
        }

        Object writeReplace() {
        }
    }

    interface ByteArrayCopier {
        byte[] copyFrom(byte[] arg1, int arg2, int arg3);
    }

    public interface ByteIterator extends Iterator {
        byte nextByte();
    }

    static final class CodedBuilder {
        private final byte[] buffer;
        private final CodedOutputStream output;

        private CodedBuilder(int v) {
        }

        CodedBuilder(int v, com.google.protobuf.ByteString.1 byteString$10) {
        }

        public ByteString build() {
        }

        public CodedOutputStream getCodedOutput() {
        }
    }

    static abstract class LeafByteString extends ByteString {
        abstract boolean equalsRange(ByteString arg1, int arg2, int arg3);

        @Override  // com.google.protobuf.ByteString
        protected final int getTreeDepth() {
        }

        @Override  // com.google.protobuf.ByteString
        protected final boolean isBalanced() {
        }

        @Override  // com.google.protobuf.ByteString
        public Iterator iterator() {
        }

        @Override  // com.google.protobuf.ByteString
        void writeToReverse(ByteOutput byteOutput0) throws IOException {
        }
    }

    static class LiteralByteString extends LeafByteString {
        protected final byte[] bytes;
        private static final long serialVersionUID;

        LiteralByteString(byte[] arr_b) {
        }

        @Override  // com.google.protobuf.ByteString
        public final ByteBuffer asReadOnlyByteBuffer() {
            return ByteBuffer.wrap(this.bytes, this.getOffsetIntoBytes(), this.size()).asReadOnlyBuffer();
        }

        @Override  // com.google.protobuf.ByteString
        public final List asReadOnlyByteBufferList() {
        }

        @Override  // com.google.protobuf.ByteString
        public byte byteAt(int v) {
        }

        @Override  // com.google.protobuf.ByteString
        public final void copyTo(ByteBuffer byteBuffer0) {
        }

        @Override  // com.google.protobuf.ByteString
        protected void copyToInternal(byte[] arr_b, int v, int v1, int v2) {
        }

        @Override  // com.google.protobuf.ByteString
        public final boolean equals(Object object0) {
        }

        @Override  // com.google.protobuf.ByteString$LeafByteString
        final boolean equalsRange(ByteString byteString0, int v, int v1) {
        }

        protected int getOffsetIntoBytes() {
            return 0;
        }

        @Override  // com.google.protobuf.ByteString
        byte internalByteAt(int v) {
        }

        @Override  // com.google.protobuf.ByteString
        public final boolean isValidUtf8() {
        }

        @Override  // com.google.protobuf.ByteString
        public final CodedInputStream newCodedInput() {
        }

        @Override  // com.google.protobuf.ByteString
        public final InputStream newInput() {
        }

        @Override  // com.google.protobuf.ByteString
        protected final int partialHash(int v, int v1, int v2) {
        }

        @Override  // com.google.protobuf.ByteString
        protected final int partialIsValidUtf8(int v, int v1, int v2) {
        }

        @Override  // com.google.protobuf.ByteString
        public int size() {
        }

        @Override  // com.google.protobuf.ByteString
        public final ByteString substring(int v, int v1) {
            int v2 = LiteralByteString.checkRange(v, v1, this.size());
            return v2 == 0 ? ByteString.EMPTY : new BoundedByteString(this.bytes, this.getOffsetIntoBytes() + v, v2);
        }

        @Override  // com.google.protobuf.ByteString
        protected final String toStringInternal(Charset charset0) {
        }

        @Override  // com.google.protobuf.ByteString
        final void writeTo(ByteOutput byteOutput0) throws IOException {
        }

        @Override  // com.google.protobuf.ByteString
        public final void writeTo(OutputStream outputStream0) throws IOException {
        }

        @Override  // com.google.protobuf.ByteString
        final void writeToInternal(OutputStream outputStream0, int v, int v1) throws IOException {
        }
    }

    public static final class Output extends OutputStream {
        private static final byte[] EMPTY_BYTE_ARRAY;
        private byte[] buffer;
        private int bufferPos;
        private final ArrayList flushedBuffers;
        private int flushedBuffersTotalBytes;
        private final int initialCapacity;

        static {
            Output.EMPTY_BYTE_ARRAY = new byte[0];
        }

        Output(int v) {
        }

        private byte[] copyArray(byte[] arr_b, int v) {
            byte[] arr_b1 = new byte[v];
            System.arraycopy(arr_b, 0, arr_b1, 0, Math.min(arr_b.length, v));
            return arr_b1;
        }

        private void flushFullBuffer(int v) {
            LiteralByteString byteString$LiteralByteString0 = new LiteralByteString(this.buffer);
            this.flushedBuffers.add(byteString$LiteralByteString0);
            this.flushedBuffersTotalBytes += this.buffer.length;
            this.buffer = new byte[Math.max(this.initialCapacity, Math.max(v, this.flushedBuffersTotalBytes >>> 1))];
            this.bufferPos = 0;
        }

        private void flushLastBuffer() {
            int v = this.bufferPos;
            byte[] arr_b = this.buffer;
            if(v >= arr_b.length) {
                LiteralByteString byteString$LiteralByteString1 = new LiteralByteString(arr_b);
                this.flushedBuffers.add(byteString$LiteralByteString1);
                this.buffer = Output.EMPTY_BYTE_ARRAY;
            }
            else if(v > 0) {
                LiteralByteString byteString$LiteralByteString0 = new LiteralByteString(this.copyArray(arr_b, v));
                this.flushedBuffers.add(byteString$LiteralByteString0);
            }
            this.flushedBuffersTotalBytes += this.bufferPos;
            this.bufferPos = 0;
        }

        public void reset() {
        }

        public int size() {
        }

        public ByteString toByteString() {
        }

        @Override
        public String toString() {
        }

        @Override
        public void write(int v) {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) {
        }

        public void writeTo(OutputStream outputStream0) throws IOException {
            int v;
            byte[] arr_b;
            ByteString[] arr_byteString;
            synchronized(this) {
                arr_byteString = (ByteString[])this.flushedBuffers.toArray(new ByteString[this.flushedBuffers.size()]);
                arr_b = this.buffer;
                v = this.bufferPos;
            }
            for(int v1 = 0; v1 < arr_byteString.length; ++v1) {
                arr_byteString[v1].writeTo(outputStream0);
            }
            outputStream0.write(this.copyArray(arr_b, v));
        }
    }

    static final class SystemByteArrayCopier implements ByteArrayCopier {
        private SystemByteArrayCopier() {
        }

        SystemByteArrayCopier(com.google.protobuf.ByteString.1 byteString$10) {
        }

        @Override  // com.google.protobuf.ByteString$ByteArrayCopier
        public byte[] copyFrom(byte[] arr_b, int v, int v1) {
        }
    }

    static final int CONCATENATE_BY_COPY_SIZE;
    public static final ByteString EMPTY;
    static final int MAX_READ_FROM_CHUNK_SIZE;
    static final int MIN_READ_FROM_CHUNK_SIZE;
    private static final int UNSIGNED_BYTE_MASK;
    private static final Comparator UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    private static final ByteArrayCopier byteArrayCopier;
    private int hash;

    static {
        ByteString.EMPTY = new LiteralByteString(Internal.EMPTY_BYTE_ARRAY);
        SystemByteArrayCopier byteString$SystemByteArrayCopier0 = Android.isOnAndroidDevice() ? new SystemByteArrayCopier(null) : new ArraysByteArrayCopier(null);
        ByteString.byteArrayCopier = byteString$SystemByteArrayCopier0;
        ByteString.UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new Comparator() {
            public int compare(ByteString byteString0, ByteString byteString1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
                return this.compare(((ByteString)object0), ((ByteString)object1));
            }
        };
    }

    ByteString() {
        this.hash = 0;
    }

    static int access$200(byte b) {
    }

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List asReadOnlyByteBufferList();

    private static ByteString balancedConcat(Iterator iterator0, int v) {
    }

    public abstract byte byteAt(int arg1);

    static void checkIndex(int v, int v1) {
    }

    static int checkRange(int v, int v1, int v2) {
    }

    public final ByteString concat(ByteString byteString0) {
    }

    public static ByteString copyFrom(Iterable iterable0) {
    }

    public static ByteString copyFrom(String s, String s1) throws UnsupportedEncodingException {
    }

    public static ByteString copyFrom(String s, Charset charset0) {
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer0) {
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer0, int v) {
    }

    public static ByteString copyFrom(byte[] arr_b) {
    }

    public static ByteString copyFrom(byte[] arr_b, int v, int v1) {
    }

    public static ByteString copyFromUtf8(String s) {
    }

    public abstract void copyTo(ByteBuffer arg1);

    public void copyTo(byte[] arr_b, int v) {
    }

    public final void copyTo(byte[] arr_b, int v, int v1, int v2) {
    }

    protected abstract void copyToInternal(byte[] arg1, int arg2, int arg3, int arg4);

    public final boolean endsWith(ByteString byteString0) {
    }

    @Override
    public abstract boolean equals(Object arg1);

    protected abstract int getTreeDepth();

    @Override
    public final int hashCode() {
    }

    abstract byte internalByteAt(int arg1);

    protected abstract boolean isBalanced();

    public final boolean isEmpty() {
    }

    public abstract boolean isValidUtf8();

    public ByteIterator iterator() {
        return new AbstractByteIterator() {
            private final int limit;
            private int position;

            @Override
            public boolean hasNext() {
                return this.position < this.limit;
            }

            @Override  // com.google.protobuf.ByteString$ByteIterator
            public byte nextByte() {
            }
        };
    }

    @Override
    public Iterator iterator() {
    }

    static CodedBuilder newCodedBuilder(int v) {
    }

    public abstract CodedInputStream newCodedInput();

    public abstract InputStream newInput();

    public static Output newOutput() {
    }

    public static Output newOutput(int v) {
    }

    protected abstract int partialHash(int arg1, int arg2, int arg3);

    protected abstract int partialIsValidUtf8(int arg1, int arg2, int arg3);

    protected final int peekCachedHashCode() {
    }

    private static ByteString readChunk(InputStream inputStream0, int v) throws IOException {
    }

    public static ByteString readFrom(InputStream inputStream0) throws IOException {
    }

    public static ByteString readFrom(InputStream inputStream0, int v) throws IOException {
        return ByteString.readFrom(inputStream0, v, v);
    }

    public static ByteString readFrom(InputStream inputStream0, int v, int v1) throws IOException {
    }

    public abstract int size();

    public final boolean startsWith(ByteString byteString0) {
    }

    public final ByteString substring(int v) {
    }

    public abstract ByteString substring(int arg1, int arg2);

    public final byte[] toByteArray() {
        int v = this.size();
        if(v == 0) {
            return Internal.EMPTY_BYTE_ARRAY;
        }
        byte[] arr_b = new byte[v];
        this.copyToInternal(arr_b, 0, 0, v);
        return arr_b;
    }

    private static int toInt(byte b) {
    }

    @Override
    public final String toString() {
    }

    public final String toString(String s) throws UnsupportedEncodingException {
    }

    public final String toString(Charset charset0) {
    }

    protected abstract String toStringInternal(Charset arg1);

    public final String toStringUtf8() {
        return this.toString(Internal.UTF_8);
    }

    public static Comparator unsignedLexicographicalComparator() {
        return ByteString.UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    static ByteString wrap(ByteBuffer byteBuffer0) {
    }

    static ByteString wrap(byte[] arr_b) {
        return new LiteralByteString(arr_b);
    }

    static ByteString wrap(byte[] arr_b, int v, int v1) {
    }

    abstract void writeTo(ByteOutput arg1) throws IOException;

    public abstract void writeTo(OutputStream arg1) throws IOException;

    final void writeTo(OutputStream outputStream0, int v, int v1) throws IOException {
    }

    abstract void writeToInternal(OutputStream arg1, int arg2, int arg3) throws IOException;

    abstract void writeToReverse(ByteOutput arg1) throws IOException;
}

