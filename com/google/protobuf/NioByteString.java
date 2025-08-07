package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;

final class NioByteString extends LeafByteString {
    private final ByteBuffer buffer;

    NioByteString(ByteBuffer byteBuffer0) {
    }

    static ByteBuffer access$000(NioByteString nioByteString0) {
    }

    @Override  // com.google.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
    }

    @Override  // com.google.protobuf.ByteString
    public List asReadOnlyByteBufferList() {
    }

    @Override  // com.google.protobuf.ByteString
    public byte byteAt(int v) {
    }

    @Override  // com.google.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer0) {
        byteBuffer0.put(this.buffer.slice());
    }

    @Override  // com.google.protobuf.ByteString
    protected void copyToInternal(byte[] arr_b, int v, int v1, int v2) {
    }

    @Override  // com.google.protobuf.ByteString
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof ByteString)) {
            return false;
        }
        if(this.size() != ((ByteString)object0).size()) {
            return false;
        }
        if(this.size() == 0) {
            return true;
        }
        if((object0 instanceof NioByteString)) {
            return this.buffer.equals(((NioByteString)object0).buffer);
        }
        if((object0 instanceof RopeByteString)) {
            return object0.equals(this);
        }
        ByteBuffer byteBuffer0 = ((ByteString)object0).asReadOnlyByteBuffer();
        return this.buffer.equals(byteBuffer0);
    }

    @Override  // com.google.protobuf.ByteString$LeafByteString
    boolean equalsRange(ByteString byteString0, int v, int v1) {
    }

    @Override  // com.google.protobuf.ByteString
    public byte internalByteAt(int v) {
    }

    @Override  // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
    }

    @Override  // com.google.protobuf.ByteString
    public CodedInputStream newCodedInput() {
    }

    @Override  // com.google.protobuf.ByteString
    public InputStream newInput() {

        class com.google.protobuf.NioByteString.1 extends InputStream {
            private final ByteBuffer buf;

            com.google.protobuf.NioByteString.1(NioByteString nioByteString0) {
            }

            @Override
            public int available() throws IOException {
            }

            @Override
            public void mark(int v) {
            }

            @Override
            public boolean markSupported() {
            }

            @Override
            public int read() throws IOException {
            }

            @Override
            public int read(byte[] arr_b, int v, int v1) throws IOException {
                if(!this.buf.hasRemaining()) {
                    return -1;
                }
                int v2 = Math.min(v1, this.buf.remaining());
                this.buf.get(arr_b, v, v2);
                return v2;
            }

            @Override
            public void reset() throws IOException {
            }
        }

    }

    @Override  // com.google.protobuf.ByteString
    protected int partialHash(int v, int v1, int v2) {
    }

    @Override  // com.google.protobuf.ByteString
    protected int partialIsValidUtf8(int v, int v1, int v2) {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException {
    }

    @Override  // com.google.protobuf.ByteString
    public int size() {
    }

    private ByteBuffer slice(int v, int v1) {
    }

    @Override  // com.google.protobuf.ByteString
    public ByteString substring(int v, int v1) {
        try {
            return new NioByteString(this.slice(v, v1));
        }
        catch(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException0) {
            throw arrayIndexOutOfBoundsException0;
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new ArrayIndexOutOfBoundsException(indexOutOfBoundsException0.getMessage());
        }
    }

    @Override  // com.google.protobuf.ByteString
    protected String toStringInternal(Charset charset0) {
    }

    private Object writeReplace() {
    }

    @Override  // com.google.protobuf.ByteString
    void writeTo(ByteOutput byteOutput0) throws IOException {
    }

    @Override  // com.google.protobuf.ByteString
    public void writeTo(OutputStream outputStream0) throws IOException {
    }

    @Override  // com.google.protobuf.ByteString
    void writeToInternal(OutputStream outputStream0, int v, int v1) throws IOException {
    }
}

