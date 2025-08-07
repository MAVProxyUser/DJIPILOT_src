package com.amazonaws.services.s3.internal;

import com.amazonaws.internal.SdkInputStream;
import com.amazonaws.logging.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class RepeatableFileInputStream extends SdkInputStream {
    private long bytesReadPastMarkPoint;
    private final File file;
    private FileInputStream fis;
    private static final Log log;
    private long markPoint;

    static {
    }

    public RepeatableFileInputStream(File file0) throws FileNotFoundException {
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    public File getFile() {
    }

    @Override  // com.amazonaws.internal.SdkInputStream
    public InputStream getWrappedInputStream() {
    }

    @Override
    public void mark(int v) {
    }

    @Override
    public boolean markSupported() {
        return true;
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override
    public void reset() throws IOException {
    }

    @Override
    public long skip(long v) throws IOException {
        this.abortIfNeeded();
        long v1 = this.fis.skip(v);
        this.bytesReadPastMarkPoint += v1;
        return v1;
    }
}

