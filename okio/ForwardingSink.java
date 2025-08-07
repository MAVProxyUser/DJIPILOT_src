package okio;

import java.io.IOException;

public abstract class ForwardingSink implements Sink {
    private final Sink delegate;

    public ForwardingSink(Sink sink0) {
    }

    @Override  // okio.Sink
    public void close() throws IOException {
    }

    public final Sink delegate() {
    }

    @Override  // okio.Sink
    public void flush() throws IOException {
    }

    @Override  // okio.Sink
    public Timeout timeout() {
        return this.delegate.timeout();
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.delegate.toString() + ")";
    }

    @Override  // okio.Sink
    public void write(Buffer buffer0, long v) throws IOException {
    }
}

