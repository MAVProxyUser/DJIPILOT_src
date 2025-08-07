package org.apache.commons.net.io;

import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.net.Socket;

public final class Util {
    public static final int DEFAULT_COPY_BUFFER_SIZE;

    public static void closeQuietly(Closeable closeable0) {
    }

    public static void closeQuietly(Socket socket0) {
    }

    public static final long copyReader(Reader reader0, Writer writer0) throws CopyStreamException {
    }

    public static final long copyReader(Reader reader0, Writer writer0, int v) throws CopyStreamException {
        return Util.copyReader(reader0, writer0, v, -1L, null);
    }

    public static final long copyReader(Reader reader0, Writer writer0, int v, long v1, CopyStreamListener copyStreamListener0) throws CopyStreamException {
    }

    public static final long copyStream(InputStream inputStream0, OutputStream outputStream0) throws CopyStreamException {
    }

    public static final long copyStream(InputStream inputStream0, OutputStream outputStream0, int v) throws CopyStreamException {
    }

    public static final long copyStream(InputStream inputStream0, OutputStream outputStream0, int v, long v1, CopyStreamListener copyStreamListener0) throws CopyStreamException {
        return Util.copyStream(inputStream0, outputStream0, v, v1, copyStreamListener0, true);
    }

    public static final long copyStream(InputStream inputStream0, OutputStream outputStream0, int v, long v1, CopyStreamListener copyStreamListener0, boolean z) throws CopyStreamException {
    }
}

