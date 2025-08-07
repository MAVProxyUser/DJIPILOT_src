package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.internal.util.HalfSerializer;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class FlowableWithLatestFromMany extends AbstractFlowableWithUpstream {
    static final class WithLatestFromSubscriber extends AtomicInteger implements Subscriber, Subscription {
        final Subscriber actual;
        final Function combiner;
        volatile boolean done;
        final AtomicThrowable error;
        final AtomicLong requested;
        final AtomicReference s;
        private static final long serialVersionUID;
        final WithLatestInnerSubscriber[] subscribers;
        final AtomicReferenceArray values;

        WithLatestFromSubscriber(Subscriber subscriber0, Function function0, int v) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void cancelAllBut(int v) {
        }

        void innerComplete(int v, boolean z) {
            if(!z) {
                this.done = true;
                this.cancelAllBut(v);
                HalfSerializer.onComplete(this.actual, this, this.error);
            }
        }

        void innerError(int v, Throwable throwable0) {
            this.done = true;
            SubscriptionHelper.cancel(this.s);
            this.cancelAllBut(v);
            HalfSerializer.onError(this.actual, throwable0, this, this.error);
        }

        void innerNext(int v, Object object0) {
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
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            SubscriptionHelper.deferredRequest(this.s, this.requested, v);
        }

        void subscribe(Publisher[] arr_publisher, int v) {
        }
    }

    static final class WithLatestInnerSubscriber extends AtomicReference implements Disposable, Subscriber {
        boolean hasValue;
        final int index;
        final WithLatestFromSubscriber parent;
        private static final long serialVersionUID;

        WithLatestInnerSubscriber(WithLatestFromSubscriber flowableWithLatestFromMany$WithLatestFromSubscriber0, int v) {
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

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.parent.innerError(this.index, throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Function combiner;
    final Publisher[] otherArray;
    final Iterable otherIterable;

    public FlowableWithLatestFromMany(Publisher publisher0, Iterable iterable0, Function function0) {
        super(publisher0);
        this.otherArray = null;
        this.otherIterable = iterable0;
        this.combiner = function0;
    }

    public FlowableWithLatestFromMany(Publisher publisher0, Publisher[] arr_publisher, Function function0) {
        super(publisher0);
        this.otherArray = arr_publisher;
        this.otherIterable = null;
        this.combiner = function0;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {

        class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableWithLatestFromMany.1 implements Function {
            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableWithLatestFromMany.1(FlowableWithLatestFromMany flowableWithLatestFromMany0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }
}

