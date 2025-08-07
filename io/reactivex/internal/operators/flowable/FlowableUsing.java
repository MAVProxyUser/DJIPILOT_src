package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableUsing extends Flowable {
    static final class UsingSubscriber extends AtomicBoolean implements FlowableSubscriber, Subscription {
        final Consumer disposer;
        final Subscriber downstream;
        final boolean eager;
        final Object resource;
        private static final long serialVersionUID;
        Subscription upstream;

        UsingSubscriber(Subscriber subscriber0, Object object0, Consumer consumer0, boolean z) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
            this.disposeAfter();
            this.upstream.cancel();
        }

        void disposeAfter() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Consumer disposer;
    final boolean eager;
    final Function nks;
    final Callable resourceSupplier;

    public FlowableUsing(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

