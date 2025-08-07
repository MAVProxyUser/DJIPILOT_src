package com.facebook.stetho.websocket;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;

class Frame {
    public static final byte OPCODE_BINARY_FRAME;
    public static final byte OPCODE_CONNECTION_CLOSE;
    public static final byte OPCODE_CONNECTION_PING;
    public static final byte OPCODE_CONNECTION_PONG;
    public static final byte OPCODE_TEXT_FRAME;
    public boolean fin;
    public boolean hasMask;
    public byte[] maskingKey;
    public byte opcode;
    public byte[] payloadData;
    public long payloadLen;
    public boolean rsv1;
    public boolean rsv2;
    public boolean rsv3;

    private void decodeFirstByte(byte b) {
    }

    private long decodeLength(byte b, InputStream inputStream0) throws IOException {
    }

    private static byte[] decodeMaskingKey(InputStream inputStream0) throws IOException {
        byte[] arr_b = new byte[4];
        Frame.readBytesOrThrow(inputStream0, arr_b, 0, 4);
        return arr_b;
    }

    private byte encodeFirstByte() {
    }

    private static byte[] encodeLength(long v) {
        if(v <= 0x7DL) {
            return new byte[]{((byte)(((int)v)))};
        }
        return v > 0xFFFFL ? new byte[]{0x7F, ((byte)(((int)(v >> 56 & 0xFFL)))), ((byte)(((int)(v >> 0x30 & 0xFFL)))), ((byte)(((int)(v >> 40 & 0xFFL)))), ((byte)(((int)(v >> 0x20 & 0xFFL)))), ((byte)(((int)(v >> 24 & 0xFFL)))), ((byte)(((int)(v >> 16 & 0xFFL)))), ((byte)(((int)(v >> 8 & 0xFFL)))), ((byte)(((int)(v & 0xFFL))))} : new byte[]{0x7E, ((byte)(((int)(v >> 8 & 0xFFL)))), ((byte)(((int)(v & 0xFFL))))};
    }

    private static byte readByteOrThrow(InputStream inputStream0) throws IOException {
    }

    private static void readBytesOrThrow(InputStream inputStream0, byte[] arr_b, int v, int v1) throws IOException {
    }

    public void readFrom(BufferedInputStream bufferedInputStream0) throws IOException {
    }

    public void writeTo(BufferedOutputStream bufferedOutputStream0) throws IOException {
    }
}

