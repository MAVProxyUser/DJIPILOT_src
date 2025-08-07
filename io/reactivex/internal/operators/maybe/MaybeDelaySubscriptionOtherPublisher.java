package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

public final class MaybeDelaySubscriptionOtherPublisher extends AbstractMaybeWithUpstream {
    static final class DelayMaybeObserver extends AtomicReference implements MaybeObserver {
        final MaybeObserver downstream;
        private static final long serialVersionUID;

        DelayMaybeObserver(MaybeObserver maybeObserver0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    static final class OtherSubscriber implements FlowableSubscriber, Disposable {
        final DelayMaybeObserver nkP;
        MaybeSource source;
        Subscription upstream;

        OtherSubscriber(MaybeObserver maybeObserver0, MaybeSource maybeSource0) {
            this.nkP = new DelayMaybeObserver(maybeObserver0);
            this.source = maybeSource0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.nkP.get()));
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

        void subscribeNext() {
            MaybeSource maybeSource0 = this.source;
            this.source = null;
            maybeSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nkP);
        }
    }

    final Publisher other;

    public MaybeDelaySubscriptionOtherPublisher(MaybeSource maybeSource0, Publisher publisher0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

