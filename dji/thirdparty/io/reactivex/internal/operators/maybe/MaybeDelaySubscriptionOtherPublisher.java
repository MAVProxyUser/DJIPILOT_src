package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeDelaySubscriptionOtherPublisher extends AbstractMaybeWithUpstream {
    static final class DelayMaybeObserver extends AtomicReference implements MaybeObserver {
        final MaybeObserver actual;
        private static final long serialVersionUID;

        DelayMaybeObserver(MaybeObserver maybeObserver0) {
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
    }

    static final class OtherSubscriber implements Disposable, Subscriber {
        final DelayMaybeObserver main;
        Subscription s;
        MaybeSource source;

        OtherSubscriber(MaybeObserver maybeObserver0, MaybeSource maybeSource0) {
            this.main = new DelayMaybeObserver(maybeObserver0);
            this.source = maybeSource0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.main.get()));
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

        void subscribeNext() {
        }
    }

    final Publisher other;

    public MaybeDelaySubscriptionOtherPublisher(MaybeSource maybeSource0, Publisher publisher0) {
        super(maybeSource0);
        this.other = publisher0;
    }

    @Override  // dji.thirdparty.io.reactivex.Maybe
    public void subscribeActual(MaybeObserver maybeObserver0) {
        OtherSubscriber maybeDelaySubscriptionOtherPublisher$OtherSubscriber0 = new OtherSubscriber(maybeObserver0, this.source);
        this.other.subscribe(maybeDelaySubscriptionOtherPublisher$OtherSubscriber0);
    }
}

