package io.reactivex.internal.util;

import io.reactivex.exceptions.CompositeException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ExceptionHelper {
    static final class Termination extends Throwable {
        private static final long serialVersionUID;

        Termination() {
            super("No further exceptions");
        }

        @Override
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    public static final Throwable TERMINATED;

    static {
        ExceptionHelper.TERMINATED = new Termination();
    }

    private ExceptionHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static String Kkkkkkkkkkkkkkkkkkkkkkk(long v, TimeUnit timeUnit0) {
        return "The source did not signal an event for " + v + " " + timeUnit0.toString().toLowerCase() + " and has been terminated.";
    }

    public static boolean addThrowable(AtomicReference atomicReference0, Throwable throwable0) {
        do {
            Throwable throwable1 = (Throwable)atomicReference0.get();
            if(throwable1 == ExceptionHelper.TERMINATED) {
                return false;
            }
            Throwable throwable2 = throwable1 == null ? throwable0 : new CompositeException(new Throwable[]{throwable1, throwable0});
        }
        while(!atomicReference0.compareAndSet(throwable1, throwable2));
        return true;
    }

    public static Exception ap(Throwable throwable0) throws Throwable {
    }

    public static List flatten(Throwable throwable0) {
    }

    public static Throwable terminate(AtomicReference atomicReference0) {
    }

    public static RuntimeException wrapOrThrow(Throwable throwable0) {
    }
}

