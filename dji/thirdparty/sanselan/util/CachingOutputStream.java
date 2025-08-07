package dji.thirdparty.sanselan.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class CachingOutputStream extends OutputStream {
    private final ByteArrayOutputStream baos;
    private final OutputStream os;

    public CachingOutputStream(OutputStream outputStream0) {
    }

    @Override
    public void close() throws IOException {
        this.os.close();
    }

    @Override
    public void flush() throws IOException {
    }

    public byte[] getCache() {
    }

    @Override
    public void write(int v) throws IOException {
        this.os.write(v);
        this.baos.write(v);
    }
}

