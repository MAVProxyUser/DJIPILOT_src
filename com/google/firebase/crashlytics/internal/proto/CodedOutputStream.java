package com.google.firebase.crashlytics.internal.proto;

import java.io.Flushable;
import java.io.IOException;
import java.io.OutputStream;

public final class CodedOutputStream implements Flushable {
    static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID;

        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public static final int DEFAULT_BUFFER_SIZE;
    public static final int LITTLE_ENDIAN_32_SIZE;
    public static final int LITTLE_ENDIAN_64_SIZE;
    private final byte[] buffer;
    private final int limit;
    private final OutputStream output;
    private int position;

    private CodedOutputStream(OutputStream outputStream0, byte[] arr_b) {
    }

    private CodedOutputStream(byte[] arr_b, int v, int v1) {
    }

    public void checkNoSpaceLeft() {
    }

    public static int computeBoolSize(int v, boolean z) {
    }

    public static int computeBoolSizeNoTag(boolean z) {
        return 1;
    }

    public static int computeBytesSize(int v, ByteString byteString0) {
    }

    public static int computeBytesSizeNoTag(ByteString byteString0) {
    }

    public static int computeDoubleSize(int v, double f) {
    }

    public static int computeDoubleSizeNoTag(double f) {
        return 8;
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static int computeEnumSize(int v, int v1) {
    }

    public static int computeEnumSizeNoTag(int v) {
    }

    public static int computeFixed32Size(int v, int v1) {
        return CodedOutputStream.computeTagSize(v) + 4;
    }

    public static int computeFixed32SizeNoTag(int v) {
    }

    public static int computeFixed64Size(int v, long v1) {
        return CodedOutputStream.computeTagSize(v) + 8;
    }

    public static int computeFixed64SizeNoTag(long v) {
    }

    public static int computeFloatSize(int v, float f) {
    }

    public static int computeFloatSizeNoTag(float f) {
    }

    public static int computeInt32Size(int v, int v1) {
    }

    public static int computeInt32SizeNoTag(int v) {
    }

    public static int computeInt64Size(int v, long v1) {
    }

    public static int computeInt64SizeNoTag(long v) {
    }

    static int computePreferredBufferSize(int v) {
    }

    public static int computeRawMessageSetExtensionSize(int v, ByteString byteString0) {
    }

    public static int computeRawVarint32Size(int v) {
    }

    public static int computeRawVarint64Size(long v) {
        if((0xFFFFFFFFFFFFFF80L & v) == 0L) {
            return 1;
        }
        if((0xFFFFFFFFFFFFC000L & v) == 0L) {
            return 2;
        }
        if((0xFFFFFFFFFFE00000L & v) == 0L) {
            return 3;
        }
        if((0xFFFFFFFFF0000000L & v) == 0L) {
            return 4;
        }
        if((0xFFFFFFF800000000L & v) == 0L) {
            return 5;
        }
        if((0xFFFFFC0000000000L & v) == 0L) {
            return 6;
        }
        if((0xFFFE000000000000L & v) == 0L) {
            return 7;
        }
        if((0xFF00000000000000L & v) == 0L) {
            return 8;
        }
        return (v & 0x8000000000000000L) == 0L ? 9 : 10;
    }

    public static int computeSFixed32Size(int v, int v1) {
    }

    public static int computeSFixed32SizeNoTag(int v) {
        return 4;
    }

    public static int computeSFixed64Size(int v, long v1) {
    }

    public static int computeSFixed64SizeNoTag(long v) {
        return 8;
    }

    public static int computeSInt32Size(int v, int v1) {
        return CodedOutputStream.computeTagSize(v) + CodedOutputStream.computeSInt32SizeNoTag(v1);
    }

    public static int computeSInt32SizeNoTag(int v) {
    }

    public static int computeSInt64Size(int v, long v1) {
    }

    public static int computeSInt64SizeNoTag(long v) {
    }

    public static int computeStringSize(int v, String s) {
    }

    public static int computeStringSizeNoTag(String s) {
    }

    public static int computeTagSize(int v) {
    }

    public static int computeUInt32Size(int v, int v1) {
    }

    public static int computeUInt32SizeNoTag(int v) {
        return CodedOutputStream.computeRawVarint32Size(v);
    }

    public static int computeUInt64Size(int v, long v1) {
    }

    public static int computeUInt64SizeNoTag(long v) {
        return CodedOutputStream.computeRawVarint64Size(v);
    }

    public static int encodeZigZag32(int v) {
    }

    public static long encodeZigZag64(long v) {
    }

    @Override
    public void flush() throws IOException {
    }

    public static CodedOutputStream newInstance(OutputStream outputStream0) {
    }

    public static CodedOutputStream newInstance(OutputStream outputStream0, int v) {
    }

    public static CodedOutputStream newInstance(byte[] arr_b) {
        return CodedOutputStream.newInstance(arr_b, 0, arr_b.length);
    }

    public static CodedOutputStream newInstance(byte[] arr_b, int v, int v1) {
    }

    private void refreshBuffer() throws IOException {
    }

    public int spaceLeft() {
        if(this.output == null) {
            return this.limit - this.position;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    public void writeBool(int v, boolean z) throws IOException {
        this.writeTag(v, 0);
        this.writeBoolNoTag(z);
    }

    public void writeBoolNoTag(boolean z) throws IOException {
        this.writeRawByte(((int)z));
    }

    public void writeBytes(int v, ByteString byteString0) throws IOException {
    }

    public void writeBytesNoTag(ByteString byteString0) throws IOException {
        this.writeRawVarint32(byteString0.size());
        this.writeRawBytes(byteString0);
    }

    public void writeDouble(int v, double f) throws IOException {
    }

    public void writeDoubleNoTag(double f) throws IOException {
    }

    public void writeEnum(int v, int v1) throws IOException {
    }

    public void writeEnumNoTag(int v) throws IOException {
    }

    public void writeFixed32(int v, int v1) throws IOException {
        this.writeTag(v, 5);
        this.writeFixed32NoTag(v1);
    }

    public void writeFixed32NoTag(int v) throws IOException {
    }

    public void writeFixed64(int v, long v1) throws IOException {
    }

    public void writeFixed64NoTag(long v) throws IOException {
    }

    public void writeFloat(int v, float f) throws IOException {
        this.writeTag(v, 5);
        this.writeFloatNoTag(f);
    }

    public void writeFloatNoTag(float f) throws IOException {
    }

    public void writeInt32(int v, int v1) throws IOException {
        this.writeTag(v, 0);
        this.writeInt32NoTag(v1);
    }

    public void writeInt32NoTag(int v) throws IOException {
    }

    public void writeInt64(int v, long v1) throws IOException {
        this.writeTag(v, 0);
        this.writeInt64NoTag(v1);
    }

    public void writeInt64NoTag(long v) throws IOException {
    }

    public void writeRawByte(byte b) throws IOException {
    }

    public void writeRawByte(int v) throws IOException {
    }

    public void writeRawBytes(ByteString byteString0) throws IOException {
    }

    public void writeRawBytes(ByteString byteString0, int v, int v1) throws IOException {
    }

    public void writeRawBytes(byte[] arr_b) throws IOException {
        this.writeRawBytes(arr_b, 0, arr_b.length);
    }

    public void writeRawBytes(byte[] arr_b, int v, int v1) throws IOException {
    }

    public void writeRawLittleEndian32(int v) throws IOException {
    }

    public void writeRawLittleEndian64(long v) throws IOException {
    }

    public void writeRawMessageSetExtension(int v, ByteString byteString0) throws IOException {
    }

    public void writeRawVarint32(int v) throws IOException {
    }

    public void writeRawVarint64(long v) throws IOException {
    }

    public void writeSFixed32(int v, int v1) throws IOException {
    }

    public void writeSFixed32NoTag(int v) throws IOException {
    }

    public void writeSFixed64(int v, long v1) throws IOException {
    }

    public void writeSFixed64NoTag(long v) throws IOException {
    }

    public void writeSInt32(int v, int v1) throws IOException {
    }

    public void writeSInt32NoTag(int v) throws IOException {
    }

    public void writeSInt64(int v, long v1) throws IOException {
    }

    public void writeSInt64NoTag(long v) throws IOException {
    }

    public void writeString(int v, String s) throws IOException {
        this.writeTag(v, 2);
        this.writeStringNoTag(s);
    }

    public void writeStringNoTag(String s) throws IOException {
    }

    public void writeTag(int v, int v1) throws IOException {
    }

    public void writeUInt32(int v, int v1) throws IOException {
    }

    public void writeUInt32NoTag(int v) throws IOException {
    }

    public void writeUInt64(int v, long v1) throws IOException {
    }

    public void writeUInt64NoTag(long v) throws IOException {
        this.writeRawVarint64(v);
    }
}

