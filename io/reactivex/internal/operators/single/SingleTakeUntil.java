package io.reactivex.internal.operators.single;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

public final class SingleTakeUntil extends Single {
    static final class TakeUntilMainObserver extends AtomicReference implements SingleObserver, Disposable {
        final SingleObserver downstream;
        final TakeUntilOtherSubscriber other;
        private static final long serialVersionUID;

        TakeUntilMainObserver(SingleObserver singleObserver0) {
            this.downstream = singleObserver0;
            this.other = new TakeUntilOtherSubscriber(this);
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.setOnce(this, disposable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }

        void otherError(Throwable throwable0) {
        }
    }

    static final class TakeUntilOtherSubscriber extends AtomicReference implements FlowableSubscriber {
        final TakeUntilMainObserver parent;
        private static final long serialVersionUID;

        TakeUntilOtherSubscriber(TakeUntilMainObserver singleTakeUntil$TakeUntilMainObserver0) {
        }

        public void dispose() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(SubscriptionHelper.cancel(this)) {
                CancellationException cancellationException0 = new CancellationException();
                this.parent.otherError(cancellationException0);
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Publisher other;
    final SingleSource source;

    public SingleTakeUntil(SingleSource singleSource0, Publisher publisher0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

