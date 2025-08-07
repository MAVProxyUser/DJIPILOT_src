package com.amazonaws.services.s3.internal;

import com.amazonaws.AbortedException;
import com.amazonaws.services.s3.OnFileDelete;
import com.amazonaws.services.s3.UploadObjectObserver;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.UUID;
import java.util.concurrent.Semaphore;

public class MultiFileOutputStream extends OutputStream implements OnFileDelete {
    private static final int DEFAULT_PART_SIZE;
    private static final int PART_BYTE;
    private static final int SHIFT_VALUE;
    private boolean closed;
    private int currFileBytesWritten;
    private long diskLimit;
    private Semaphore diskPermits;
    private int filesCreated;
    private final String namePrefix;
    private UploadObjectObserver observer;
    private FileOutputStream os;
    private long partSize;
    private final File root;
    private long totalBytesWritten;

    public MultiFileOutputStream() {
        this.partSize = 0x500000L;
        this.diskLimit = 0x7FFFFFFFFFFFFFFFL;
        this.root = new File(System.getProperty("java.io.tmpdir"));
        this.namePrefix = MultiFileOutputStream.yyMMdd_hhmmss() + "." + UUID.randomUUID();
    }

    public MultiFileOutputStream(File file0, String s) {
    }

    private void blockIfNecessary() {
        Semaphore semaphore0 = this.diskPermits;
        if(semaphore0 != null && this.diskLimit != 0x7FFFFFFFFFFFFFFFL) {
            try {
                semaphore0.acquire();
                return;
            }
            catch(InterruptedException interruptedException0) {
                throw new AbortedException(interruptedException0);
            }
        }
    }

    public void cleanup() {
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    public void flush() throws IOException {
    }

    private FileOutputStream fos() throws IOException {
    }

    public long getDiskLimit() {
    }

    public File getFile(int v) {
    }

    public String getNamePrefix() {
        return this.namePrefix;
    }

    public int getNumFilesWritten() {
    }

    public long getPartSize() {
    }

    public File getRoot() {
    }

    public long getTotalBytesWritten() {
    }

    public MultiFileOutputStream init(UploadObjectObserver uploadObjectObserver0, long v, long v1) {
    }

    public boolean isClosed() {
        return this.closed;
    }

    @Override  // com.amazonaws.services.s3.OnFileDelete
    public void onFileDelete(FileDeletionEvent fileDeletionEvent0) {
    }

    @Override
    public void write(int v) throws IOException {
    }

    @Override
    public void write(byte[] arr_b) throws IOException {
        if(arr_b.length == 0) {
            return;
        }
        this.fos().write(arr_b);
        this.currFileBytesWritten += arr_b.length;
        this.totalBytesWritten += (long)arr_b.length;
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) throws IOException {
    }

    static String yyMMdd_hhmmss() {
    }
}

