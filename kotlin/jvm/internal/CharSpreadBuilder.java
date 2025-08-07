package kotlin.jvm.internal;

public final class CharSpreadBuilder extends PrimitiveSpreadBuilder {
    private final char[] nza;

    public CharSpreadBuilder(int v) {
        super(v);
        this.nza = new char[v];
    }

    @Override  // kotlin.jvm.internal.PrimitiveSpreadBuilder
    public int Illllllllllllll(Object object0) {
    }

    protected int Kkkkkk(char[] arr_c) {
    }

    public final void Wwwwwwwwwwwwwwwwww(char c) {
        int v = this.getPosition();
        this.setPosition(v + 1);
        this.nza[v] = c;
    }

    public final char[] eqw() {
    }
}

