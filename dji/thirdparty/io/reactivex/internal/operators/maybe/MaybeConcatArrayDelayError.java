package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeConcatArrayDelayError extends Flowable {
    static final class ConcatMaybeObserver extends AtomicInteger implements MaybeObserver, Subscription {
        final Subscriber actual;
        final AtomicReference current;
        final SequentialDisposable disposables;
        final AtomicThrowable errors;
        int index;
        long produced;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final MaybeSource[] sources;

        ConcatMaybeObserver(Subscriber subscriber0, MaybeSource[] arr_maybeSource) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            this.disposables.dispose();
        }

        void drain() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            this.current.lazySet(NotificationLite.COMPLETE);
            if(this.errors.addThrowable(throwable0)) {
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
            this.disposables.replace(disposable0);
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final MaybeSource[] sources;

    public MaybeConcatArrayDelayError(MaybeSource[] arr_maybeSource) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

