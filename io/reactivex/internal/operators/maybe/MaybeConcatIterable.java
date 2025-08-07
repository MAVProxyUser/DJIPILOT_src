package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class MaybeConcatIterable extends Flowable {
    static final class ConcatMaybeObserver extends AtomicInteger implements MaybeObserver, Subscription {
        final AtomicReference current;
        final SequentialDisposable disposables;
        final Subscriber downstream;
        long produced;
        final AtomicLong requested;
        private static final long serialVersionUID;
        final Iterator sources;

        ConcatMaybeObserver(Subscriber subscriber0, Iterator iterator0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void drain() {
            MaybeSource maybeSource0;
            if(this.getAndIncrement() != 0) {
                return;
            }
            AtomicReference atomicReference0 = this.current;
            Subscriber subscriber0 = this.downstream;
            SequentialDisposable sequentialDisposable0 = this.disposables;
            do {
                if(sequentialDisposable0.isDisposed()) {
                    atomicReference0.lazySet(null);
                    return;
                }
                Object object0 = atomicReference0.get();
                if(object0 != null) {
                    int v = 1;
                    if(object0 == NotificationLite.COMPLETE) {
                        atomicReference0.lazySet(null);
                    }
                    else {
                        long v1 = this.produced;
                        if(v1 == this.requested.get()) {
                            v = 0;
                        }
                        else {
                            this.produced = v1 + 1L;
                            atomicReference0.lazySet(null);
                            subscriber0.onNext(object0);
                        }
                    }
                    if(v != 0 && !sequentialDisposable0.isDisposed()) {
                        try {
                            boolean z = this.sources.hasNext();
                        }
                        catch(Throwable throwable0) {
                            Exceptions.throwIfFatal(throwable0);
                            subscriber0.onError(throwable0);
                            return;
                        }
                        if(z) {
                            try {
                                Object object1 = this.sources.next();
                                maybeSource0 = (MaybeSource)ObjectHelper.requireNonNull(object1, "The source Iterator returned a null MaybeSource");
                            }
                            catch(Throwable throwable1) {
                                Exceptions.throwIfFatal(throwable1);
                                subscriber0.onError(throwable1);
                                return;
                            }
                            maybeSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                        }
                        else {
                            subscriber0.onComplete();
                        }
                    }
                }
            }
            while(this.decrementAndGet() != 0);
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

    final Iterable sources;

    public MaybeConcatIterable(Iterable iterable0) {
        this.sources = iterable0;
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        Iterator iterator0;
        try {
            iterator0 = (Iterator)ObjectHelper.requireNonNull(this.sources.iterator(), "The sources Iterable returned a null Iterator");
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, subscriber0);
            return;
        }
        ConcatMaybeObserver maybeConcatIterable$ConcatMaybeObserver0 = new ConcatMaybeObserver(subscriber0, iterator0);
        subscriber0.onSubscribe(maybeConcatIterable$ConcatMaybeObserver0);
        maybeConcatIterable$ConcatMaybeObserver0.drain();
    }
}

