package dji.internal.rtk.NRTIP;

import java.io.IOException;

public class Base64 {
    private static final int[] tbl;
    private static final char[] tbl1;

    static {
    }

    public static byte[] decode(String s) throws IOException {
        return Base64.decode(s, 0, s.length());
    }

    public static byte[] decode(String s, int v, int v1) throws IOException {
    }

    public static String encode(byte[] arr_b) {
        return Base64.encode(arr_b, 0, arr_b.length);
    }

    public static String encode(byte[] arr_b, int v, int v1) {
    }
}

