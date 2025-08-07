package okio;

import java.io.IOException;

public abstract class ForwardingSource implements Source {
    private final Source delegate;

    public ForwardingSource(Source source0) {
    }

    @Override  // okio.Source
    public void close() throws IOException {
    }

    public final Source delegate() {
        return this.delegate;
    }

    @Override  // okio.Source
    public long read(Buffer buffer0, long v) throws IOException {
    }

    @Override  // okio.Source
    public Timeout timeout() {
    }

    @Override
    public String toString() {
    }
}

