package dji.thirdparty.sanselan.common.byteSources;

import dji.thirdparty.sanselan.common.BinaryFileFunctions;
import java.io.IOException;
import java.io.InputStream;

public abstract class ByteSource extends BinaryFileFunctions {
    protected final String filename;

    public ByteSource(String s) {
        this.filename = s;
    }

    public abstract byte[] getAll() throws IOException;

    public abstract byte[] getBlock(int arg1, int arg2) throws IOException;

    public abstract String getDescription();

    public final String getFilename() {
    }

    public abstract InputStream getInputStream() throws IOException;

    public final InputStream getInputStream(int v) throws IOException {
    }

    public abstract long getLength() throws IOException;
}

