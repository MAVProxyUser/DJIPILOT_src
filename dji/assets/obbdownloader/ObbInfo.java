package dji.assets.obbdownloader;

public abstract class ObbInfo {
    private static final byte[] iSD;

    static {
    }

    public long cNB() {
        return 0L;
    }

    public abstract int cNb();

    public abstract long cNc();

    public int cNd() {
    }

    public abstract String getPublicKey();

    public byte[] getSalt() {
    }
}

