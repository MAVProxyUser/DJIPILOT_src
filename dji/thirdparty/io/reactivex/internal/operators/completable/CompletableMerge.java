package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableMerge extends Completable {
    static final class CompletableMergeSubscriber extends AtomicInteger implements Disposable, Subscriber {
        final class MergeInnerObserver extends AtomicReference implements CompletableObserver, Disposable {
            private static final long serialVersionUID;

            MergeInnerObserver(CompletableMergeSubscriber completableMerge$CompletableMergeSubscriber0) {
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public boolean isDisposed() {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

        final CompletableObserver actual;
        final boolean delayErrors;
        final AtomicThrowable error;
        final int maxConcurrency;
        Subscription s;
        private static final long serialVersionUID;
        final CompositeDisposable set;

        CompletableMergeSubscriber(CompletableObserver completableObserver0, int v, boolean z) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void innerComplete(MergeInnerObserver completableMerge$CompletableMergeSubscriber$MergeInnerObserver0) {
        }

        void innerError(MergeInnerObserver completableMerge$CompletableMergeSubscriber$MergeInnerObserver0, Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.set.isDisposed();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        public void onNext(CompletableSource completableSource0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final boolean delayErrors;
    final int maxConcurrency;
    final Publisher source;

    public CompletableMerge(Publisher publisher0, int v, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
    }
}

