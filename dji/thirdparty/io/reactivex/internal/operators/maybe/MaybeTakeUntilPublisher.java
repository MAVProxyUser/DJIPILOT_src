package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeTakeUntilPublisher extends AbstractMaybeWithUpstream {
    static final class TakeUntilMainMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        static final class TakeUntilOtherMaybeObserver extends AtomicReference implements Subscriber {
            final TakeUntilMainMaybeObserver parent;
            private static final long serialVersionUID;

            TakeUntilOtherMaybeObserver(TakeUntilMainMaybeObserver maybeTakeUntilPublisher$TakeUntilMainMaybeObserver0) {
                this.parent = maybeTakeUntilPublisher$TakeUntilMainMaybeObserver0;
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

        final MaybeObserver actual;
        final TakeUntilOtherMaybeObserver other;
        private static final long serialVersionUID;

        TakeUntilMainMaybeObserver(MaybeObserver maybeObserver0) {
            this.actual = maybeObserver0;
            this.other = new TakeUntilOtherMaybeObserver(this);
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
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
            SubscriptionHelper.cancel(this.other);
            if(this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.actual.onSuccess(object0);
            }
        }

        void otherComplete() {
        }

        void otherError(Throwable throwable0) {
            if(DisposableHelper.dispose(this)) {
                this.actual.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }
    }

    final Publisher other;

    public MaybeTakeUntilPublisher(MaybeSource maybeSource0, Publisher publisher0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
    }
}

