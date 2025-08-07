package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class QueueDrainHelper {
    static final long COMPLETED_MASK;
    static final long REQUESTED_MASK;

    public static SimpleQueue Wp(int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BooleanSupplier booleanSupplier0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Subscriber subscriber0, Queue queue0, AtomicLong atomicLong0, BooleanSupplier booleanSupplier0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimplePlainQueue simplePlainQueue0, Observer observer0, boolean z, Disposable disposable0, ObservableQueueDrain observableQueueDrain0) {
        int v = 1;
        do {
            if(QueueDrainHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableQueueDrain0.done(), simplePlainQueue0.isEmpty(), observer0, z, simplePlainQueue0, disposable0, observableQueueDrain0)) {
                return;
            }
            while(true) {
            label_3:
                boolean z1 = observableQueueDrain0.done();
                Object object0 = simplePlainQueue0.poll();
                boolean z2 = object0 == null;
                if(QueueDrainHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z1, z2, observer0, z, simplePlainQueue0, disposable0, observableQueueDrain0)) {
                    return;
                }
                if(!z2) {
                    observableQueueDrain0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observer0, object0);
                    goto label_3;
                }
                v = observableQueueDrain0.leave(-v);
                if(v != 0) {
                    break;
                }
                return;
            }
        }
        while(true);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimplePlainQueue simplePlainQueue0, Subscriber subscriber0, boolean z, Disposable disposable0, QueueDrain queueDrain0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0, Queue queue0, AtomicLong atomicLong0, BooleanSupplier booleanSupplier0) {
        long v;
        if(queue0.isEmpty()) {
            subscriber0.onComplete();
            return;
        }
        if(QueueDrainHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(atomicLong0.get(), subscriber0, queue0, atomicLong0, booleanSupplier0)) {
            return;
        }
        do {
            v = atomicLong0.get();
            if((v & 0x8000000000000000L) != 0L) {
                return;
            }
        }
        while(!atomicLong0.compareAndSet(v, v | 0x8000000000000000L));
        if(v != 0L) {
            QueueDrainHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v | 0x8000000000000000L, subscriber0, queue0, atomicLong0, booleanSupplier0);
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscription subscription0, int v) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Subscriber subscriber0, Queue queue0, AtomicLong atomicLong0, BooleanSupplier booleanSupplier0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Observer observer0, boolean z2, SimpleQueue simpleQueue0, Disposable disposable0, ObservableQueueDrain observableQueueDrain0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Subscriber subscriber0, boolean z2, SimpleQueue simpleQueue0, QueueDrain queueDrain0) {
    }
}

