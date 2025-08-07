package dji.thirdparty.sanselan.common.byteSources;

import java.io.IOException;
import java.io.InputStream;

public class ByteSourceArray extends ByteSource {
    private final byte[] bytes;

    public ByteSourceArray(String s, byte[] arr_b) {
        super(s);
        this.bytes = arr_b;
    }

    public ByteSourceArray(byte[] arr_b) {
    }

    @Override  // dji.thirdparty.sanselan.common.byteSources.ByteSource
    public byte[] getAll() throws IOException {
    }

    @Override  // dji.thirdparty.sanselan.common.byteSources.ByteSource
    public byte[] getBlock(int v, int v1) throws IOException {
    }

    @Override  // dji.thirdparty.sanselan.common.byteSources.ByteSource
    public String getDescription() {
    }

    @Override  // dji.thirdparty.sanselan.common.byteSources.ByteSource
    public InputStream getInputStream() {
    }

    @Override  // dji.thirdparty.sanselan.common.byteSources.ByteSource
    public long getLength() {
    }
}

