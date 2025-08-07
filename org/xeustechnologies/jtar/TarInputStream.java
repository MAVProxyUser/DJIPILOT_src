package org.xeustechnologies.jtar;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class TarInputStream extends FilterInputStream {
    private static final int SKIP_BUFFER_SIZE;
    private long bytesRead;
    private TarEntry currentEntry;
    private long currentFileSize;
    private boolean defaultSkip;

    public TarInputStream(InputStream inputStream0) {
    }

    protected void closeCurrentEntry() throws IOException {
    }

    public TarEntry getNextEntry() throws IOException {
    }

    public boolean isDefaultSkip() {
    }

    @Override
    public void mark(int v) {
    }

    @Override
    public boolean markSupported() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
        TarEntry tarEntry0 = this.currentEntry;
        if(tarEntry0 != null) {
            long v2 = tarEntry0.getSize();
            if(this.currentFileSize == v2) {
                return -1;
            }
            if(this.currentEntry.getSize() - this.currentFileSize < ((long)v1)) {
                v1 = (int)(this.currentEntry.getSize() - this.currentFileSize);
            }
        }
        int v3 = super.read(arr_b, v, v1);
        if(v3 != -1) {
            if(this.currentEntry != null) {
                this.currentFileSize += (long)v3;
            }
            this.bytesRead += (long)v3;
        }
        return v3;
    }

    @Override
    public void reset() throws IOException {
        synchronized(this) {
            throw new IOException("mark/reset not supported");
        }
    }

    public void setDefaultSkip(boolean z) {
    }

    @Override
    public long skip(long v) throws IOException {
    }

    protected void skipPad() throws IOException {
        long v = this.bytesRead;
        if(v > 0L && ((int)(v % 0x200L)) > 0) {
            for(long v1 = 0L; true; v1 += this.skip(v2 - v1)) {
                long v2 = (long)(0x200 - ((int)(v % 0x200L)));
                if(v1 >= v2) {
                    return;
                }
            }
        }
    }
}

