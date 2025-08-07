package io.reactivex.internal.operators.mixed;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

public final class FlowableConcatMapCompletable extends Completable {
    static final class ConcatMapCompletableObserver extends AtomicInteger implements FlowableSubscriber, Disposable {
        static final class ConcatMapInnerObserver extends AtomicReference implements CompletableObserver {
            final ConcatMapCompletableObserver parent;
            private static final long serialVersionUID;

            ConcatMapInnerObserver(ConcatMapCompletableObserver flowableConcatMapCompletable$ConcatMapCompletableObserver0) {
            }

            void dispose() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

        volatile boolean active;
        int consumed;
        volatile boolean disposed;
        volatile boolean done;
        final CompletableObserver downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors;
        final ConcatMapInnerObserver inner;
        final Function mapper;
        final int prefetch;
        final SimplePlainQueue queue;
        private static final long serialVersionUID;
        Subscription upstream;

        ConcatMapCompletableObserver(CompletableObserver completableObserver0, Function function0, ErrorMode errorMode0, int v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
            CompletableSource completableSource0;
            if(this.getAndIncrement() != 0) {
                return;
            }
            do {
                if(this.disposed) {
                    this.queue.clear();
                    return;
                }
                if(!this.active) {
                    if(this.errorMode == ErrorMode.BOUNDARY && this.errors.get() != null) {
                        this.queue.clear();
                        Throwable throwable0 = this.errors.terminate();
                        this.downstream.onError(throwable0);
                        return;
                    }
                    boolean z = this.done;
                    Object object0 = this.queue.poll();
                    int v = object0 == null ? 1 : 0;
                    if((z) && v != 0) {
                        Throwable throwable1 = this.errors.terminate();
                        if(throwable1 != null) {
                            this.downstream.onError(throwable1);
                            return;
                        }
                        this.downstream.onComplete();
                        return;
                    }
                    if(v == 0) {
                        int v1 = this.prefetch - (this.prefetch >> 1);
                        int v2 = this.consumed + 1;
                        if(v2 == v1) {
                            this.consumed = 0;
                            this.upstream.request(((long)v1));
                        }
                        else {
                            this.consumed = v2;
                        }
                        try {
                            completableSource0 = (CompletableSource)ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper returned a null CompletableSource");
                        }
                        catch(Throwable throwable2) {
                            Exceptions.throwIfFatal(throwable2);
                            this.queue.clear();
                            this.upstream.cancel();
                            this.errors.addThrowable(throwable2);
                            Throwable throwable3 = this.errors.terminate();
                            this.downstream.onError(throwable3);
                            return;
                        }
                        this.active = true;
                        completableSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.inner);
                    }
                }
            }
            while(this.decrementAndGet() != 0);
        }

        void innerComplete() {
        }

        void innerError(Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(this.queue.offer(object0)) {
                this.drain();
                return;
            }
            this.upstream.cancel();
            this.onError(new MissingBackpressureException("Queue full?!"));
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final ErrorMode errorMode;
    final Function mapper;
    final Flowable nja;
    final int prefetch;

    public FlowableConcatMapCompletable(Flowable flowable0, Function function0, ErrorMode errorMode0, int v) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

