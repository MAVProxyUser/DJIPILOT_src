package it.sauronsoftware.ftp4j.connectors;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

class Base64 {
    static String nuO;
    static char nuP;

    static {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1) throws IOException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1) throws IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, OutputStream outputStream0) throws IOException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, OutputStream outputStream0) throws IOException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, OutputStream outputStream0) throws IOException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1, int v) throws IOException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, OutputStream outputStream0, int v) throws IOException {
        Base64OutputStream base64OutputStream0 = new Base64OutputStream(outputStream0, v);
        Base64.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0, base64OutputStream0);
        base64OutputStream0.commit();
    }

    public static String decode(String s) throws RuntimeException {
    }

    public static String decode(String s, String s1) throws RuntimeException {
        byte[] arr_b;
        try {
            arr_b = s.getBytes("ASCII");
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new RuntimeException("ASCII is not supported!", unsupportedEncodingException0);
        }
        byte[] arr_b1 = Base64.decode(arr_b);
        try {
            return new String(arr_b1, s1);
        }
        catch(UnsupportedEncodingException unsupportedEncodingException1) {
            throw new RuntimeException("Unsupported charset: " + s1, unsupportedEncodingException1);
        }
    }

    public static byte[] decode(byte[] arr_b) throws RuntimeException {
    }

    public static String encode(String s) throws RuntimeException {
    }

    public static String encode(String s, String s1) throws RuntimeException {
    }

    public static byte[] encode(byte[] arr_b) throws RuntimeException {
        return Base64.encode(arr_b, 0);
    }

    public static byte[] encode(byte[] arr_b, int v) throws RuntimeException {
    }
}

