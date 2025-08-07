package okio;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

public interface Sink extends Closeable, Flushable {
    @Override
    void close() throws IOException;

    @Override
    void flush() throws IOException;

    Timeout timeout();

    void write(Buffer arg1, long arg2) throws IOException;
}

