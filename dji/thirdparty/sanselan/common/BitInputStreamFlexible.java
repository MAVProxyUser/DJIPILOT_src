package dji.thirdparty.sanselan.common;

import java.io.IOException;
import java.io.InputStream;

public class BitInputStreamFlexible extends InputStream implements BinaryConstants {
    private long bytesRead;
    private int cache;
    private int cacheBitsRemaining;
    private final InputStream is;

    public BitInputStreamFlexible(InputStream inputStream0) {
    }

    public void flushCache() {
    }

    public long getBytesRead() {
    }

    @Override
    public int read() throws IOException {
    }

    public final int readBits(int v) throws IOException {
    }
}

