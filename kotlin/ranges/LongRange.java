package kotlin.ranges;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class LongRange extends LongProgression implements ClosedRange {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final LongRange eso() {
        }
    }

    private static final LongRange nAo;
    public static final Companion nAp;

    static {
    }

    public LongRange(long v, long v1) {
    }

    public boolean Illlllllllllllllllllllllllll(long v) {
        return this.esh() <= v && v <= this.esi();
    }

    @Override  // kotlin.ranges.ClosedRange
    public boolean contains(Comparable comparable0) {
    }

    @Override  // kotlin.ranges.LongProgression
    public boolean equals(Object object0) {
        return ((object0 instanceof LongRange)) && ((this.isEmpty()) && (((LongRange)object0).isEmpty()) || this.esh() == ((LongRange)object0).esh() && this.esi() == ((LongRange)object0).esi());
    }

    public Long esl() {
    }

    public Long esm() {
    }

    public static final LongRange esn() {
    }

    @Override  // kotlin.ranges.LongProgression
    public int hashCode() {
    }

    @Override  // kotlin.ranges.ClosedRange
    public Comparable he() {
    }

    @Override  // kotlin.ranges.ClosedRange
    public Comparable hf() {
        return this.esl();
    }

    @Override  // kotlin.ranges.LongProgression, kotlin.ranges.ClosedRange
    public boolean isEmpty() {
    }

    @Override  // kotlin.ranges.LongProgression
    public String toString() {
    }
}

