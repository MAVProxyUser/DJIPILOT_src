package org.bouncycastle.util.io;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public final class Streams {
    private static int BUFFER_SIZE;

    static {
    }

    public static void drain(InputStream inputStream0) throws IOException {
        byte[] arr_b = new byte[Streams.BUFFER_SIZE];
        while(inputStream0.read(arr_b, 0, arr_b.length) >= 0) {
        }
    }

    public static void pipeAll(InputStream inputStream0, OutputStream outputStream0) throws IOException {
    }

    public static long pipeAllLimited(InputStream inputStream0, long v, OutputStream outputStream0) throws IOException {
        byte[] arr_b = new byte[Streams.BUFFER_SIZE];
        long v1 = 0L;
        while(true) {
        label_2:
            int v2 = inputStream0.read(arr_b, 0, arr_b.length);
            if(v2 < 0) {
                return v1;
            }
            if(v - v1 >= ((long)v2)) {
                v1 += (long)v2;
                outputStream0.write(arr_b, 0, v2);
                goto label_2;
            }
            throw new StreamOverflowException("Data Overflow");
        }
        return v1;
    }

    public static byte[] readAll(InputStream inputStream0) throws IOException {
    }

    public static byte[] readAllLimited(InputStream inputStream0, int v) throws IOException {
    }

    public static int readFully(InputStream inputStream0, byte[] arr_b) throws IOException {
    }

    public static int readFully(InputStream inputStream0, byte[] arr_b, int v, int v1) throws IOException {
    }

    public static void writeBufTo(ByteArrayOutputStream byteArrayOutputStream0, OutputStream outputStream0) throws IOException {
    }
}

