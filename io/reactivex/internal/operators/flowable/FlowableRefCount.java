package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableRefCount extends Flowable {
    static final class RefConnection extends AtomicReference implements Consumer, Runnable {
        boolean connected;
        boolean disconnectedEarly;
        final FlowableRefCount parent;
        private static final long serialVersionUID;
        long subscriberCount;
        Disposable timer;

        RefConnection(FlowableRefCount flowableRefCount0) {
            this.parent = flowableRefCount0;
        }

        public void Wwwwwwwwwwwwwwwwww(Disposable disposable0) throws Exception {
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        @Override
        public void run() {
            this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
    }

    static final class RefCountSubscriber extends AtomicBoolean implements FlowableSubscriber, Subscription {
        final RefConnection connection;
        final Subscriber downstream;
        final FlowableRefCount parent;
        private static final long serialVersionUID;
        Subscription upstream;

        RefCountSubscriber(Subscriber subscriber0, FlowableRefCount flowableRefCount0, RefConnection flowableRefCount$RefConnection0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            this.upstream.cancel();
            if(this.compareAndSet(false, true)) {
                this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.connection);
            }
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.compareAndSet(false, true)) {
                this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.connection);
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
            this.upstream.request(v);
        }
    }

    RefConnection connection;
    final int n;
    final ConnectableFlowable njg;
    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public FlowableRefCount(ConnectableFlowable connectableFlowable0) {
    }

    public FlowableRefCount(ConnectableFlowable connectableFlowable0, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RefConnection flowableRefCount$RefConnection0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RefConnection flowableRefCount$RefConnection0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RefConnection flowableRefCount$RefConnection0) {
        synchronized(this) {
            if(this.connection != null && this.connection == flowableRefCount$RefConnection0) {
                long v = flowableRefCount$RefConnection0.subscriberCount - 1L;
                flowableRefCount$RefConnection0.subscriberCount = v;
                if(v == 0L && (flowableRefCount$RefConnection0.connected)) {
                    if(this.timeout == 0L) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableRefCount$RefConnection0);
                        return;
                    }
                    SequentialDisposable sequentialDisposable0 = new SequentialDisposable();
                    flowableRefCount$RefConnection0.timer = sequentialDisposable0;
                    sequentialDisposable0.replace(this.scheduler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableRefCount$RefConnection0, this.timeout, this.unit));
                    return;
                }
                return;
            }
            return;
        }
    }
}

