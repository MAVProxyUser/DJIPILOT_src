package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableDebounce extends AbstractObservableWithUpstream {
    static final class DebounceObserver implements Observer, Disposable {
        static final class DebounceInnerObserver extends DisposableObserver {
            boolean done;
            final long index;
            final DebounceObserver nlM;
            final AtomicBoolean once;
            final Object value;

            DebounceInnerObserver(DebounceObserver observableDebounce$DebounceObserver0, long v, Object object0) {
            }

            void emit() {
            }

            @Override  // io.reactivex.Observer
            public void onComplete() {
                if(this.done) {
                    return;
                }
                this.done = true;
                this.emit();
            }

            @Override  // io.reactivex.Observer
            public void onError(Throwable throwable0) {
                if(this.done) {
                    RxJavaPlugins.onError(throwable0);
                    return;
                }
                this.done = true;
                this.nlM.onError(throwable0);
            }

            @Override  // io.reactivex.Observer
            public void onNext(Object object0) {
            }
        }

        final Function debounceSelector;
        final AtomicReference debouncer;
        boolean done;
        final Observer downstream;
        volatile long index;
        Disposable upstream;

        DebounceObserver(Observer observer0, Function function0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void emit(long v, Object object0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            DisposableHelper.dispose(this.debouncer);
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Function debounceSelector;

    public ObservableDebounce(ObservableSource observableSource0, Function function0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

