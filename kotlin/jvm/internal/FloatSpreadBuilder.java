package kotlin.jvm.internal;

public final class FloatSpreadBuilder extends PrimitiveSpreadBuilder {
    private final float[] values;

    public FloatSpreadBuilder(int v) {
        super(v);
        this.values = new float[v];
    }

    public final void IIlllllllll(float f) {
        int v = this.getPosition();
        this.setPosition(v + 1);
        this.values[v] = f;
    }

    protected int Illlllllllll(float[] arr_f) {
    }

    @Override  // kotlin.jvm.internal.PrimitiveSpreadBuilder
    public int Illllllllllllll(Object object0) {
        return this.Illlllllllll(((float[])object0));
    }

    public final float[] erl() {
    }
}

