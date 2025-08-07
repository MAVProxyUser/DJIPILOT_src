package kotlin.ranges;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UIntRange extends UIntProgression implements ClosedRange {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final UIntRange esu() {
        }
    }

    private static final UIntRange nAr;
    public static final Companion nAs;

    static {
        UIntRange.nAs = new Companion(null);
        UIntRange.nAr = new UIntRange(-1, 0, null);
    }

    private UIntRange(int v, int v1) {
        super(v, v1, 1, null);
    }

    public UIntRange(int v, int v1, DefaultConstructorMarker defaultConstructorMarker0) {
        this(v, v1);
    }

    public boolean Xt(int v) {
    }

    @Override  // kotlin.ranges.ClosedRange
    public boolean contains(Comparable comparable0) {
    }

    @Override  // kotlin.ranges.UIntProgression
    public boolean equals(Object object0) {
    }

    public int esr() {
        return this.esp();
    }

    public int ess() {
    }

    public static final UIntRange est() {
    }

    @Override  // kotlin.ranges.UIntProgression
    public int hashCode() {
        return this.isEmpty() ? -1 : this.esp() * 0x1F + this.esq();
    }

    @Override  // kotlin.ranges.ClosedRange
    public Comparable he() {
    }

    @Override  // kotlin.ranges.ClosedRange
    public Comparable hf() {
    }

    @Override  // kotlin.ranges.UIntProgression, kotlin.ranges.ClosedRange
    public boolean isEmpty() {
    }

    @Override  // kotlin.ranges.UIntProgression
    public String toString() {
    }
}

