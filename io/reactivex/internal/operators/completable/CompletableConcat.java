package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.SimpleQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

public final class CompletableConcat extends Completable {
    static final class CompletableConcatSubscriber extends AtomicInteger implements FlowableSubscriber, Disposable {
        static final class ConcatInnerObserver extends AtomicReference implements CompletableObserver {
            final CompletableConcatSubscriber parent;
            private static final long serialVersionUID;

            ConcatInnerObserver(CompletableConcatSubscriber completableConcat$CompletableConcatSubscriber0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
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
        volatile boolean done;
        final CompletableObserver downstream;
        final ConcatInnerObserver inner;
        final int limit;
        final AtomicBoolean once;
        final int prefetch;
        SimpleQueue queue;
        private static final long serialVersionUID;
        int sourceFused;
        Subscription upstream;

        CompletableConcatSubscriber(CompletableObserver completableObserver0, int v) {
        }

        public void Wwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
            if(this.sourceFused == 0 && !this.queue.offer(completableSource0)) {
                this.onError(new MissingBackpressureException());
                return;
            }
            this.drain();
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void drain() {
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
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        void request() {
        }
    }

    final Publisher niE;
    final int prefetch;

    public CompletableConcat(Publisher publisher0, int v) {
        this.niE = publisher0;
        this.prefetch = v;
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

