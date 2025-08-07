package kotlin.jvm.internal;

public abstract class PrimitiveSpreadBuilder {
    private final Object[] nzp;
    private int position;
    private final int size;

    public PrimitiveSpreadBuilder(int v) {
        this.size = v;
        this.nzp = new Object[this.size];
    }

    protected abstract int Illllllllllllll(Object arg1);

    protected final Object Kk(Object object0, Object object1) {
        int v4;
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(object0, "values");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(object1, "result");
        int v = this.size - 1;
        int v1 = 0;
        if(v >= 0) {
            int v3 = 0;
            v4 = 0;
            for(int v2 = 0; true; ++v2) {
                Object object2 = this.nzp[v2];
                if(object2 != null) {
                    if(v3 < v2) {
                        int v5 = v2 - v3;
                        System.arraycopy(object0, v3, object1, v4, v5);
                        v4 += v5;
                    }
                    int v6 = this.Illllllllllllll(object2);
                    System.arraycopy(object2, 0, object1, v4, v6);
                    v4 += v6;
                    v3 = v2 + 1;
                }
                if(v2 == v) {
                    break;
                }
            }
            v1 = v3;
        }
        else {
            v4 = 0;
        }
        int v7 = this.size;
        if(v1 < v7) {
            System.arraycopy(object0, v1, object1, v4, v7 - v1);
        }
        return object1;
    }

    private static void erA() {
    }

    public final void gM(Object object0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(object0, "spreadArgument");
        int v = this.position;
        this.position = v + 1;
        this.nzp[v] = object0;
    }

    protected final int getPosition() {
    }

    protected final void setPosition(int v) {
    }

    protected final int size() {
    }
}

