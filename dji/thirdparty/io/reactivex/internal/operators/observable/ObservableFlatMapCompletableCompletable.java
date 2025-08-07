package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.FuseToObservable;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableFlatMapCompletableCompletable extends Completable implements FuseToObservable {
    static final class FlatMapCompletableMainObserver extends AtomicInteger implements Observer, Disposable {
        final class InnerObserver extends AtomicReference implements CompletableObserver, Disposable {
            private static final long serialVersionUID;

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
                DisposableHelper.setOnce(this, disposable0);
            }
        }

        final CompletableObserver actual;
        Disposable d;
        final boolean delayErrors;
        final AtomicThrowable errors;
        final Function mapper;
        private static final long serialVersionUID;
        final CompositeDisposable set;

        FlatMapCompletableMainObserver(CompletableObserver completableObserver0, Function function0, boolean z) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void innerComplete(InnerObserver observableFlatMapCompletableCompletable$FlatMapCompletableMainObserver$InnerObserver0) {
        }

        void innerError(InnerObserver observableFlatMapCompletableCompletable$FlatMapCompletableMainObserver$InnerObserver0, Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final boolean delayErrors;
    final Function mapper;
    final ObservableSource source;

    public ObservableFlatMapCompletableCompletable(ObservableSource observableSource0, Function function0, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.FuseToObservable
    public Observable fuseToObservable() {
        return RxJavaPlugins.onAssembly(new ObservableFlatMapCompletable(this.source, this.mapper, this.delayErrors));
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
        FlatMapCompletableMainObserver observableFlatMapCompletableCompletable$FlatMapCompletableMainObserver0 = new FlatMapCompletableMainObserver(completableObserver0, this.mapper, this.delayErrors);
        this.source.subscribe(observableFlatMapCompletableCompletable$FlatMapCompletableMainObserver0);
    }
}

