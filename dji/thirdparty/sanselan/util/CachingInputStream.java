package dji.thirdparty.sanselan.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class CachingInputStream extends InputStream {
    private final ByteArrayOutputStream baos;
    private final InputStream is;

    public CachingInputStream(InputStream inputStream0) {
    }

    @Override
    public int available() throws IOException {
        return this.is.available();
    }

    @Override
    public void close() throws IOException {
        this.is.close();
    }

    public byte[] getCache() {
    }

    @Override
    public int read() throws IOException {
    }
}

