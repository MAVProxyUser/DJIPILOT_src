package androidx.core.util;

import java.util.Locale;

public final class Preconditions {
    public static int Ccccccc(int v) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, String s) {
        if(v >= v1) {
            if(v <= v2) {
                return v;
            }
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", s, v1, v2));
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", s, v1, v2));
    }

    public static void checkArgument(boolean z) {
    }

    public static void checkArgument(boolean z, Object object0) {
        if(z) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(object0));
    }

    public static Object checkNotNull(Object object0) {
        if(object0 != null) {
            return object0;
        }
        throw new NullPointerException();
    }

    public static Object checkNotNull(Object object0, Object object1) {
    }

    public static void checkState(boolean z) {
    }

    public static void checkState(boolean z, String s) {
    }
}

