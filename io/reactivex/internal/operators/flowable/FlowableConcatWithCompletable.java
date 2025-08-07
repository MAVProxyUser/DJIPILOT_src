package io.reactivex.internal.operators.flowable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableConcatWithCompletable extends AbstractFlowableWithUpstream {
    static final class ConcatWithSubscriber extends AtomicReference implements CompletableObserver, FlowableSubscriber, Subscription {
        final Subscriber downstream;
        boolean inCompletable;
        CompletableSource other;
        private static final long serialVersionUID;
        Subscription upstream;

        ConcatWithSubscriber(Subscriber subscriber0, CompletableSource completableSource0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.CompletableObserver, org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // io.reactivex.CompletableObserver, org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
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

    final CompletableSource other;

    public FlowableConcatWithCompletable(Flowable flowable0, CompletableSource completableSource0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

