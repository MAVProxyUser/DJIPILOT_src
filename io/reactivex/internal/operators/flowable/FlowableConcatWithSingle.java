package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;

public final class FlowableConcatWithSingle extends AbstractFlowableWithUpstream {
    static final class ConcatWithSubscriber extends SinglePostCompleteSubscriber implements SingleObserver {
        SingleSource other;
        final AtomicReference otherDisposable;
        private static final long serialVersionUID;

        ConcatWithSubscriber(Subscriber subscriber0, SingleSource singleSource0) {
        }

        @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // io.reactivex.SingleObserver, org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.setOnce(this.otherDisposable, disposable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final SingleSource other;

    public FlowableConcatWithSingle(Flowable flowable0, SingleSource singleSource0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ConcatWithSubscriber(subscriber0, this.other));
    }
}

