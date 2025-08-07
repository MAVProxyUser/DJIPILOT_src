package org.parboiled.common;

public final class Preconditions {
    private static String badElementIndex(int v, int v1, String s) {
    }

    private static String badPositionIndex(int v, int v1, String s) {
    }

    private static String badPositionIndexes(int v, int v1, int v2) {
        if(v >= 0 && v <= v2) {
            return v1 < 0 || v1 > v2 ? Preconditions.badPositionIndex(v1, v2, "end index") : Preconditions.format("end index (%s) must not be less than start index (%s)", new Object[]{v1, v});
        }
        return Preconditions.badPositionIndex(v, v2, "start index");
    }

    public static Object checkArgNotNull(Object object0, String s) {
    }

    public static void checkArgument(boolean z) {
        if(z) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void checkArgument(boolean z, Object object0) {
        if(z) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(object0));
    }

    public static void checkArgument(boolean z, String s, Object[] arr_object) {
    }

    public static int checkElementIndex(int v, int v1) {
        return Preconditions.checkElementIndex(v, v1, "index");
    }

    public static int checkElementIndex(int v, int v1, String s) {
        if(v >= 0 && v < v1) {
            return v;
        }
        throw new IndexOutOfBoundsException(Preconditions.badElementIndex(v, v1, s));
    }

    public static Object checkNotNull(Object object0) {
        if(object0 != null) {
            return object0;
        }
        throw new NullPointerException();
    }

    public static Object checkNotNull(Object object0, Object object1) {
        if(object0 != null) {
            return object0;
        }
        throw new NullPointerException(String.valueOf(object1));
    }

    public static Object checkNotNull(Object object0, String s, Object[] arr_object) {
    }

    public static int checkPositionIndex(int v, int v1) {
    }

    public static int checkPositionIndex(int v, int v1, String s) {
        if(v >= 0 && v <= v1) {
            return v;
        }
        throw new IndexOutOfBoundsException(Preconditions.badPositionIndex(v, v1, s));
    }

    public static void checkPositionIndexes(int v, int v1, int v2) {
    }

    public static void checkState(boolean z) {
    }

    public static void checkState(boolean z, Object object0) {
    }

    public static void checkState(boolean z, String s, Object[] arr_object) {
    }

    static String format(String s, Object[] arr_object) {
    }
}

