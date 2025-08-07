package okhttp3.internal.cache2;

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
            Relay relay2;
            long v6;
            long v5;
            long v3;
            int v2;
            long v1;
            if(this.fileOperator != null) {
                Relay relay0 = Relay.this;
                __monitor_enter(relay0);
                try {
                    while(true) {
                    label_3:
                        v1 = Relay.this.upstreamPos;
                        if(this.sourcePos != v1) {
                            break;
                        }
                        if(Relay.this.complete) {
                            __monitor_exit(relay0);
                            return -1L;
                        }
                        if(Relay.this.upstreamReader != null) {
                            this.timeout.waitUntilNotified(Relay.this);
                            goto label_3;
                        }
                        Relay.this.upstreamReader = Thread.currentThread();
                        v2 = 1;
                        __monitor_exit(relay0);
                        goto label_19;
                    }
                    v3 = v1 - Relay.this.buffer.size();
                    if(this.sourcePos >= v3) {
                        goto label_71;
                    }
                    __monitor_exit(relay0);
                }
                catch(Throwable throwable0) {
                    goto label_77;
                }
                v2 = 2;
            label_19:
                if(v2 == 2) {
                    long v4 = Math.min(v, v1 - this.sourcePos);
                    this.fileOperator.read(this.sourcePos + 0x20L, buffer0, v4);
                    this.sourcePos += v4;
                    return v4;
                }
                try {
                    v5 = Relay.this.upstream.read(Relay.this.upstreamBuffer, Relay.this.bufferMaxSize);
                    if(v5 != -1L) {
                        goto label_36;
                    }
                    Relay.this.commit(v1);
                }
                catch(Throwable throwable1) {
                    goto label_52;
                }
                Relay relay1 = Relay.this;
                synchronized(relay1) {
                    Relay.this.upstreamReader = null;
                    Relay.this.notifyAll();
                    return -1L;
                }
                try {
                label_36:
                    v6 = Math.min(v5, v);
                    Relay.this.upstreamBuffer.copyTo(buffer0, 0L, v6);
                    this.sourcePos += v6;
                    this.fileOperator.write(v1 + 0x20L, Relay.this.upstreamBuffer.clone(), v5);
                    relay2 = Relay.this;
                    __monitor_enter(relay2);
                }
                catch(Throwable throwable1) {
                    goto label_52;
                }
                try {
                    Relay.this.buffer.write(Relay.this.upstreamBuffer, v5);
                    if(Relay.this.buffer.size() > Relay.this.bufferMaxSize) {
                        Relay.this.buffer.skip(Relay.this.buffer.size() - Relay.this.bufferMaxSize);
                    }
                    Relay.this.upstreamPos += v5;
                    __monitor_exit(relay2);
                    goto label_62;
                label_49:
                    __monitor_exit(relay2);
                }
                catch(Throwable throwable3) {
                    goto label_49;
                }
                try {
                    throw throwable3;
                }
                catch(Throwable throwable1) {
                }
            label_52:
                Relay relay3 = Relay.this;
                synchronized(relay3) {
                    Relay.this.upstreamReader = null;
                    Relay.this.notifyAll();
                    __monitor_exit(relay3);
                }
                throw throwable1;
            label_62:
                Relay relay4 = Relay.this;
                synchronized(relay4) {
                    Relay.this.upstreamReader = null;
                    Relay.this.notifyAll();
                    return v6;
                }
                try {
                label_71:
                    long v7 = Math.min(v, v1 - this.sourcePos);
                    Relay.this.buffer.copyTo(buffer0, this.sourcePos - v3, v7);
                    this.sourcePos += v7;
                    __monitor_exit(relay0);
                    return v7;
                label_77:
                    __monitor_exit(relay0);
                }
                catch(Throwable throwable0) {
                    goto label_77;
                }
                throw throwable0;
            }
            throw new IllegalStateException("closed");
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
    }

    boolean isClosed() {
    }

    public ByteString metadata() {
    }

    public Source newSource() {
    }

    public static Relay read(File file0) throws IOException {
    }

    private void writeHeader(ByteString byteString0, long v, long v1) throws IOException {
    }

    private void writeMetadata(long v) throws IOException {
        Buffer buffer0 = new Buffer();
        buffer0.write(this.metadata);
        new FileOperator(this.file.getChannel()).write(0x20L + v, buffer0, ((long)this.metadata.size()));
    }
}

