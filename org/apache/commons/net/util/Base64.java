package org.apache.commons.net.util;

import java.math.BigInteger;

public class Base64 {
    private static final byte[] CHUNK_SEPARATOR;
    static final int CHUNK_SIZE;
    private static final byte[] DECODE_TABLE;
    private static final int DEFAULT_BUFFER_RESIZE_FACTOR;
    private static final int DEFAULT_BUFFER_SIZE;
    private static final byte[] EMPTY_BYTE_ARRAY;
    private static final int MASK_6BITS;
    private static final int MASK_8BITS;
    private static final byte PAD;
    private static final byte[] STANDARD_ENCODE_TABLE;
    private static final byte[] URL_SAFE_ENCODE_TABLE;
    private byte[] buffer;
    private int currentLinePos;
    private final int decodeSize;
    private final int encodeSize;
    private final byte[] encodeTable;
    private boolean eof;
    private final int lineLength;
    private final byte[] lineSeparator;
    private int modulus;
    private int pos;
    private int readPos;
    private int x;

    static {
    }

    public Base64() {
    }

    public Base64(int v) {
    }

    public Base64(int v, byte[] arr_b) {
    }

    public Base64(int v, byte[] arr_b, boolean z) {
        if(arr_b == null) {
            arr_b = Base64.EMPTY_BYTE_ARRAY;
            v = 0;
        }
        this.lineLength = v <= 0 ? 0 : v / 4 * 4;
        this.lineSeparator = new byte[arr_b.length];
        System.arraycopy(arr_b, 0, this.lineSeparator, 0, arr_b.length);
        this.encodeSize = v > 0 ? arr_b.length + 4 : 4;
        this.decodeSize = this.encodeSize - 1;
        if(!Base64.containsBase64Byte(arr_b)) {
            this.encodeTable = z ? Base64.URL_SAFE_ENCODE_TABLE : Base64.STANDARD_ENCODE_TABLE;
            return;
        }
        throw new IllegalArgumentException("lineSeperator must not contain base64 characters: [" + Base64.newStringUtf8(arr_b) + "]");
    }

    public Base64(boolean z) {
    }

    int avail() {
    }

    private static boolean containsBase64Byte(byte[] arr_b) {
    }

    void decode(byte[] arr_b, int v, int v1) {
    }

    public byte[] decode(String s) {
        return this.decode(this.getBytesUtf8(s));
    }

    public byte[] decode(byte[] arr_b) {
        this.reset();
        if(arr_b != null && arr_b.length != 0) {
            byte[] arr_b1 = new byte[((int)(((long)(arr_b.length * 3 / 4))))];
            this.setInitialBuffer(arr_b1, 0, arr_b1.length);
            this.decode(arr_b, 0, arr_b.length);
            this.decode(arr_b, 0, -1);
            arr_b = new byte[this.pos];
            this.readResults(arr_b, 0, arr_b.length);
        }
        return arr_b;
    }

    public static byte[] decodeBase64(String s) {
    }

    public static byte[] decodeBase64(byte[] arr_b) {
    }

    public static BigInteger decodeInteger(byte[] arr_b) {
    }

    void encode(byte[] arr_b, int v, int v1) {
    }

    public byte[] encode(byte[] arr_b) {
        this.reset();
        if(arr_b != null && arr_b.length != 0) {
            byte[] arr_b1 = new byte[((int)Base64.getEncodeLength(arr_b, this.lineLength, this.lineSeparator))];
            this.setInitialBuffer(arr_b1, 0, arr_b1.length);
            this.encode(arr_b, 0, arr_b.length);
            this.encode(arr_b, 0, -1);
            if(this.buffer != arr_b1) {
                this.readResults(arr_b1, 0, arr_b1.length);
            }
            if(this.isUrlSafe()) {
                int v = this.pos;
                if(v >= arr_b1.length) {
                    return arr_b1;
                }
                byte[] arr_b2 = new byte[v];
                System.arraycopy(arr_b1, 0, arr_b2, 0, v);
                return arr_b2;
            }
            return arr_b1;
        }
        return arr_b;
    }

    public static byte[] encodeBase64(byte[] arr_b) {
    }

    public static byte[] encodeBase64(byte[] arr_b, boolean z) {
    }

    public static byte[] encodeBase64(byte[] arr_b, boolean z, boolean z1) {
    }

    public static byte[] encodeBase64(byte[] arr_b, boolean z, boolean z1, int v) {
        if(arr_b != null && arr_b.length != 0) {
            long v1 = Base64.getEncodeLength(arr_b, (z ? 76 : 0), (z ? Base64.CHUNK_SEPARATOR : Base64.EMPTY_BYTE_ARRAY));
            if(v1 <= ((long)v)) {
                return z ? new Base64(z1).encode(arr_b) : new Base64(0, Base64.CHUNK_SEPARATOR, z1).encode(arr_b);
            }
            throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + v1 + ") than the specified maxium size of " + v);
        }
        return arr_b;
    }

    public static byte[] encodeBase64Chunked(byte[] arr_b) {
    }

    public static String encodeBase64String(byte[] arr_b) {
    }

    public static String encodeBase64String(byte[] arr_b, boolean z) {
    }

    public static String encodeBase64StringUnChunked(byte[] arr_b) {
    }

    public static byte[] encodeBase64URLSafe(byte[] arr_b) {
        return Base64.encodeBase64(arr_b, false, true);
    }

    public static String encodeBase64URLSafeString(byte[] arr_b) {
        return Base64.newStringUtf8(Base64.encodeBase64(arr_b, false, true));
    }

    public static byte[] encodeInteger(BigInteger bigInteger0) {
        if(bigInteger0 != null) {
            return Base64.encodeBase64(Base64.toIntegerBytes(bigInteger0), false);
        }
        throw new NullPointerException("encodeInteger called with null parameter");
    }

    public String encodeToString(byte[] arr_b) {
    }

    private byte[] getBytesUtf8(String s) {
    }

    private static long getEncodeLength(byte[] arr_b, int v, byte[] arr_b1) {
    }

    int getLineLength() {
    }

    byte[] getLineSeparator() {
        return (byte[])this.lineSeparator.clone();
    }

    boolean hasData() {
    }

    public static boolean isArrayByteBase64(byte[] arr_b) {
    }

    public static boolean isBase64(byte b) {
    }

    public boolean isUrlSafe() {
        return this.encodeTable == Base64.URL_SAFE_ENCODE_TABLE;
    }

    private static boolean isWhiteSpace(byte b) {
    }

    private static String newStringUtf8(byte[] arr_b) {
    }

    int readResults(byte[] arr_b, int v, int v1) {
    }

    private void reset() {
    }

    private void resizeBuffer() {
    }

    void setInitialBuffer(byte[] arr_b, int v, int v1) {
    }

    static byte[] toIntegerBytes(BigInteger bigInteger0) {
    }
}

