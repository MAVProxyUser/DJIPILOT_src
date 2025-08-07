package dji.thirdparty.sanselan.common.mylzw;

import java.io.IOException;
import java.io.InputStream;

public class BitsToByteInputStream extends InputStream {
    private final int desiredDepth;
    private final MyBitInputStream is;

    public BitsToByteInputStream(MyBitInputStream myBitInputStream0, int v) {
    }

    @Override
    public int read() throws IOException {
    }

    public int readBits(int v) throws IOException {
        int v1 = this.is.readBits(v);
        int v2 = this.desiredDepth;
        if(v < v2) {
            return v1 << v2 - v;
        }
        return v <= v2 ? v1 : v1 >> v - v2;
    }

    public int[] readBitsArray(int v, int v1) throws IOException {
    }
}

