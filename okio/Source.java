package okio;

import java.io.Closeable;
import java.io.IOException;

public interface Source extends Closeable {
    @Override
    void close() throws IOException;

    long read(Buffer arg1, long arg2) throws IOException;

    Timeout timeout();
}

