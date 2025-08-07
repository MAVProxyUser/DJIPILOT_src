package com.google.android.gms.common.util;

import android.os.ParcelFileDescriptor;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.annotation.Nullable;

public final class IOUtils {
    public static void closeQuietly(@Nullable ParcelFileDescriptor parcelFileDescriptor0) {
        if(parcelFileDescriptor0 != null) {
            try {
                parcelFileDescriptor0.close();
            }
            catch(IOException unused_ex) {
            }
        }
    }

    public static void closeQuietly(Closeable closeable0) {
    }

    public static long copyStream(InputStream inputStream0, OutputStream outputStream0) throws IOException {
    }

    public static long copyStream(InputStream inputStream0, OutputStream outputStream0, boolean z, int v) throws IOException {
    }

    public static boolean isGzipByteBuffer(byte[] arr_b) {
    }

    public static byte[] readInputStreamFully(InputStream inputStream0) throws IOException {
    }

    public static byte[] readInputStreamFully(InputStream inputStream0, boolean z) throws IOException {
    }

    public static byte[] toByteArray(InputStream inputStream0) throws IOException {
    }

    @Deprecated
    private static long zza(InputStream inputStream0, OutputStream outputStream0, boolean z) throws IOException {
        return IOUtils.copyStream(inputStream0, outputStream0, z, 0x400);
    }
}

