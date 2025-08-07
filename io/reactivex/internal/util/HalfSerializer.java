package io.reactivex.internal.util;

import io.reactivex.Observer;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;

public final class HalfSerializer {
    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Object object0, AtomicInteger atomicInteger0, AtomicThrowable atomicThrowable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, Throwable throwable0, AtomicInteger atomicInteger0, AtomicThrowable atomicThrowable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0, AtomicInteger atomicInteger0, AtomicThrowable atomicThrowable0) {
        if(atomicInteger0.getAndIncrement() == 0) {
            Throwable throwable0 = atomicThrowable0.terminate();
            if(throwable0 != null) {
                observer0.onError(throwable0);
                return;
            }
            observer0.onComplete();
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Object object0, AtomicInteger atomicInteger0, AtomicThrowable atomicThrowable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Throwable throwable0, AtomicInteger atomicInteger0, AtomicThrowable atomicThrowable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, AtomicInteger atomicInteger0, AtomicThrowable atomicThrowable0) {
        if(atomicInteger0.getAndIncrement() == 0) {
            Throwable throwable0 = atomicThrowable0.terminate();
            if(throwable0 != null) {
                subscriber0.onError(throwable0);
                return;
            }
            subscriber0.onComplete();
        }
    }
}

