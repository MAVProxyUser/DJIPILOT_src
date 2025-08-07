package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeTimeoutPublisher extends AbstractMaybeWithUpstream {
    static final class TimeoutFallbackMaybeObserver extends AtomicReference implements MaybeObserver {
        final MaybeObserver actual;
        private static final long serialVersionUID;

        TimeoutFallbackMaybeObserver(MaybeObserver maybeObserver0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.setOnce(this, disposable0);
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    static final class TimeoutMainMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final MaybeObserver actual;
        final MaybeSource fallback;
        final TimeoutOtherMaybeObserver other;
        final TimeoutFallbackMaybeObserver otherObserver;
        private static final long serialVersionUID;

        TimeoutMainMaybeObserver(MaybeObserver maybeObserver0, MaybeSource maybeSource0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
            SubscriptionHelper.cancel(this.other);
            TimeoutFallbackMaybeObserver maybeTimeoutPublisher$TimeoutFallbackMaybeObserver0 = this.otherObserver;
            if(maybeTimeoutPublisher$TimeoutFallbackMaybeObserver0 != null) {
                DisposableHelper.dispose(maybeTimeoutPublisher$TimeoutFallbackMaybeObserver0);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        public void otherComplete() {
        }

        public void otherError(Throwable throwable0) {
        }
    }

    static final class TimeoutOtherMaybeObserver extends AtomicReference implements Subscriber {
        final TimeoutMainMaybeObserver parent;
        private static final long serialVersionUID;

        TimeoutOtherMaybeObserver(TimeoutMainMaybeObserver maybeTimeoutPublisher$TimeoutMainMaybeObserver0) {
            this.parent = maybeTimeoutPublisher$TimeoutMainMaybeObserver0;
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

    final MaybeSource fallback;
    final Publisher other;

    public MaybeTimeoutPublisher(MaybeSource maybeSource0, Publisher publisher0, MaybeSource maybeSource1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

