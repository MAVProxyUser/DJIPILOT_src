package com.google.firebase.crashlytics.internal.proto;

import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.List;

final class ByteString {
    static final class CodedBuilder {
        private final byte[] buffer;
        private final CodedOutputStream output;

        private CodedBuilder(int v) {
        }

        CodedBuilder(int v, com.google.firebase.crashlytics.internal.proto.ByteString.1 byteString$10) {
        }

        public ByteString build() {
        }

        public CodedOutputStream getCodedOutput() {
        }
    }

    static final class Output extends FilterOutputStream {
        private final ByteArrayOutputStream bout;

        private Output(ByteArrayOutputStream byteArrayOutputStream0) {
        }

        Output(ByteArrayOutputStream byteArrayOutputStream0, com.google.firebase.crashlytics.internal.proto.ByteString.1 byteString$10) {
        }

        public ByteString toByteString() {
        }
    }

    public static final ByteString EMPTY;
    private final byte[] bytes;
    private volatile int hash;

    static {
    }

    private ByteString(byte[] arr_b) {
        this.hash = 0;
        this.bytes = arr_b;
    }

    ByteString(byte[] arr_b, com.google.firebase.crashlytics.internal.proto.ByteString.1 byteString$10) {
    }

    public ByteBuffer asReadOnlyByteBuffer() {
    }

    public byte byteAt(int v) {
    }

    public static ByteString copyFrom(String s, String s1) throws UnsupportedEncodingException {
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer0) {
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer0, int v) {
    }

    public static ByteString copyFrom(List list0) {
        switch(list0.size()) {
            case 0: {
                return ByteString.EMPTY;
            }
            case 1: {
                return (ByteString)list0.get(0);
            }
            default: {
                int v = 0;
                for(Object object0: list0) {
                    v += ((ByteString)object0).size();
                }
                byte[] arr_b = new byte[v];
                int v1 = 0;
                for(Object object1: list0) {
                    System.arraycopy(((ByteString)object1).bytes, 0, arr_b, v1, ((ByteString)object1).size());
                    v1 += ((ByteString)object1).size();
                }
                return new ByteString(arr_b);
            }
        }
    }

    public static ByteString copyFrom(byte[] arr_b) {
        return ByteString.copyFrom(arr_b, 0, arr_b.length);
    }

    public static ByteString copyFrom(byte[] arr_b, int v, int v1) {
    }

    public static ByteString copyFromUtf8(String s) {
    }

    public void copyTo(ByteBuffer byteBuffer0) {
    }

    public void copyTo(byte[] arr_b, int v) {
    }

    public void copyTo(byte[] arr_b, int v, int v1, int v2) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof ByteString)) {
            return false;
        }
        byte[] arr_b = this.bytes;
        byte[] arr_b1 = ((ByteString)object0).bytes;
        if(arr_b.length != arr_b1.length) {
            return false;
        }
        for(int v = 0; v < arr_b.length; ++v) {
            if(arr_b[v] != arr_b1[v]) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
    }

    public boolean isEmpty() {
    }

    static CodedBuilder newCodedBuilder(int v) {
    }

    public InputStream newInput() {
    }

    public static Output newOutput() {
        return ByteString.newOutput(0x20);
    }

    public static Output newOutput(int v) {
    }

    public int size() {
    }

    public byte[] toByteArray() {
        byte[] arr_b = new byte[this.bytes.length];
        System.arraycopy(this.bytes, 0, arr_b, 0, this.bytes.length);
        return arr_b;
    }

    public String toString(String s) throws UnsupportedEncodingException {
        return new String(this.bytes, s);
    }

    public String toStringUtf8() {
    }

    class com.google.firebase.crashlytics.internal.proto.ByteString.1 {
    }

}

