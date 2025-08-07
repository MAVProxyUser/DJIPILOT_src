package okio;

import java.io.IOException;

public final class Pipe {
    final class PipeSink implements Sink {
        final PushableTimeout timeout;

        PipeSink(Pipe pipe0) {
        }

        @Override  // okio.Sink
        public void close() throws IOException {
            Sink sink0;
            Buffer buffer0 = Pipe.this.buffer;
            synchronized(buffer0) {
                if(Pipe.this.sinkClosed) {
                    return;
                }
                if(Pipe.access$000(Pipe.this) == null) {
                    if((Pipe.this.sourceClosed) && Pipe.this.buffer.size() > 0L) {
                        throw new IOException("source is closed");
                    }
                    Pipe.this.sinkClosed = true;
                    Pipe.this.buffer.notifyAll();
                    sink0 = null;
                }
                else {
                    sink0 = Pipe.access$000(Pipe.this);
                }
            }
            if(sink0 != null) {
                Timeout timeout0 = sink0.timeout();
                this.timeout.push(timeout0);
                try {
                    sink0.close();
                }
                catch(Throwable throwable1) {
                    this.timeout.pop();
                    throw throwable1;
                }
                this.timeout.pop();
                return;
            }
        }

        @Override  // okio.Sink
        public void flush() throws IOException {
            Sink sink0;
            Buffer buffer0 = Pipe.this.buffer;
            __monitor_enter(buffer0);
            try {
                if(Pipe.this.sinkClosed) {
                    throw new IllegalStateException("closed");
                }
                if(Pipe.access$000(Pipe.this) == null) {
                    if((Pipe.this.sourceClosed) && Pipe.this.buffer.size() > 0L) {
                        throw new IOException("source is closed");
                    }
                    sink0 = null;
                }
                else {
                    sink0 = Pipe.access$000(Pipe.this);
                }
                __monitor_exit(buffer0);
            }
            catch(Throwable throwable0) {
                goto label_23;
            }
            if(sink0 != null) {
                Timeout timeout0 = sink0.timeout();
                this.timeout.push(timeout0);
                try {
                    sink0.flush();
                }
                catch(Throwable throwable1) {
                    this.timeout.pop();
                    throw throwable1;
                }
                this.timeout.pop();
                return;
            }
            return;
            try {
                throw new IllegalStateException("closed");
            label_23:
                __monitor_exit(buffer0);
            }
            catch(Throwable throwable0) {
                goto label_23;
            }
            throw throwable0;
        }

        @Override  // okio.Sink
        public Timeout timeout() {
        }

        @Override  // okio.Sink
        public void write(Buffer buffer0, long v) throws IOException {
        }
    }

    final class PipeSource implements Source {
        final Timeout timeout;

        PipeSource(Pipe pipe0) {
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

    final Buffer buffer;
    private Sink foldedSink;
    final long maxBufferSize;
    private final Sink sink;
    boolean sinkClosed;
    private final Source source;
    boolean sourceClosed;

    public Pipe(long v) {
    }

    static Sink access$000(Pipe pipe0) {
    }

    public void fold(Sink sink0) throws IOException {
    }

    public final Sink sink() {
    }

    public final Source source() {
    }
}

