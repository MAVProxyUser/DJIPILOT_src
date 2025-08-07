package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Logger;
import javax.annotation.Nullable;

public final class Okio {
    static final Logger logger;

    static {
    }

    public static Sink appendingSink(File file0) throws FileNotFoundException {
        if(file0 != null) {
            return Okio.sink(new FileOutputStream(file0, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static Sink blackhole() {
        return new Sink() {
            @Override  // okio.Sink
            public void close() throws IOException {
            }

            @Override  // okio.Sink
            public void flush() throws IOException {
            }

            @Override  // okio.Sink
            public Timeout timeout() {
            }

            @Override  // okio.Sink
            public void write(Buffer buffer0, long v) throws IOException {
            }
        };
    }

    public static BufferedSink buffer(Sink sink0) {
    }

    public static BufferedSource buffer(Source source0) {
    }

    static boolean isAndroidGetsocknameError(AssertionError assertionError0) {
    }

    public static Sink sink(File file0) throws FileNotFoundException {
    }

    public static Sink sink(OutputStream outputStream0) {
    }

    private static Sink sink(OutputStream outputStream0, Timeout timeout0) {
        if(outputStream0 != null) {
            if(timeout0 != null) {
                return new Sink(timeout0, outputStream0) {
                    final OutputStream val$out;
                    final Timeout val$timeout;

                    @Override  // okio.Sink
                    public void close() throws IOException {
                        this.val$out.close();
                    }

                    @Override  // okio.Sink
                    public void flush() throws IOException {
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
                };
            }
            throw new IllegalArgumentException("timeout == null");
        }
        throw new IllegalArgumentException("out == null");
    }

    public static Sink sink(Socket socket0) throws IOException {
        if(socket0 != null) {
            if(socket0.getOutputStream() != null) {
                AsyncTimeout asyncTimeout0 = Okio.timeout(socket0);
                return asyncTimeout0.sink(Okio.sink(socket0.getOutputStream(), asyncTimeout0));
            }
            throw new IOException("socket\'s output stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static Sink sink(Path path0, OpenOption[] arr_openOption) throws IOException {
    }

    public static Source source(File file0) throws FileNotFoundException {
    }

    public static Source source(InputStream inputStream0) {
    }

    private static Source source(InputStream inputStream0, Timeout timeout0) {

        final class okio.Okio.2 implements Source {
            final InputStream val$in;
            final Timeout val$timeout;

            okio.Okio.2(Timeout timeout0, InputStream inputStream0) {
                this.val$timeout = timeout0;
                this.val$in = inputStream0;
                super();
            }

            @Override  // okio.Source
            public void close() throws IOException {
            }

            @Override  // okio.Source
            public long read(Buffer buffer0, long v) throws IOException {
                int v1 = Long.compare(v, 0L);
                if(v1 >= 0) {
                    if(v1 == 0) {
                        return 0L;
                    }
                    try {
                        this.val$timeout.throwIfReached();
                        Segment segment0 = buffer0.writableSegment(1);
                        int v2 = this.val$in.read(segment0.data, segment0.limit, ((int)Math.min(v, 0x2000 - segment0.limit)));
                        if(v2 == -1) {
                            return -1L;
                        }
                        segment0.limit += v2;
                        buffer0.size += (long)v2;
                        return (long)v2;
                    }
                    catch(AssertionError assertionError0) {
                        if(Okio.isAndroidGetsocknameError(assertionError0)) {
                            throw new IOException(assertionError0);
                        }
                        throw assertionError0;
                    }
                }
                throw new IllegalArgumentException("byteCount < 0: " + v);
            }

            @Override  // okio.Source
            public Timeout timeout() {
            }

            @Override
            public String toString() {
            }
        }

    }

    public static Source source(Socket socket0) throws IOException {
    }

    public static Source source(Path path0, OpenOption[] arr_openOption) throws IOException {
    }

    private static AsyncTimeout timeout(Socket socket0) {

        final class okio.Okio.4 extends AsyncTimeout {
            final Socket val$socket;

            okio.Okio.4(Socket socket0) {
            }

            @Override  // okio.AsyncTimeout
            protected IOException newTimeoutException(@Nullable IOException iOException0) {
                IOException iOException1 = new SocketTimeoutException("timeout");
                if(iOException0 != null) {
                    ((InterruptedIOException)iOException1).initCause(iOException0);
                }
                return iOException1;
            }

            @Override  // okio.AsyncTimeout
            protected void timedOut() {
            }
        }

    }
}

