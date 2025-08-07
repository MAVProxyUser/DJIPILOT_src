package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleTakeUntil extends Single {
    static final class TakeUntilMainObserver extends AtomicReference implements SingleObserver, Disposable {
        final SingleObserver actual;
        final TakeUntilOtherSubscriber other;
        private static final long serialVersionUID;

        TakeUntilMainObserver(SingleObserver singleObserver0) {
            this.actual = singleObserver0;
            this.other = new TakeUntilOtherSubscriber(this);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.setOnce(this, disposable0);
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }

        void otherError(Throwable throwable0) {
        }
    }

    static final class TakeUntilOtherSubscriber extends AtomicReference implements Subscriber {
        final TakeUntilMainObserver parent;
        private static final long serialVersionUID;

        TakeUntilOtherSubscriber(TakeUntilMainObserver singleTakeUntil$TakeUntilMainObserver0) {
        }

        public void dispose() {
            SubscriptionHelper.cancel(this);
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
    }

    final Publisher other;
    final SingleSource source;

    public SingleTakeUntil(SingleSource singleSource0, Publisher publisher0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

