package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber;
import dji.thirdparty.io.reactivex.internal.util.QueueDrainHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableBufferTimed extends AbstractFlowableWithUpstream {
    static final class BufferExactBoundedSubscriber extends QueueDrainSubscriber implements Disposable, Subscription, Runnable {
        Collection buffer;
        final Callable bufferSupplier;
        long consumerIndex;
        final int maxSize;
        long producerIndex;
        final boolean restartTimerOnMaxSize;
        Subscription s;
        Disposable timer;
        final long timespan;
        final TimeUnit unit;
        final Worker w;

        BufferExactBoundedSubscriber(Subscriber subscriber0, Callable callable0, long v, TimeUnit timeUnit0, int v1, boolean z, Worker scheduler$Worker0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean accept(Subscriber subscriber0, Object object0) {
        }

        public boolean accept(Subscriber subscriber0, Collection collection0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            Collection collection0;
            this.w.dispose();
            synchronized(this) {
                collection0 = this.buffer;
                this.buffer = null;
            }
            this.queue.offer(collection0);
            this.done = true;
            if(this.enter()) {
                QueueDrainHelper.drainMaxLoop(this.queue, this.actual, false, this, this);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.w.dispose();
            synchronized(this) {
                this.buffer = null;
            }
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override
        public void run() {
        }
    }

    static final class BufferExactUnboundedSubscriber extends QueueDrainSubscriber implements Disposable, Subscription, Runnable {
        Collection buffer;
        final Callable bufferSupplier;
        Subscription s;
        final Scheduler scheduler;
        final AtomicReference timer;
        final long timespan;
        final TimeUnit unit;

        BufferExactUnboundedSubscriber(Subscriber subscriber0, Callable callable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean accept(Subscriber subscriber0, Object object0) {
        }

        public boolean accept(Subscriber subscriber0, Collection collection0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            DisposableHelper.dispose(this.timer);
            this.s.cancel();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancel();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            DisposableHelper.dispose(this.timer);
            synchronized(this) {
                this.buffer = null;
            }
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override
        public void run() {
        }
    }

    static final class BufferSkipBoundedSubscriber extends QueueDrainSubscriber implements Subscription, Runnable {
        final Callable bufferSupplier;
        final List buffers;
        Subscription s;
        final long timeskip;
        final long timespan;
        final TimeUnit unit;
        final Worker w;

        BufferSkipBoundedSubscriber(Subscriber subscriber0, Callable callable0, long v, long v1, TimeUnit timeUnit0, Worker scheduler$Worker0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.subscribers.QueueDrainSubscriber
        public boolean accept(Subscriber subscriber0, Object object0) {
        }

        public boolean accept(Subscriber subscriber0, Collection collection0) {
        }

        static void access$000(BufferSkipBoundedSubscriber flowableBufferTimed$BufferSkipBoundedSubscriber0, Object object0, boolean z, Disposable disposable0) {
        }

        static void access$100(BufferSkipBoundedSubscriber flowableBufferTimed$BufferSkipBoundedSubscriber0, Object object0, boolean z, Disposable disposable0) {
            flowableBufferTimed$BufferSkipBoundedSubscriber0.fastPathOrderedEmitMax(object0, z, disposable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void clear() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {

            class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableBufferTimed.BufferSkipBoundedSubscriber.1 implements Runnable {
                final Collection val$b;

                dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableBufferTimed.BufferSkipBoundedSubscriber.1(BufferSkipBoundedSubscriber flowableBufferTimed$BufferSkipBoundedSubscriber0, Collection collection0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        @Override
        public void run() {

            class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableBufferTimed.BufferSkipBoundedSubscriber.2 implements Runnable {
                final Collection val$b;

                dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableBufferTimed.BufferSkipBoundedSubscriber.2(BufferSkipBoundedSubscriber flowableBufferTimed$BufferSkipBoundedSubscriber0, Collection collection0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    final Callable bufferSupplier;
    final int maxSize;
    final boolean restartTimerOnMaxSize;
    final Scheduler scheduler;
    final long timeskip;
    final long timespan;
    final TimeUnit unit;

    public FlowableBufferTimed(Publisher publisher0, long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, Callable callable0, int v2, boolean z) {
        super(publisher0);
        this.timespan = v;
        this.timeskip = v1;
        this.unit = timeUnit0;
        this.scheduler = scheduler0;
        this.bufferSupplier = callable0;
        this.maxSize = v2;
        this.restartTimerOnMaxSize = z;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

