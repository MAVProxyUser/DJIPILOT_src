package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import org.reactivestreams.Subscription;

public final class FlowableCountSingle extends Single implements FuseToFlowable {
    static final class CountSubscriber implements FlowableSubscriber, Disposable {
        long count;
        final SingleObserver downstream;
        Subscription upstream;

        CountSubscriber(SingleObserver singleObserver0) {
            this.downstream = singleObserver0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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
    }

    final Flowable nja;

    public FlowableCountSingle(Flowable flowable0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        CountSubscriber flowableCountSingle$CountSubscriber0 = new CountSubscriber(singleObserver0);
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableCountSingle$CountSubscriber0);
    }

    @Override  // io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable eiH() {
    }
}

