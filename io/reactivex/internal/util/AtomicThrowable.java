package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;

public final class AtomicThrowable extends AtomicReference {
    private static final long serialVersionUID;

    public boolean addThrowable(Throwable throwable0) {
    }

    public boolean isTerminated() {
    }

    public Throwable terminate() {
        return ExceptionHelper.terminate(this);
    }
}

