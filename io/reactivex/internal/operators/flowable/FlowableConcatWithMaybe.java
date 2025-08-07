package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;

public final class FlowableConcatWithMaybe extends AbstractFlowableWithUpstream {
    static final class ConcatWithSubscriber extends SinglePostCompleteSubscriber implements MaybeObserver {
        boolean inMaybe;
        MaybeSource other;
        final AtomicReference otherDisposable;
        private static final long serialVersionUID;

        ConcatWithSubscriber(Subscriber subscriber0, MaybeSource maybeSource0) {
        }

        @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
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
            ++this.produced;
            this.downstream.onNext(object0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final MaybeSource other;

    public FlowableConcatWithMaybe(Flowable flowable0, MaybeSource maybeSource0) {
        super(flowable0);
        this.other = maybeSource0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

