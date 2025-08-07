package dji.thirdparty.sanselan.util;

import java.io.IOException;
import java.io.InputStream;

public class DebugInputStream extends InputStream {
    private long bytes_read;
    private final InputStream is;

    public DebugInputStream(InputStream inputStream0) {
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    public long getBytesRead() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public long skip(long v) throws IOException {
    }
}

