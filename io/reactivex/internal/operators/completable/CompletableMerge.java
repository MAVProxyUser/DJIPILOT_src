package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

public final class CompletableMerge extends Completable {
    static final class CompletableMergeSubscriber extends AtomicInteger implements FlowableSubscriber, Disposable {
        final class MergeInnerObserver extends AtomicReference implements CompletableObserver, Disposable {
            private static final long serialVersionUID;

            MergeInnerObserver(CompletableMergeSubscriber completableMerge$CompletableMergeSubscriber0) {
            }

            @Override  // io.reactivex.disposables.Disposable
            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override  // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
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

        final boolean delayErrors;
        final CompletableObserver downstream;
        final AtomicThrowable error;
        final int maxConcurrency;
        private static final long serialVersionUID;
        final CompositeDisposable set;
        Subscription upstream;

        CompletableMergeSubscriber(CompletableObserver completableObserver0, int v, boolean z) {
        }

        public void Wwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MergeInnerObserver completableMerge$CompletableMergeSubscriber$MergeInnerObserver0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MergeInnerObserver completableMerge$CompletableMergeSubscriber$MergeInnerObserver0, Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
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
    }

    final boolean delayErrors;
    final int maxConcurrency;
    final Publisher source;

    public CompletableMerge(Publisher publisher0, int v, boolean z) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
        CompletableMergeSubscriber completableMerge$CompletableMergeSubscriber0 = new CompletableMergeSubscriber(completableObserver0, this.maxConcurrency, this.delayErrors);
        this.source.subscribe(completableMerge$CompletableMergeSubscriber0);
    }
}

