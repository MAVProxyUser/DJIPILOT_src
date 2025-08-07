package kotlin.random;

import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public abstract class Random {
    public static final class Default extends Random {
        private Default() {
        }

        public Default(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        @Override  // kotlin.random.Random
        public byte[] Illlllllllllllllllllll(byte[] arr_b, int v, int v1) {
        }

        @Override  // kotlin.random.Random
        public int YG(int v) {
        }

        @Override  // kotlin.random.Random
        public byte[] YH(int v) {
        }

        @Override  // kotlin.random.Random
        public byte[] aA(byte[] arr_b) {
        }

        @Override  // kotlin.random.Random
        public boolean nextBoolean() {
        }

        @Override  // kotlin.random.Random
        public double nextDouble() {
            return Random.nzQ.nextDouble();
        }

        @Override  // kotlin.random.Random
        public double nextDouble(double f) {
        }

        @Override  // kotlin.random.Random
        public double nextDouble(double f, double f1) {
        }

        @Override  // kotlin.random.Random
        public float nextFloat() {
        }

        @Override  // kotlin.random.Random
        public int nextInt() {
        }

        @Override  // kotlin.random.Random
        public int nextInt(int v) {
        }

        @Override  // kotlin.random.Random
        public int nextInt(int v, int v1) {
        }

        @Override  // kotlin.random.Random
        public long nextLong() {
        }

        @Override  // kotlin.random.Random
        public long nextLong(long v) {
        }

        @Override  // kotlin.random.Random
        public long nextLong(long v, long v1) {
        }
    }

    private static final Random nzQ;
    public static final Default nzR;

    static {
        Random.nzR = new Default(null);
        Random.nzQ = PlatformImplementationsKt.nyt.epW();
    }

    public byte[] Illlllllllllllllllllll(byte[] arr_b, int v, int v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "array");
        int v3 = 1;
        if(v >= 0 && arr_b.length >= v && v1 >= 0 && arr_b.length >= v1) {
            if(v > v1) {
                v3 = 0;
            }
            if(v3 != 0) {
                int v4 = v;
                for(int v5 = 0; v5 < (v1 - v) / 4; ++v5) {
                    int v6 = this.nextInt();
                    arr_b[v4] = (byte)v6;
                    arr_b[v4 + 1] = (byte)(v6 >>> 8);
                    arr_b[v4 + 2] = (byte)(v6 >>> 16);
                    arr_b[v4 + 3] = (byte)(v6 >>> 24);
                    v4 += 4;
                }
                int v7 = v1 - v4;
                int v8 = this.YG(v7 * 8);
                for(int v2 = 0; v2 < v7; ++v2) {
                    arr_b[v4 + v2] = (byte)(v8 >>> v2 * 8);
                }
                return arr_b;
            }
            throw new IllegalArgumentException(("fromIndex (" + v + ") must be not greater than toIndex (" + v1 + ").").toString());
        }
        throw new IllegalArgumentException(("fromIndex (" + v + ") or toIndex (" + v1 + ") are out of range: 0.." + arr_b.length + '.').toString());
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Random random0, byte[] arr_b, int v, int v1, int v2, Object object0) {
    }

    public abstract int YG(int arg1);

    public byte[] YH(int v) {
    }

    public byte[] aA(byte[] arr_b) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "array");
        return this.Illlllllllllllllllllll(arr_b, 0, arr_b.length);
    }

    public boolean nextBoolean() {
    }

    public double nextDouble() {
    }

    public double nextDouble(double f) {
    }

    public double nextDouble(double f, double f1) {
    }

    public float nextFloat() {
    }

    public int nextInt() {
    }

    public int nextInt(int v) {
    }

    public int nextInt(int v, int v1) {
    }

    public long nextLong() {
    }

    public long nextLong(long v) {
    }

    public long nextLong(long v, long v1) {
    }
}

