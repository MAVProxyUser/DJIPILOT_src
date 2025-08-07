package androidx.annotation;

public @interface VisibleForTesting {
    public static final int NONE;
    public static final int PACKAGE_PRIVATE;
    public static final int PRIVATE;
    public static final int PROTECTED;

    int otherwise();
}

