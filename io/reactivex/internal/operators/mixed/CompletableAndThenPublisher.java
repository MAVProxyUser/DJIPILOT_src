package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class CompletableAndThenPublisher extends Flowable {
    static final class AndThenPublisherSubscriber extends AtomicReference implements CompletableObserver, FlowableSubscriber, Subscription {
        final Subscriber downstream;
        Publisher other;
        final AtomicLong requested;
        private static final long serialVersionUID;
        Disposable upstream;

        AndThenPublisherSubscriber(Subscriber subscriber0, Publisher publisher0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.CompletableObserver, org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // io.reactivex.CompletableObserver, org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Publisher other;
    final CompletableSource source;

    public CompletableAndThenPublisher(CompletableSource completableSource0, Publisher publisher0) {
        this.source = completableSource0;
        this.other = publisher0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

