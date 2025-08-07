package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class MaybeConcatArrayDelayError extends Flowable {
    static final class ConcatMaybeObserver extends AtomicInteger implements MaybeObserver, Subscription {
        final AtomicReference current;
        final SequentialDisposable disposables;
        final Subscriber downstream;
        final AtomicThrowable errors;
        int index;
        long produced;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final MaybeSource[] sources;

        ConcatMaybeObserver(Subscriber subscriber0, MaybeSource[] arr_maybeSource) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void drain() {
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

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final MaybeSource[] sources;

    public MaybeConcatArrayDelayError(MaybeSource[] arr_maybeSource) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        ConcatMaybeObserver maybeConcatArrayDelayError$ConcatMaybeObserver0 = new ConcatMaybeObserver(subscriber0, this.sources);
        subscriber0.onSubscribe(maybeConcatArrayDelayError$ConcatMaybeObserver0);
        maybeConcatArrayDelayError$ConcatMaybeObserver0.drain();
    }
}

