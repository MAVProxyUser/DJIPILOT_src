package org.objectweb.asm;

public class Label {
    int a;
    int b;
    int c;
    private int d;
    private int[] e;
    int f;
    int g;
    Frame h;
    Label i;
    public Object info;
    Edge j;
    Label k;

    private void a(int v, int v1) {
    }

    Label a() {
    }

    void a(long v, int v1) {
    }

    void a(MethodWriter methodWriter0, ByteVector byteVector0, int v, boolean z) {
    }

    boolean a(long v) {
    }

    boolean a(Label label0) {
        if((this.a & 0x400) != 0 && (label0.a & 0x400) != 0) {
            for(int v = 0; true; ++v) {
                int[] arr_v = this.e;
                if(v >= arr_v.length) {
                    return false;
                }
                if((arr_v[v] & label0.e[v]) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    boolean a(MethodWriter methodWriter0, int v, byte[] arr_b) {
    }

    void b(Label label0, long v, int v1) {
    }

    public int getOffset() {
        if((this.a & 2) != 0) {
            return this.c;
        }
        throw new IllegalStateException("Label offset position has not been resolved yet");
    }

    @Override
    public String toString() {
        return "L" + System.identityHashCode(this);
    }
}

