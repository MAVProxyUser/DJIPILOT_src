package dji.thirdparty.sanselan.common;

import java.io.IOException;
import java.io.OutputStream;

public class MyByteArrayOutputStream extends OutputStream {
    private final byte[] bytes;
    private int count;

    public MyByteArrayOutputStream(int v) {
        this.count = 0;
        this.bytes = new byte[v];
    }

    public int getBytesWritten() {
        return this.count;
    }

    public byte[] toByteArray() {
    }

    @Override
    public void write(int v) throws IOException {
    }
}

