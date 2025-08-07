package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

public abstract class AbstractLongTimeSource implements TimeSource {
    static final class LongTimeMark extends TimeMark {
        private final double nDx;
        private final AbstractLongTimeSource nDy;
        private final long startedAt;

        private LongTimeMark(long v, AbstractLongTimeSource abstractLongTimeSource0, double f) {
        }

        public LongTimeMark(long v, AbstractLongTimeSource abstractLongTimeSource0, double f, DefaultConstructorMarker defaultConstructorMarker0) {
            this(v, abstractLongTimeSource0, f);
        }

        @Override  // kotlin.time.TimeMark
        public TimeMark Uuu(double f) {
        }

        @Override  // kotlin.time.TimeMark
        public double etQ() {
        }
    }

    private final TimeUnit unit;

    public AbstractLongTimeSource(TimeUnit timeUnit0) {
    }

    @Override  // kotlin.time.TimeSource
    public TimeMark etO() {
    }

    protected final TimeUnit etP() {
    }

    protected abstract long etR();
}

