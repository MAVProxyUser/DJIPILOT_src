package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.CompositeException;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeDelayOtherPublisher extends AbstractMaybeWithUpstream {
    static final class DelayMaybeObserver implements MaybeObserver, Disposable {
        Disposable d;
        final OtherSubscriber other;
        final Publisher otherSource;

        DelayMaybeObserver(MaybeObserver maybeObserver0, Publisher publisher0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            this.d = DisposableHelper.DISPOSED;
            this.other.error = throwable0;
            this.subscribeNext();
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        void subscribeNext() {
        }
    }

    static final class OtherSubscriber extends AtomicReference implements Subscriber {
        final MaybeObserver actual;
        Throwable error;
        private static final long serialVersionUID;
        Object value;

        OtherSubscriber(MaybeObserver maybeObserver0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            Throwable throwable1 = this.error;
            if(throwable1 == null) {
                this.actual.onError(throwable0);
                return;
            }
            CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable1, throwable0});
            this.actual.onError(compositeException0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.setOnce(this, subscription0)) {
                subscription0.request(0x7FFFFFFFFFFFFFFFL);
            }
        }
    }

    final Publisher other;

    public MaybeDelayOtherPublisher(MaybeSource maybeSource0, Publisher publisher0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

