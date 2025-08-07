package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

public class Timeout {
    public static final Timeout NONE;
    private long deadlineNanoTime;
    private boolean hasDeadline;
    private long timeoutNanos;

    static {
    }

    public Timeout clearDeadline() {
    }

    public Timeout clearTimeout() {
    }

    public final Timeout deadline(long v, TimeUnit timeUnit0) {
    }

    public long deadlineNanoTime() {
    }

    public Timeout deadlineNanoTime(long v) {
        this.hasDeadline = true;
        this.deadlineNanoTime = v;
        return this;
    }

    public boolean hasDeadline() {
        return this.hasDeadline;
    }

    static long minTimeout(long v, long v1) {
    }

    public void throwIfReached() throws IOException {
    }

    public Timeout timeout(long v, TimeUnit timeUnit0) {
    }

    public long timeoutNanos() {
    }

    public final void waitUntilNotified(Object object0) throws InterruptedIOException {
        try {
            boolean z = this.hasDeadline();
            long v = this.timeoutNanos();
            long v1 = 0L;
            if(!z && v == 0L) {
                object0.wait();
                return;
            }
            long v2 = System.nanoTime();
            if((z) && v != 0L) {
                v = Math.min(v, this.deadlineNanoTime() - v2);
            }
            else if(z) {
                v = this.deadlineNanoTime() - v2;
            }
            if(v > 0L) {
                object0.wait(v / 1000000L, ((int)(v - 1000000L * (v / 1000000L))));
                v1 = System.nanoTime() - v2;
            }
            if(v1 < v) {
                return;
            }
            throw new InterruptedIOException("timeout");
        }
        catch(InterruptedException unused_ex) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    final class okio.Timeout.1 extends Timeout {
        @Override  // okio.Timeout
        public Timeout deadlineNanoTime(long v) {
        }

        @Override  // okio.Timeout
        public void throwIfReached() throws IOException {
        }

        @Override  // okio.Timeout
        public Timeout timeout(long v, TimeUnit timeUnit0) {
            return this;
        }
    }

}

