package com.amazonaws.util;

import com.amazonaws.logging.Log;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class IOUtils extends Enum {
    private static final IOUtils[] $VALUES;
    private static final int BUFFER_SIZE;
    private static final Log logger;

    static {
    }

    private IOUtils(String s, int v) {
    }

    public static void closeQuietly(Closeable closeable0, Log log0) {
        if(closeable0 != null) {
            try {
                closeable0.close();
                return;
            }
            catch(IOException iOException0) {
                if(IOUtils.logger.isDebugEnabled()) {
                    IOUtils.logger.debug("Ignore failure in closing the Closeable", iOException0);
                    return;
                }
            }
        }
    }

    public static long copy(InputStream inputStream0, OutputStream outputStream0) throws IOException {
    }

    public static void release(Closeable closeable0, Log log0) {
    }

    public static byte[] toByteArray(InputStream inputStream0) throws IOException {
        byte[] arr_b1;
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        try {
            byte[] arr_b = new byte[0x1000];
            while(true) {
                int v = inputStream0.read(arr_b);
                if(v == -1) {
                    break;
                }
                byteArrayOutputStream0.write(arr_b, 0, v);
            }
            arr_b1 = byteArrayOutputStream0.toByteArray();
        }
        catch(Throwable throwable0) {
            byteArrayOutputStream0.close();
            throw throwable0;
        }
        byteArrayOutputStream0.close();
        return arr_b1;
    }

    public static String toString(InputStream inputStream0) throws IOException {
    }

    public static IOUtils valueOf(String s) {
    }

    public static IOUtils[] values() {
    }
}

