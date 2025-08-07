package org.msgpack.core;

public final class Preconditions {
    private static String badElementIndex(int v, int v1, String s) {
    }

    private static String badPositionIndex(int v, int v1, String s) {
    }

    private static String badPositionIndexes(int v, int v1, int v2) {
    }

    public static void checkArgument(boolean z) {
        if(z) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void checkArgument(boolean z, Object object0) {
    }

    public static void checkArgument(boolean z, String s, Object[] arr_object) {
        if(z) {
            return;
        }
        throw new IllegalArgumentException(Preconditions.format(s, arr_object));
    }

    public static int checkElementIndex(int v, int v1) {
        return Preconditions.checkElementIndex(v, v1, "index");
    }

    public static int checkElementIndex(int v, int v1, String s) {
    }

    public static Object checkNotNull(Object object0) {
    }

    public static Object checkNotNull(Object object0, Object object1) {
    }

    public static Object checkNotNull(Object object0, String s, Object[] arr_object) {
    }

    public static int checkPositionIndex(int v, int v1) {
    }

    public static int checkPositionIndex(int v, int v1, String s) {
    }

    public static void checkPositionIndexes(int v, int v1, int v2) {
        if(v >= 0 && v1 >= v && v1 <= v2) {
            return;
        }
        throw new IndexOutOfBoundsException(Preconditions.badPositionIndexes(v, v1, v2));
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

