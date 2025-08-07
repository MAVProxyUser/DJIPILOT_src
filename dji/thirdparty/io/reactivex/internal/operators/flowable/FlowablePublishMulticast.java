package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.EmptySubscription;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowablePublishMulticast extends AbstractFlowableWithUpstream {
    static final class MulticastProcessor extends Flowable implements Disposable, Subscriber {
        static final MulticastSubscription[] EMPTY;
        static final MulticastSubscription[] TERMINATED;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final int prefetch;
        volatile SimpleQueue queue;
        final AtomicReference s;
        int sourceMode;
        final AtomicReference subscribers;
        final AtomicInteger wip;

        static {
        }

        MulticastProcessor(int v, boolean z) {
        }

        boolean add(MulticastSubscription flowablePublishMulticast$MulticastSubscription0) {
        }

        void completeAll() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
        }

        void errorAll(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            if(!this.done) {
                this.done = true;
                this.drain();
            }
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

        void remove(MulticastSubscription flowablePublishMulticast$MulticastSubscription0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Flowable
        public void subscribeActual(Subscriber subscriber0) {
        }
    }

    static final class MulticastSubscription extends AtomicLong implements Subscription {
        final Subscriber actual;
        final MulticastProcessor parent;
        private static final long serialVersionUID;

        MulticastSubscription(Subscriber subscriber0, MulticastProcessor flowablePublishMulticast$MulticastProcessor0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        public boolean isCancelled() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class OutputCanceller implements Subscriber, Subscription {
        final Subscriber actual;
        final MulticastProcessor processor;
        Subscription s;

        OutputCanceller(Subscriber subscriber0, MulticastProcessor flowablePublishMulticast$MulticastProcessor0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            this.s.cancel();
            this.processor.dispose();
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
            if(SubscriptionHelper.validate(this.s, subscription0)) {
                this.s = subscription0;
                this.actual.onSubscribe(this);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final boolean delayError;
    final int prefetch;
    final Function selector;

    public FlowablePublishMulticast(Publisher publisher0, Function function0, int v, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        Publisher publisher0;
        MulticastProcessor flowablePublishMulticast$MulticastProcessor0 = new MulticastProcessor(this.prefetch, this.delayError);
        try {
            publisher0 = (Publisher)ObjectHelper.requireNonNull(this.selector.apply(flowablePublishMulticast$MulticastProcessor0), "selector returned a null Publisher");
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, subscriber0);
            return;
        }
        publisher0.subscribe(new OutputCanceller(subscriber0, flowablePublishMulticast$MulticastProcessor0));
        this.source.subscribe(flowablePublishMulticast$MulticastProcessor0);
    }
}

