package com.amazonaws.internal;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

public class ResettableInputStream extends ReleasableInputStream {
    private final File file;
    private final FileChannel fileChannel;
    private final FileInputStream fis;
    private static final Log log;
    private long markPos;

    static {
        ResettableInputStream.log = LogFactory.getLog(ResettableInputStream.class);
    }

    public ResettableInputStream(File file0) throws IOException {
    }

    public ResettableInputStream(FileInputStream fileInputStream0) throws IOException {
    }

    private ResettableInputStream(FileInputStream fileInputStream0, File file0) throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int available() throws IOException {
    }

    public File getFile() {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void mark(int v) {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public final boolean markSupported() {
    }

    public static ResettableInputStream newResettableInputStream(File file0) {
    }

    public static ResettableInputStream newResettableInputStream(File file0, String s) {
    }

    public static ResettableInputStream newResettableInputStream(FileInputStream fileInputStream0) {
    }

    public static ResettableInputStream newResettableInputStream(FileInputStream fileInputStream0, String s) {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read() throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public void reset() throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public long skip(long v) throws IOException {
    }
}

