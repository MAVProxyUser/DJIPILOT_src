package dji.thirdparty.rx.internal.util;

import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.exceptions.MissingBackpressureException;
import dji.thirdparty.rx.internal.operators.NotificationLite;
import dji.thirdparty.rx.internal.util.unsafe.SpmcArrayQueue;
import dji.thirdparty.rx.internal.util.unsafe.SpscArrayQueue;
import java.util.Queue;

public class RxRingBuffer implements Subscription {
    public static final int SIZE;
    public static ObjectPool SPMC_POOL;
    public static ObjectPool SPSC_POOL;
    static int _size;
    private static final NotificationLite on;
    private final ObjectPool pool;
    private Queue queue;
    private final int size;
    public volatile Object terminalState;

    static {
    }

    RxRingBuffer() {
        this(new SynchronizedQueue(RxRingBuffer.SIZE), RxRingBuffer.SIZE);
    }

    private RxRingBuffer(ObjectPool objectPool0, int v) {
    }

    private RxRingBuffer(Queue queue0, int v) {
    }

    public boolean accept(Object object0, Observer observer0) {
    }

    public Throwable asError(Object object0) {
    }

    public int available() {
    }

    public int capacity() {
    }

    public int count() {
    }

    public static RxRingBuffer getSpmcInstance() {
    }

    public static RxRingBuffer getSpscInstance() {
    }

    public Object getValue(Object object0) {
    }

    public boolean isCompleted(Object object0) {
    }

    public boolean isEmpty() {
        return this.queue == null ? true : this.queue.isEmpty();
    }

    public boolean isError(Object object0) {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
    }

    public void onCompleted() {
    }

    public void onError(Throwable throwable0) {
    }

    public void onNext(Object object0) throws MissingBackpressureException {
    }

    public Object peek() {
    }

    public Object poll() {
    }

    public void release() {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public void unsubscribe() {
    }

    final class dji.thirdparty.rx.internal.util.RxRingBuffer.1 extends ObjectPool {
        dji.thirdparty.rx.internal.util.RxRingBuffer.1() {
            super();
        }

        protected SpscArrayQueue createObject() {
            return new SpscArrayQueue(RxRingBuffer.SIZE);
        }

        @Override  // dji.thirdparty.rx.internal.util.ObjectPool
        protected Object createObject() {
        }
    }


    final class dji.thirdparty.rx.internal.util.RxRingBuffer.2 extends ObjectPool {
        protected SpmcArrayQueue createObject() {
            return new SpmcArrayQueue(RxRingBuffer.SIZE);
        }

        @Override  // dji.thirdparty.rx.internal.util.ObjectPool
        protected Object createObject() {
        }
    }

}

