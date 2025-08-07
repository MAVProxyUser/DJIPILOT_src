package com.loc;

import java.util.List;

public final class ca extends bx {
    private static ca b;

    static {
    }

    private static String a(String s) {
    }

    public final byte[] a(byte[] arr_b, byte[] arr_b1, List list0) {
        if(list0 == null) {
            return null;
        }
        try {
            int v = list0.size();
            if(v > 0 && arr_b != null) {
                this.a();
                int v1 = ch.a(this.a, arr_b);
                int[] arr_v = new int[v];
                int v2 = 0;
                for(int v3 = 0; v3 < v; ++v3) {
                    ce ce0 = (ce)list0.get(v3);
                    int v4 = cm.a(this.a, ce0.b());
                    arr_v[v3] = cm.a(this.a, ((byte)ce0.a()), v4);
                }
                int v5 = ch.a(this.a, arr_v);
                if(arr_b1 != null) {
                    v2 = ch.b(this.a, arr_b1);
                }
                int v6 = ch.a(this.a, v1, v2, v5);
                this.a.c(v6);
                return this.a.c();
            }
        }
        catch(Throwable throwable0) {
            dk.a(throwable0);
        }
        return null;
    }

    public static ca b() {
    }

    public final byte[] c() {
    }
}

