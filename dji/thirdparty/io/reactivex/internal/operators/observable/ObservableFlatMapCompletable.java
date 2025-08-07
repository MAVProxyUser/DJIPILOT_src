package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.observers.BasicIntQueueDisposable;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableFlatMapCompletable extends AbstractObservableWithUpstream {
    static final class FlatMapCompletableMainObserver extends BasicIntQueueDisposable implements Observer {
        final class InnerObserver extends AtomicReference implements CompletableObserver, Disposable {
            private static final long serialVersionUID;

            InnerObserver(FlatMapCompletableMainObserver observableFlatMapCompletable$FlatMapCompletableMainObserver0) {
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public void dispose() {
            }

            @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(((Disposable)this.get()));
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

        final Observer actual;
        Disposable d;
        final boolean delayErrors;
        final AtomicThrowable errors;
        final Function mapper;
        private static final long serialVersionUID;
        final CompositeDisposable set;

        FlatMapCompletableMainObserver(Observer observer0, Function function0, boolean z) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.d.dispose();
            this.set.dispose();
        }

        void innerComplete(InnerObserver observableFlatMapCompletable$FlatMapCompletableMainObserver$InnerObserver0) {
        }

        void innerError(InnerObserver observableFlatMapCompletable$FlatMapCompletableMainObserver$InnerObserver0, Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(this.decrementAndGet() == 0) {
                Throwable throwable0 = this.errors.terminate();
                if(throwable0 != null) {
                    this.actual.onError(throwable0);
                    return;
                }
                this.actual.onComplete();
            }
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

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final boolean delayErrors;
    final Function mapper;

    public ObservableFlatMapCompletable(ObservableSource observableSource0, Function function0, boolean z) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

