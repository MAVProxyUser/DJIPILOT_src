package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class FlowableUsing extends Flowable {
    static final class UsingSubscriber extends AtomicBoolean implements Subscriber, Subscription {
        final Subscriber actual;
        final Consumer disposer;
        final boolean eager;
        final Object resource;
        Subscription s;
        private static final long serialVersionUID;

        UsingSubscriber(Subscriber subscriber0, Object object0, Consumer consumer0, boolean z) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        void disposeAfter() {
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
        }
    }

    final Consumer disposer;
    final boolean eager;
    final Callable resourceSupplier;
    final Function sourceSupplier;

    public FlowableUsing(Callable callable0, Function function0, Consumer consumer0, boolean z) {
        this.resourceSupplier = callable0;
        this.sourceSupplier = function0;
        this.disposer = consumer0;
        this.eager = z;
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

