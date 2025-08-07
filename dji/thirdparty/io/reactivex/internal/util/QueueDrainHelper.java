package dji.thirdparty.io.reactivex.internal.util;

import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.BooleanSupplier;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.queue.SpscArrayQueue;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

public final class QueueDrainHelper {
    static final long COMPLETED_MASK;
    static final long REQUESTED_MASK;

    public static boolean checkTerminated(boolean z, boolean z1, Observer observer0, boolean z2, SimpleQueue simpleQueue0, Disposable disposable0, ObservableQueueDrain observableQueueDrain0) {
    }

    public static boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, boolean z2, SimpleQueue simpleQueue0, QueueDrain queueDrain0) {
        if(queueDrain0.cancelled()) {
            simpleQueue0.clear();
            return true;
        }
        if(z) {
            if(!z2) {
                Throwable throwable1 = queueDrain0.error();
                if(throwable1 != null) {
                    simpleQueue0.clear();
                    subscriber0.onError(throwable1);
                    return true;
                }
                if(z1) {
                    subscriber0.onComplete();
                    return true;
                }
            }
            else if(z1) {
                Throwable throwable0 = queueDrain0.error();
                if(throwable0 != null) {
                    subscriber0.onError(throwable0);
                    return true;
                }
                subscriber0.onComplete();
                return true;
            }
        }
        return false;
    }

    public static SimpleQueue createQueue(int v) {
        return v < 0 ? new SpscLinkedArrayQueue(-v) : new SpscArrayQueue(v);
    }

    public static void drainLoop(SimpleQueue simpleQueue0, Observer observer0, boolean z, Disposable disposable0, ObservableQueueDrain observableQueueDrain0) {
    }

    public static void drainLoop(SimpleQueue simpleQueue0, Subscriber subscriber0, boolean z, QueueDrain queueDrain0) {
        Object object0;
        int v = 1;
        do {
            if(QueueDrainHelper.checkTerminated(queueDrain0.done(), simpleQueue0.isEmpty(), subscriber0, z, simpleQueue0, queueDrain0)) {
                return;
            }
            long v1 = queueDrain0.requested();
            long v2 = 0L;
            while(v2 != v1) {
                boolean z1 = queueDrain0.done();
                try {
                    object0 = simpleQueue0.poll();
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    subscriber0.onError(throwable0);
                    return;
                }
                boolean z2 = object0 == null;
                if(QueueDrainHelper.checkTerminated(z1, z2, subscriber0, z, simpleQueue0, queueDrain0)) {
                    return;
                }
                if(z2) {
                    break;
                }
                if(!queueDrain0.accept(subscriber0, object0)) {
                    continue;
                }
                ++v2;
            }
            if(v2 != 0L && v1 != 0x7FFFFFFFFFFFFFFFL) {
                queueDrain0.produced(v2);
            }
            v = queueDrain0.leave(-v);
        }
        while(v != 0);
    }

    public static void drainMaxLoop(SimpleQueue simpleQueue0, Subscriber subscriber0, boolean z, Disposable disposable0, QueueDrain queueDrain0) {
    }

    static boolean isCancelled(BooleanSupplier booleanSupplier0) {
        try {
            return booleanSupplier0.getAsBoolean();
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            return true;
        }
    }

    public static void postComplete(Subscriber subscriber0, Queue queue0, AtomicLong atomicLong0, BooleanSupplier booleanSupplier0) {
    }

    static boolean postCompleteDrain(long v, Subscriber subscriber0, Queue queue0, AtomicLong atomicLong0, BooleanSupplier booleanSupplier0) {
        long v1 = v & 0x8000000000000000L;
        while(true) {
        label_1:
            if(v1 != v) {
                if(QueueDrainHelper.isCancelled(booleanSupplier0)) {
                    return true;
                }
                Object object0 = queue0.poll();
                if(object0 == null) {
                    subscriber0.onComplete();
                    return true;
                }
                subscriber0.onNext(object0);
                ++v1;
                goto label_1;
            }
            if(QueueDrainHelper.isCancelled(booleanSupplier0)) {
                return true;
            }
            if(queue0.isEmpty()) {
                subscriber0.onComplete();
                return true;
            }
            v = atomicLong0.get();
            if(v != v1) {
                goto label_1;
            }
            long v2 = atomicLong0.addAndGet(-(v1 & 0x7FFFFFFFFFFFFFFFL));
            if((0x7FFFFFFFFFFFFFFFL & v2) == 0L) {
                return false;
            }
            v = v2;
            v1 = v2 & 0x8000000000000000L;
        }
    }

    public static boolean postCompleteRequest(long v, Subscriber subscriber0, Queue queue0, AtomicLong atomicLong0, BooleanSupplier booleanSupplier0) {
        do {
            long v1 = atomicLong0.get();
        }
        while(!atomicLong0.compareAndSet(v1, BackpressureHelper.addCap(0x7FFFFFFFFFFFFFFFL & v1, v) | v1 & 0x8000000000000000L));
        if(v1 == 0x8000000000000000L) {
            QueueDrainHelper.postCompleteDrain(v | 0x8000000000000000L, subscriber0, queue0, atomicLong0, booleanSupplier0);
            return true;
        }
        return false;
    }

    public static void request(Subscription subscription0, int v) {
    }
}

