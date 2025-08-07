package dji.thirdparty.org.java_websocket.util;

import dji.thirdparty.org.java_websocket.exceptions.InvalidDataException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.CodingErrorAction;

public class Charsetfunctions {
    public static CodingErrorAction codingErrorAction;

    static {
    }

    public static byte[] asciiBytes(String s) {
    }

    public static void main(String[] arr_s) throws InvalidDataException {
    }

    public static String stringAscii(byte[] arr_b) {
    }

    public static String stringAscii(byte[] arr_b, int v, int v1) {
        try {
            return new String(arr_b, v, v1, "ASCII");
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new RuntimeException(unsupportedEncodingException0);
        }
    }

    public static String stringUtf8(ByteBuffer byteBuffer0) throws InvalidDataException {
    }

    public static String stringUtf8(byte[] arr_b) throws InvalidDataException {
        return Charsetfunctions.stringUtf8(ByteBuffer.wrap(arr_b));
    }

    public static byte[] utf8Bytes(String s) {
        try {
            return s.getBytes("UTF8");
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new RuntimeException(unsupportedEncodingException0);
        }
    }
}

