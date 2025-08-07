package androidx.collection;

class ContainerHelpers {
    static final int[] EMPTY_INTS;
    static final long[] EMPTY_LONGS;
    static final Object[] vT;

    static {
    }

    public static int Il(int v) {
    }

    public static int Ill(int v) {
    }

    public static int Illl(int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1) {
        int v2 = v - 1;
        int v3 = 0;
        while(v3 <= v2) {
            int v4 = v3 + v2 >>> 1;
            int v5 = arr_v[v4];
            if(v5 < v1) {
                v3 = v4 + 1;
                continue;
            }
            if(v5 > v1) {
                v2 = v4 - 1;
                continue;
            }
            return v4;
        }
        return ~v3;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v, int v, long v1) {
    }

    public static boolean equal(Object object0, Object object1) {
    }
}

