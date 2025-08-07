package com.google.firebase.components;

public final class Preconditions {
    public static void checkArgument(boolean z, String s) {
    }

    public static Object checkNotNull(Object object0) {
        if(object0 != null) {
            return object0;
        }
        throw new NullPointerException();
    }

    public static Object checkNotNull(Object object0, String s) {
    }

    public static void checkState(boolean z, String s) {
        if(z) {
            return;
        }
        throw new IllegalStateException(s);
    }
}

