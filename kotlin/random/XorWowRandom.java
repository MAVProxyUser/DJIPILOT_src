package kotlin.random;

public final class XorWowRandom extends Random {
    private int nzS;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;

    public XorWowRandom(int v, int v1) {
    }

    public XorWowRandom(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    @Override  // kotlin.random.Random
    public int YG(int v) {
    }

    @Override  // kotlin.random.Random
    public int nextInt() {
        int v = this.x ^ this.x >>> 2;
        this.x = this.y;
        this.y = this.z;
        this.z = this.w;
        this.w = this.v;
        int v1 = v ^ v << 1 ^ this.v ^ this.v << 4;
        this.v = v1;
        this.nzS += 0x587C5;
        return v1 + this.nzS;
    }
}

