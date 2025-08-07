package androidx.annotation;

public @interface Dimension {
    public static final int DP;
    public static final int PX;
    public static final int SP;

    int unit();
}

