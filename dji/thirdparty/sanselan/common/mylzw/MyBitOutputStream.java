package dji.thirdparty.sanselan.common.mylzw;

import dji.thirdparty.sanselan.common.BinaryConstants;
import java.io.IOException;
import java.io.OutputStream;

public class MyBitOutputStream extends OutputStream implements BinaryConstants {
    private int bitCache;
    private int bitsInCache;
    private final int byteOrder;
    private int bytesWritten;
    private final OutputStream os;

    public MyBitOutputStream(OutputStream outputStream0, int v) {
    }

    private void actualWrite(int v) throws IOException {
    }

    public void flushCache() throws IOException {
    }

    public int getBytesWritten() {
    }

    @Override
    public void write(int v) throws IOException {
    }

    public void writeBits(int v, int v1) throws IOException {
    }
}

