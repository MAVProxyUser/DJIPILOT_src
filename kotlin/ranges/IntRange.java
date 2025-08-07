package kotlin.ranges;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class IntRange extends IntProgression implements ClosedRange {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final IntRange esg() {
        }
    }

    private static final IntRange nAg;
    public static final Companion nAh;

    static {
    }

    public IntRange(int v, int v1) {
    }

    public boolean contains(int v) {
    }

    @Override  // kotlin.ranges.ClosedRange
    public boolean contains(Comparable comparable0) {
    }

    @Override  // kotlin.ranges.IntProgression
    public boolean equals(Object object0) {
    }

    public Integer esd() {
        return this.getFirst();
    }

    public Integer ese() {
    }

    public static final IntRange esf() {
    }

    @Override  // kotlin.ranges.IntProgression
    public int hashCode() {
    }

    @Override  // kotlin.ranges.ClosedRange
    public Comparable he() {
    }

    @Override  // kotlin.ranges.ClosedRange
    public Comparable hf() {
    }

    @Override  // kotlin.ranges.IntProgression, kotlin.ranges.ClosedRange
    public boolean isEmpty() {
    }

    @Override  // kotlin.ranges.IntProgression
    public String toString() {
        return this.getFirst() + ".." + this.getLast();
    }
}

