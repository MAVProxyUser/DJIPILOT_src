package kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class KotlinVersion implements Comparable {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    private final int major;
    private final int minor;
    private final int nvE;
    public static final int nvF;
    public static final KotlinVersion nvG;
    public static final Companion nvH;
    private final int version;

    static {
        KotlinVersion.nvH = new Companion(null);
        KotlinVersion.nvG = new KotlinVersion(1, 4, 10);
    }

    public KotlinVersion(int v, int v1) {
    }

    public KotlinVersion(int v, int v1, int v2) {
    }

    public final boolean IIllllllll(int v, int v1, int v2) {
    }

    private final int IIlllllllll(int v, int v1, int v2) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KotlinVersion kotlinVersion0) {
    }

    @Override
    public int compareTo(Object object0) {
    }

    public final boolean dI(int v, int v1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public final int getMajor() {
    }

    public final int getMinor() {
    }

    public final int getPatch() {
    }

    @Override
    public int hashCode() {
        return this.version;
    }

    @Override
    public String toString() {
        return this.major + '.' + this.minor + '.' + this.nvE;
    }
}

