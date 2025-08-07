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

public final class MaybeTimeoutPublisher extends AbstractMaybeWithUpstream {
    static final class TimeoutFallbackMaybeObserver extends AtomicReference implements MaybeObserver {
        final MaybeObserver downstream;
        private static final long serialVersionUID;

        TimeoutFallbackMaybeObserver(MaybeObserver maybeObserver0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    static final class TimeoutMainMaybeObserver extends AtomicReference implements MaybeObserver, Disposable {
        final MaybeObserver downstream;
        final MaybeSource fallback;
        final TimeoutOtherMaybeObserver other;
        final TimeoutFallbackMaybeObserver otherObserver;
        private static final long serialVersionUID;

        TimeoutMainMaybeObserver(MaybeObserver maybeObserver0, MaybeSource maybeSource0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
            SubscriptionHelper.cancel(this.other);
            TimeoutFallbackMaybeObserver maybeTimeoutPublisher$TimeoutFallbackMaybeObserver0 = this.otherObserver;
            if(maybeTimeoutPublisher$TimeoutFallbackMaybeObserver0 != null) {
                DisposableHelper.dispose(maybeTimeoutPublisher$TimeoutFallbackMaybeObserver0);
            }
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.setOnce(this, disposable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        public void otherComplete() {
        }

        public void otherError(Throwable throwable0) {
            if(DisposableHelper.dispose(this)) {
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }
    }

    static final class TimeoutOtherMaybeObserver extends AtomicReference implements FlowableSubscriber {
        final TimeoutMainMaybeObserver parent;
        private static final long serialVersionUID;

        TimeoutOtherMaybeObserver(TimeoutMainMaybeObserver maybeTimeoutPublisher$TimeoutMainMaybeObserver0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            this.parent.otherComplete();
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

    final MaybeSource fallback;
    final Publisher other;

    public MaybeTimeoutPublisher(MaybeSource maybeSource0, Publisher publisher0, MaybeSource maybeSource1) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        TimeoutMainMaybeObserver maybeTimeoutPublisher$TimeoutMainMaybeObserver0 = new TimeoutMainMaybeObserver(maybeObserver0, this.fallback);
        maybeObserver0.onSubscribe(maybeTimeoutPublisher$TimeoutMainMaybeObserver0);
        this.other.subscribe(maybeTimeoutPublisher$TimeoutMainMaybeObserver0.other);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(maybeTimeoutPublisher$TimeoutMainMaybeObserver0);
    }
}

