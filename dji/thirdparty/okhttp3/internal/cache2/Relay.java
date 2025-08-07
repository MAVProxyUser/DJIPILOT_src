package dji.thirdparty.okhttp3.internal.cache2;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import okio.Buffer;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

final class Relay {
    class RelaySource implements Source {
        private FileOperator fileOperator;
        private long sourcePos;
        private final Timeout timeout;

        RelaySource(Relay relay0) {
        }

        @Override  // okio.Source
        public void close() throws IOException {
        }

        @Override  // okio.Source
        public long read(Buffer buffer0, long v) throws IOException {
        }

        @Override  // okio.Source
        public Timeout timeout() {
        }
    }

    private static final long FILE_HEADER_SIZE;
    static final ByteString PREFIX_CLEAN;
    static final ByteString PREFIX_DIRTY;
    private static final int SOURCE_FILE;
    private static final int SOURCE_UPSTREAM;
    final Buffer buffer;
    final long bufferMaxSize;
    boolean complete;
    RandomAccessFile file;
    private final ByteString metadata;
    int sourceCount;
    Source upstream;
    final Buffer upstreamBuffer;
    long upstreamPos;
    Thread upstreamReader;

    static {
    }

    private Relay(RandomAccessFile randomAccessFile0, Source source0, long v, ByteString byteString0, long v1) {
    }

    void commit(long v) throws IOException {
    }

    public static Relay edit(File file0, Source source0, ByteString byteString0, long v) throws IOException {
        RandomAccessFile randomAccessFile0 = new RandomAccessFile(file0, "rw");
        Relay relay0 = new Relay(randomAccessFile0, source0, 0L, byteString0, v);
        randomAccessFile0.setLength(0L);
        relay0.writeHeader(Relay.PREFIX_DIRTY, -1L, -1L);
        return relay0;
    }

    boolean isClosed() {
        return this.file == null;
    }

    public ByteString metadata() {
    }

    public Source newSource() {
    }

    public static Relay read(File file0) throws IOException {
        RandomAccessFile randomAccessFile0 = new RandomAccessFile(file0, "rw");
        FileOperator fileOperator0 = new FileOperator(randomAccessFile0.getChannel());
        Buffer buffer0 = new Buffer();
        fileOperator0.read(0L, buffer0, 0x20L);
        if(buffer0.readByteString(((long)Relay.PREFIX_CLEAN.size())).equals(Relay.PREFIX_CLEAN)) {
            long v = buffer0.readLong();
            long v1 = buffer0.readLong();
            Buffer buffer1 = new Buffer();
            fileOperator0.read(v + 0x20L, buffer1, v1);
            return new Relay(randomAccessFile0, null, v, buffer1.readByteString(), 0L);
        }
        throw new IOException("unreadable cache file");
    }

    private void writeHeader(ByteString byteString0, long v, long v1) throws IOException {
    }

    private void writeMetadata(long v) throws IOException {
    }
}

