package dji.thirdparty.sanselan.util;

import java.io.IOException;
import java.io.OutputStream;

public class DebugOutputStream extends OutputStream {
    private long count;
    private final OutputStream os;

    public DebugOutputStream(OutputStream outputStream0) {
        this.count = 0L;
        this.os = outputStream0;
    }

    @Override
    public void close() throws IOException {
        this.os.close();
    }

    public long count() {
        return this.count;
    }

    @Override
    public void flush() throws IOException {
        this.os.flush();
    }

    @Override
    public void write(int v) throws IOException {
        this.os.write(v);
        ++this.count;
    }

    @Override
    public void write(byte[] arr_b) throws IOException {
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) throws IOException {
    }
}

