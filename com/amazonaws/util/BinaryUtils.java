package com.amazonaws.util;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;

public class BinaryUtils {
    private static final int FF_LOCATION;
    private static final int HEX_LENGTH_8;
    private static final int HEX_PARSE_16;

    public static byte[] copyAllBytesFrom(ByteBuffer byteBuffer0) {
        if(byteBuffer0 == null) {
            return null;
        }
        if(byteBuffer0.hasArray()) {
            return Arrays.copyOfRange(byteBuffer0.array(), byteBuffer0.arrayOffset(), byteBuffer0.arrayOffset() + byteBuffer0.limit());
        }
        ByteBuffer byteBuffer1 = byteBuffer0.asReadOnlyBuffer();
        byteBuffer1.rewind();
        byte[] arr_b = new byte[byteBuffer1.remaining()];
        byteBuffer1.get(arr_b);
        return arr_b;
    }

    public static byte[] fromBase64(String s) {
    }

    public static byte[] fromHex(String s) {
        byte[] arr_b = new byte[(s.length() + 1) / 2];
        int v = 0;
        for(int v1 = 0; v < s.length(); ++v1) {
            arr_b[v1] = (byte)Integer.parseInt(s.substring(v, v + 2), 16);
            v += 2;
        }
        return arr_b;
    }

    public static String toBase64(byte[] arr_b) {
        return Base64.encodeAsString(arr_b);
    }

    public static String toHex(byte[] arr_b) {
        StringBuilder stringBuilder0 = new StringBuilder(arr_b.length * 2);
        for(int v = 0; v < arr_b.length; ++v) {
            String s = Integer.toHexString(arr_b[v]);
            if(s.length() == 1) {
                stringBuilder0.append("0");
            }
            else if(s.length() == 8) {
                s = s.substring(6);
            }
            stringBuilder0.append(s);
        }
        return StringUtils.lowerCase(stringBuilder0.toString());
    }

    public static InputStream toStream(ByteBuffer byteBuffer0) {
    }
}

