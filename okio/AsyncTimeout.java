package okio;

import java.io.IOException;

public class AsyncTimeout extends Timeout {
    static final class Watchdog extends Thread {
        Watchdog() {
            super("Okio Watchdog");
            this.setDaemon(true);
        }

        @Override
        public void run() {
        }
    }

    private static final long IDLE_TIMEOUT_MILLIS;
    private static final long IDLE_TIMEOUT_NANOS;
    private static final int TIMEOUT_WRITE_SIZE;
    static AsyncTimeout head;
    private boolean inQueue;
    private AsyncTimeout next;
    private long timeoutAt;

    static {
    }

    static AsyncTimeout awaitTimeout() throws InterruptedException {
    }

    private static boolean cancelScheduledTimeout(AsyncTimeout asyncTimeout0) {
    }

    public final void enter() {
    }

    final IOException exit(IOException iOException0) throws IOException {
    }

    final void exit(boolean z) throws IOException {
        if((this.exit()) && (z)) {
            throw this.newTimeoutException(null);
        }
    }

    public final boolean exit() {
    }

    protected IOException newTimeoutException(IOException iOException0) {
    }

    private long remainingNanos(long v) {
        return this.timeoutAt - v;
    }

    private static void scheduleTimeout(AsyncTimeout asyncTimeout0, long v, boolean z) {
    }

    public final Sink sink(Sink sink0) {

        class okio.AsyncTimeout.1 implements Sink {
            final Sink val$sink;

            okio.AsyncTimeout.1(Sink sink0) {
                AsyncTimeout.this = asyncTimeout0;
                this.val$sink = sink0;
                super();
            }

            @Override  // okio.Sink
            public void close() throws IOException {
            }

            @Override  // okio.Sink
            public void flush() throws IOException {
                AsyncTimeout.this.enter();
                try {
                    this.val$sink.flush();
                }
                catch(IOException iOException0) {
                    try {
                        throw AsyncTimeout.this.exit(iOException0);
                    }
                    catch(Throwable throwable0) {
                        AsyncTimeout.this.exit(false);
                        throw throwable0;
                    }
                }
                catch(Throwable throwable0) {
                    AsyncTimeout.this.exit(false);
                    throw throwable0;
                }
                AsyncTimeout.this.exit(true);
            }

            @Override  // okio.Sink
            public Timeout timeout() {
            }

            @Override
            public String toString() {
            }

            @Override  // okio.Sink
            public void write(Buffer buffer0, long v) throws IOException {
            }
        }

    }

    public final Source source(Source source0) {

        class okio.AsyncTimeout.2 implements Source {
            final Source val$source;

            okio.AsyncTimeout.2(AsyncTimeout asyncTimeout0, Source source0) {
            }

            @Override  // okio.Source
            public void close() throws IOException {
            }

            @Override  // okio.Source
            public long read(Buffer buffer0, long v) throws IOException {
                long v1;
                AsyncTimeout.this.enter();
                try {
                    v1 = this.val$source.read(buffer0, v);
                }
                catch(IOException iOException0) {
                    try {
                        throw AsyncTimeout.this.exit(iOException0);
                    }
                    catch(Throwable throwable0) {
                        AsyncTimeout.this.exit(false);
                        throw throwable0;
                    }
                }
                catch(Throwable throwable0) {
                    AsyncTimeout.this.exit(false);
                    throw throwable0;
                }
                AsyncTimeout.this.exit(true);
                return v1;
            }

            @Override  // okio.Source
            public Timeout timeout() {
            }

            @Override
            public String toString() {
            }
        }

    }

    protected void timedOut() {
    }
}

