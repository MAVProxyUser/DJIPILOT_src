package kotlin.jvm.internal;

public final class ByteSpreadBuilder extends PrimitiveSpreadBuilder {
    private final byte[] nyW;

    public ByteSpreadBuilder(int v) {
        super(v);
        this.nyW = new byte[v];
    }

    public final void Illlllllllll(byte b) {
        int v = this.getPosition();
        this.setPosition(v + 1);
        this.nyW[v] = b;
    }

    @Override  // kotlin.jvm.internal.PrimitiveSpreadBuilder
    public int Illllllllllllll(Object object0) {
    }

    protected int az(byte[] arr_b) {
    }

    public final byte[] eqq() {
    }
}

