package dji.thirdparty.sanselan.common;

import java.io.IOException;
import java.io.InputStream;

public class BitInputStream extends InputStream implements BinaryConstants {
    private long bytes_read;
    private int cache;
    private int cacheBitsRemaining;
    private final InputStream is;

    public BitInputStream(InputStream inputStream0) {
    }

    public void flushCache() {
    }

    public long getBytesRead() {
    }

    @Override
    public int read() throws IOException {
        if(this.cacheBitsRemaining <= 0) {
            return this.is.read();
        }
        throw new IOException("BitInputStream: incomplete bit read");
    }

    public final int readBits(int v) throws IOException {
    }
}

