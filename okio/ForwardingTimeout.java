package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class ForwardingTimeout extends Timeout {
    private Timeout delegate;

    public ForwardingTimeout(Timeout timeout0) {
    }

    @Override  // okio.Timeout
    public Timeout clearDeadline() {
        return this.delegate.clearDeadline();
    }

    @Override  // okio.Timeout
    public Timeout clearTimeout() {
        return this.delegate.clearTimeout();
    }

    @Override  // okio.Timeout
    public long deadlineNanoTime() {
    }

    @Override  // okio.Timeout
    public Timeout deadlineNanoTime(long v) {
    }

    public final Timeout delegate() {
        return this.delegate;
    }

    @Override  // okio.Timeout
    public boolean hasDeadline() {
        return this.delegate.hasDeadline();
    }

    public final ForwardingTimeout setDelegate(Timeout timeout0) {
        if(timeout0 != null) {
            this.delegate = timeout0;
            return this;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override  // okio.Timeout
    public void throwIfReached() throws IOException {
    }

    @Override  // okio.Timeout
    public Timeout timeout(long v, TimeUnit timeUnit0) {
    }

    @Override  // okio.Timeout
    public long timeoutNanos() {
    }
}

