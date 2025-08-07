package kotlin.ranges;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class CharRange extends CharProgression implements ClosedRange {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final CharRange erX() {
        }
    }

    private static final CharRange nzX;
    public static final Companion nzY;

    static {
    }

    public CharRange(char c, char c1) {
    }

    public boolean contains(char c) {
    }

    @Override  // kotlin.ranges.ClosedRange
    public boolean contains(Comparable comparable0) {
    }

    @Override  // kotlin.ranges.CharProgression
    public boolean equals(Object object0) {
        return ((object0 instanceof CharRange)) && ((this.isEmpty()) && (((CharRange)object0).isEmpty()) || this.erR() == ((CharRange)object0).erR() && this.erS() == ((CharRange)object0).erS());
    }

    public Character erU() {
    }

    public Character erV() {
        return Character.valueOf(this.erS());
    }

    public static final CharRange erW() {
    }

    @Override  // kotlin.ranges.CharProgression
    public int hashCode() {
        return this.isEmpty() ? -1 : this.erR() * 0x1F + this.erS();
    }

    @Override  // kotlin.ranges.ClosedRange
    public Comparable he() {
    }

    @Override  // kotlin.ranges.ClosedRange
    public Comparable hf() {
    }

    @Override  // kotlin.ranges.CharProgression, kotlin.ranges.ClosedRange
    public boolean isEmpty() {
    }

    @Override  // kotlin.ranges.CharProgression
    public String toString() {
    }
}

