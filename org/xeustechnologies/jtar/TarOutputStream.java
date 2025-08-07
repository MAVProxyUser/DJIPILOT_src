package org.xeustechnologies.jtar;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class TarOutputStream extends FilterOutputStream {
    private long bytesWritten;
    private TarEntry currentEntry;
    private long currentFileSize;

    public TarOutputStream(OutputStream outputStream0) {
    }

    @Override
    public void close() throws IOException {
    }

    protected void closeCurrentEntry() throws IOException {
    }

    protected void pad() throws IOException {
        long v = this.bytesWritten;
        if(v > 0L && ((int)(v % 0x200L)) > 0) {
            this.write(new byte[0x200 - ((int)(v % 0x200L))]);
        }
    }

    public void putNextEntry(TarEntry tarEntry0) throws IOException {
        this.closeCurrentEntry();
        byte[] arr_b = new byte[0x200];
        tarEntry0.writeEntryHeader(arr_b);
        this.write(arr_b);
        this.currentEntry = tarEntry0;
    }

    @Override
    public void write(int v) throws IOException {
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) throws IOException {
    }
}

