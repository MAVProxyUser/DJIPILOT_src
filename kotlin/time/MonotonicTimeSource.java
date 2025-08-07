package kotlin.time;

import java.util.concurrent.TimeUnit;

public final class MonotonicTimeSource extends AbstractLongTimeSource implements TimeSource {
    public static final MonotonicTimeSource nDI;

    static {
        MonotonicTimeSource.nDI = new MonotonicTimeSource();
    }

    private MonotonicTimeSource() {
        super(TimeUnit.NANOSECONDS);
    }

    @Override  // kotlin.time.AbstractLongTimeSource
    protected long etR() {
        return System.nanoTime();
    }

    @Override
    public String toString() {
    }
}

