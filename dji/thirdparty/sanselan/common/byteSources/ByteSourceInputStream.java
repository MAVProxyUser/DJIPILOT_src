package dji.thirdparty.sanselan.common.byteSources;

import java.io.IOException;
import java.io.InputStream;

public class ByteSourceInputStream extends ByteSource {
    class CacheBlock {
        public final byte[] bytes;
        private CacheBlock next;
        private boolean triedNext;

        public CacheBlock(ByteSourceInputStream byteSourceInputStream0, byte[] arr_b) {
        }

        public CacheBlock getNext() throws IOException {
        }
    }

    class CacheReadingInputStream extends InputStream {
        private CacheBlock block;
        private int blockIndex;
        private boolean readFirst;

        private CacheReadingInputStream(ByteSourceInputStream byteSourceInputStream0) {
        }

        CacheReadingInputStream(ByteSourceInputStream byteSourceInputStream0, dji.thirdparty.sanselan.common.byteSources.ByteSourceInputStream.1 byteSourceInputStream$10) {
        }

        @Override
        public int read() throws IOException {
            if(this.block == null) {
                if(this.readFirst) {
                    return -1;
                }
                this.block = ByteSourceInputStream.access$100(ByteSourceInputStream.this);
                this.readFirst = true;
            }
            if(this.block != null && this.blockIndex >= this.block.bytes.length) {
                this.block = this.block.getNext();
                this.blockIndex = 0;
            }
            CacheBlock byteSourceInputStream$CacheBlock0 = this.block;
            if(byteSourceInputStream$CacheBlock0 == null) {
                return -1;
            }
            if(this.blockIndex >= byteSourceInputStream$CacheBlock0.bytes.length) {
                return -1;
            }
            int v = this.blockIndex;
            this.blockIndex = v + 1;
            return this.block.bytes[v] & 0xFF;
        }

        @Override
        public int read(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    private static final int BLOCK_SIZE;
    private CacheBlock cacheHead;
    private final InputStream is;
    private Long length;
    private byte[] readBuffer;

    public ByteSourceInputStream(InputStream inputStream0, String s) {
    }

    static CacheBlock access$000(ByteSourceInputStream byteSourceInputStream0) throws IOException {
    }

    static CacheBlock access$100(ByteSourceInputStream byteSourceInputStream0) throws IOException {
    }

    @Override  // dji.thirdparty.sanselan.common.byteSources.ByteSource
    public byte[] getAll() throws IOException {
    }

    @Override  // dji.thirdparty.sanselan.common.byteSources.ByteSource
    public byte[] getBlock(int v, int v1) throws IOException {
        InputStream inputStream0 = this.getInputStream();
        inputStream0.skip(((long)v));
        byte[] arr_b = new byte[v1];
        int v2 = 0;
        do {
            int v3 = inputStream0.read(arr_b, v2, arr_b.length - v2);
            if(v3 < 1) {
                throw new IOException("Could not read block.");
            }
            v2 += v3;
        }
        while(v2 < v1);
        return arr_b;
    }

    @Override  // dji.thirdparty.sanselan.common.byteSources.ByteSource
    public String getDescription() {
    }

    private CacheBlock getFirstBlock() throws IOException {
    }

    @Override  // dji.thirdparty.sanselan.common.byteSources.ByteSource
    public InputStream getInputStream() throws IOException {
    }

    @Override  // dji.thirdparty.sanselan.common.byteSources.ByteSource
    public long getLength() throws IOException {
    }

    private CacheBlock readBlock() throws IOException {
    }

    class dji.thirdparty.sanselan.common.byteSources.ByteSourceInputStream.1 {
    }

}

