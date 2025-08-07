package org.bouncycastle.util.encoders;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class Hex {
    private static final Encoder encoder;

    static {
    }

    public static int decode(String s, OutputStream outputStream0) throws IOException {
    }

    // String Decryptor: 15 succeeded, 0 failed
    public static byte[] decode(String s) {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        try {
            Hex.encoder.decode(s, byteArrayOutputStream0);
            return byteArrayOutputStream0.toByteArray();
        }
        catch(Exception exception0) {
            throw new DecoderException("exception decoding Hex string: " + exception0.getMessage(), exception0);
        }
    }

    public static byte[] decode(byte[] arr_b) {
    }

    public static int encode(byte[] arr_b, int v, int v1, OutputStream outputStream0) throws IOException {
    }

    public static int encode(byte[] arr_b, OutputStream outputStream0) throws IOException {
    }

    public static byte[] encode(byte[] arr_b) {
    }

    public static byte[] encode(byte[] arr_b, int v, int v1) {
    }

    public static String toHexString(byte[] arr_b) {
    }

    public static String toHexString(byte[] arr_b, int v, int v1) {
    }
}

