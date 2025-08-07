package dji.thirdparty.io.reactivex.exceptions;

import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;

public final class Exceptions {
    private Exceptions() {
        throw new IllegalStateException("No instances!");
    }

    public static RuntimeException propagate(Throwable throwable0) {
        throw ExceptionHelper.wrapOrThrow(throwable0);
    }

    public static void throwIfFatal(Throwable throwable0) {
    }
}

