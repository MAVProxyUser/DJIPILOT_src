package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Scheduler.Worker;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableDebounceTimed extends AbstractFlowableWithUpstream {
    static final class DebounceEmitter extends AtomicReference implements Disposable, Runnable {
        final long idx;
        final AtomicBoolean once;
        final DebounceTimedSubscriber parent;
        private static final long serialVersionUID;
        final Object value;

        DebounceEmitter(Object object0, long v, DebounceTimedSubscriber flowableDebounceTimed$DebounceTimedSubscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void emit() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override
        public void run() {
        }

        public void setResource(Disposable disposable0) {
        }
    }

    static final class DebounceTimedSubscriber extends AtomicLong implements Subscriber, Subscription {
        final Subscriber actual;
        boolean done;
        volatile long index;
        Subscription s;
        private static final long serialVersionUID;
        final long timeout;
        final SequentialDisposable timer;
        final TimeUnit unit;
        final Worker worker;

        DebounceTimedSubscriber(Subscriber subscriber0, long v, TimeUnit timeUnit0, Worker scheduler$Worker0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void emit(long v, Object object0, DebounceEmitter flowableDebounceTimed$DebounceEmitter0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            DisposableHelper.dispose(this.timer);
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
    }

    final Scheduler scheduler;
    final long timeout;
    final TimeUnit unit;

    public FlowableDebounceTimed(Publisher publisher0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

