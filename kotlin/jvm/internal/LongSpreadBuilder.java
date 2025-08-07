package kotlin.jvm.internal;

public final class LongSpreadBuilder extends PrimitiveSpreadBuilder {
    private final long[] values;

    public LongSpreadBuilder(int v) {
    }

    @Override  // kotlin.jvm.internal.PrimitiveSpreadBuilder
    public int Illllllllllllll(Object object0) {
    }

    protected int OO0(long[] arr_v) {
    }

    public final void add(long v) {
        int v1 = this.getPosition();
        this.setPosition(v1 + 1);
        this.values[v1] = v;
    }

    public final long[] toArray() {
    }
}

