package kotlin.ranges;

final class ClosedDoubleRange implements ClosedFloatingPointRange {
    private final double nAa;
    private final double nzZ;

    public ClosedDoubleRange(double f, double f1) {
    }

    public boolean IIlllllll(double f) {
    }

    public boolean O00(double f, double f1) {
    }

    @Override  // kotlin.ranges.ClosedFloatingPointRange
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparable comparable0, Comparable comparable1) {
    }

    @Override  // kotlin.ranges.ClosedFloatingPointRange
    public boolean contains(Comparable comparable0) {
    }

    @Override
    public boolean equals(Object object0) {
        return ((object0 instanceof ClosedDoubleRange)) && ((this.isEmpty()) && (((ClosedDoubleRange)object0).isEmpty()) || this.nzZ == ((ClosedDoubleRange)object0).nzZ && this.nAa == ((ClosedDoubleRange)object0).nAa);
    }

    public Double erY() {
    }

    public Double erZ() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // kotlin.ranges.ClosedRange
    public Comparable he() {
        return this.erZ();
    }

    @Override  // kotlin.ranges.ClosedRange
    public Comparable hf() {
        return this.erY();
    }

    @Override  // kotlin.ranges.ClosedFloatingPointRange
    public boolean isEmpty() {
    }

    @Override
    public String toString() {
    }
}

