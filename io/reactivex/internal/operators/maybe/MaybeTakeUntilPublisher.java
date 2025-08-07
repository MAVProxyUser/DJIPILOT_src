package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

public final class MaybeTakeUntilPublisher extends AbstractMaybeWithUpstream {
    static final class TakeUntilMainMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        static final class TakeUntilOtherMaybeObserver extends AtomicReference implements FlowableSubscriber {
            final TakeUntilMainMaybeObserver parent;
            private static final long serialVersionUID;

            TakeUntilOtherMaybeObserver(TakeUntilMainMaybeObserver maybeTakeUntilPublisher$TakeUntilMainMaybeObserver0) {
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

        final MaybeObserver downstream;
        final TakeUntilOtherMaybeObserver other;
        private static final long serialVersionUID;

        TakeUntilMainMaybeObserver(MaybeObserver maybeObserver0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            SubscriptionHelper.cancel(this.other);
            if(this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        void otherComplete() {
        }

        void otherError(Throwable throwable0) {
            if(DisposableHelper.dispose(this)) {
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }
    }

    final Publisher other;

    public MaybeTakeUntilPublisher(MaybeSource maybeSource0, Publisher publisher0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

