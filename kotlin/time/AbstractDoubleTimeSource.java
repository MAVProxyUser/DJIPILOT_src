package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

public abstract class AbstractDoubleTimeSource implements TimeSource {
    static final class DoubleTimeMark extends TimeMark {
        private final double nDv;
        private final AbstractDoubleTimeSource nDw;
        private final double nDx;

        private DoubleTimeMark(double f, AbstractDoubleTimeSource abstractDoubleTimeSource0, double f1) {
        }

        public DoubleTimeMark(double f, AbstractDoubleTimeSource abstractDoubleTimeSource0, double f1, DefaultConstructorMarker defaultConstructorMarker0) {
        }

        @Override  // kotlin.time.TimeMark
        public TimeMark Uuu(double f) {
        }

        @Override  // kotlin.time.TimeMark
        public double etQ() {
        }
    }

    private final TimeUnit unit;

    public AbstractDoubleTimeSource(TimeUnit timeUnit0) {
    }

    protected abstract double etN();

    @Override  // kotlin.time.TimeSource
    public TimeMark etO() {
    }

    protected final TimeUnit etP() {
    }
}

