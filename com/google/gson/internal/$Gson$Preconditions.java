package com.google.gson.internal;

public final class .Gson.Preconditions {
    private .Gson.Preconditions() {
        throw new UnsupportedOperationException();
    }

    public static void checkArgument(boolean z) {
        if(z) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static Object checkNotNull(Object object0) {
        if(object0 != null) {
            return object0;
        }
        throw new NullPointerException();
    }
}

