package com.dji.frame.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.Inflater;

public abstract class V_ZLibUtils {
    public static byte[] Wwwwwww(byte[] arr_b) {
        Inflater inflater0 = new Inflater();
        inflater0.reset();
        inflater0.setInput(arr_b);
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream(arr_b.length);
        try {
            byte[] arr_b1 = new byte[0x400];
            while(!inflater0.finished()) {
                byteArrayOutputStream0.write(arr_b1, 0, inflater0.inflate(arr_b1));
            }
            arr_b = byteArrayOutputStream0.toByteArray();
        }
        catch(Exception exception0) {
            try {
                exception0.printStackTrace();
            }
            catch(Throwable throwable0) {
                goto label_16;
            }
            try {
                byteArrayOutputStream0.close();
                goto label_29;
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
                inflater0.end();
                return arr_b;
            }
        }
        catch(Throwable throwable0) {
            try {
            label_16:
                byteArrayOutputStream0.close();
            }
            catch(IOException iOException1) {
                iOException1.printStackTrace();
            }
            throw throwable0;
        }
        try {
            byteArrayOutputStream0.close();
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
        }
    label_29:
        inflater0.end();
        return arr_b;
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwww(InputStream inputStream0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, OutputStream outputStream0) {
    }

    public static byte[] compress(byte[] arr_b) {
    }
}

