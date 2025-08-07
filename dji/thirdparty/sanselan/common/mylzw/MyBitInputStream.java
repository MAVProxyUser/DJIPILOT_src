package dji.thirdparty.sanselan.common.mylzw;

import dji.thirdparty.sanselan.common.BinaryConstants;
import java.io.IOException;
import java.io.InputStream;

public class MyBitInputStream extends InputStream implements BinaryConstants {
    private int bitCache;
    private int bitsInCache;
    private final int byteOrder;
    private long bytesRead;
    private final InputStream is;
    private boolean tiffLZWMode;

    public MyBitInputStream(InputStream inputStream0, int v) {
    }

    public void flushCache() {
        this.bitsInCache = 0;
        this.bitCache = 0;
    }

    public long getBytesRead() {
        return this.bytesRead;
    }

    @Override
    public int read() throws IOException {
        return this.readBits(8);
    }

    public int readBits(int v) throws IOException {
        int v1;
        while(true) {
            v1 = this.bitsInCache;
            if(v1 >= v) {
                break;
            }
            int v2 = this.is.read();
            if(v2 < 0) {
                return this.tiffLZWMode ? 0x101 : -1;
            }
            int v3 = this.byteOrder;
            if(v3 == 77) {
                this.bitCache = v2 & 0xFF | this.bitCache << 8;
            }
            else {
                if(v3 != 73) {
                    throw new IOException("Unknown byte order: " + this.byteOrder);
                }
                this.bitCache |= (v2 & 0xFF) << this.bitsInCache;
            }
            ++this.bytesRead;
            this.bitsInCache += 8;
        }
        int v4 = (1 << v) - 1;
        int v5 = this.byteOrder;
        if(v5 == 77) {
            int v6 = this.bitCache >> v1 - v & v4;
            this.bitsInCache -= v;
            this.bitCache &= (1 << this.bitsInCache) - 1;
            return v6;
        }
        if(v5 == 73) {
            int v7 = v4 & this.bitCache;
            this.bitCache >>= v;
            this.bitsInCache -= v;
            this.bitCache &= (1 << this.bitsInCache) - 1;
            return v7;
        }
        throw new IOException("Unknown byte order: " + this.byteOrder);
    }

    public void setTiffLZWMode() {
        this.tiffLZWMode = true;
    }
}

