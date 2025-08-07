package io.reactivex.exceptions;

public final class Exceptions {
    private Exceptions() {
        throw new IllegalStateException("No instances!");
    }

    public static RuntimeException propagate(Throwable throwable0) {
    }

    public static void throwIfFatal(Throwable throwable0) {
    }
}

