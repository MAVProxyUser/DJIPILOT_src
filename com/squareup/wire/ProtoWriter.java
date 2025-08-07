package com.squareup.wire;

import java.io.IOException;
import okio.BufferedSink;
import okio.ByteString;

public final class ProtoWriter {
    private final BufferedSink sink;

    public ProtoWriter(BufferedSink bufferedSink0) {
        this.sink = bufferedSink0;
    }

    static int Da(int v) {
    }

    static int Db(int v) {
    }

    static int Dc(int v) {
    }

    void Dd(int v) throws IOException {
    }

    static int Mmmm(long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteString byteString0) throws IOException {
        this.sink.write(byteString0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, FieldEncoding fieldEncoding0) throws IOException {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, FieldEncoding fieldEncoding0) {
    }

    static int decodeZigZag32(int v) {
    }

    static long decodeZigZag64(long v) {
    }

    static int encodeZigZag32(int v) {
    }

    static long encodeZigZag64(long v) {
    }

    static int sM(String s) {
    }

    public void writeFixed32(int v) throws IOException {
    }

    public void writeFixed64(long v) throws IOException {
    }

    public void writeString(String s) throws IOException {
    }

    public void writeVarint32(int v) throws IOException {
    }

    public void writeVarint64(long v) throws IOException {
        while((0xFFFFFFFFFFFFFF80L & v) != 0L) {
            this.sink.writeByte(((int)v) & 0x7F | 0x80);
            v >>>= 7;
        }
        this.sink.writeByte(((int)v));
    }
}

