package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class MaybeFlatMapPublisher extends Flowable {
    static final class FlatMapPublisherSubscriber extends AtomicReference implements FlowableSubscriber, MaybeObserver, Subscription {
        final Subscriber downstream;
        final Function mapper;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Disposable upstream;

        FlatMapPublisherSubscriber(Subscriber subscriber0, Function function0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.MaybeObserver, org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver, org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Function mapper;
    final MaybeSource source;

    public MaybeFlatMapPublisher(MaybeSource maybeSource0, Function function0) {
        this.source = maybeSource0;
        this.mapper = function0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

