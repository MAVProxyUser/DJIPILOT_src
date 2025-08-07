package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.subscriptions.FullArbiter;
import dji.thirdparty.io.reactivex.subscribers.DisposableSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableTimeout extends AbstractFlowableWithUpstream {
    interface OnTimeout {
        void onError(Throwable arg1);

        void timeout(long arg1);
    }

    static final class TimeoutInnerSubscriber extends DisposableSubscriber {
        boolean done;
        final long index;
        final OnTimeout parent;

        TimeoutInnerSubscriber(OnTimeout flowableTimeout$OnTimeout0, long v) {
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
    }

    static final class TimeoutOtherSubscriber implements Disposable, OnTimeout, Subscriber {
        final Subscriber actual;
        final FullArbiter arbiter;
        volatile boolean cancelled;
        boolean done;
        final Publisher firstTimeoutIndicator;
        volatile long index;
        final Function itemTimeoutIndicator;
        final Publisher other;
        Subscription s;
        final AtomicReference timeout;

        TimeoutOtherSubscriber(Subscriber subscriber0, Publisher publisher0, Function function0, Publisher publisher1) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableTimeout$OnTimeout, dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableTimeout$OnTimeout
        public void timeout(long v) {
        }
    }

    static final class TimeoutSubscriber implements OnTimeout, Subscriber, Subscription {
        final Subscriber actual;
        volatile boolean cancelled;
        final Publisher firstTimeoutIndicator;
        volatile long index;
        final Function itemTimeoutIndicator;
        Subscription s;
        final AtomicReference timeout;

        TimeoutSubscriber(Subscriber subscriber0, Publisher publisher0, Function function0) {
            this.timeout = new AtomicReference();
            this.actual = subscriber0;
            this.firstTimeoutIndicator = publisher0;
            this.itemTimeoutIndicator = function0;
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableTimeout$OnTimeout, dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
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

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableTimeout$OnTimeout
        public void timeout(long v) {
        }
    }

    final Publisher firstTimeoutIndicator;
    final Function itemTimeoutIndicator;
    final Publisher other;

    public FlowableTimeout(Publisher publisher0, Publisher publisher1, Function function0, Publisher publisher2) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

