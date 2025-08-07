package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObservableUsing extends Observable {
    static final class UsingObserver extends AtomicBoolean implements Observer, Disposable {
        final Consumer disposer;
        final Observer downstream;
        final boolean eager;
        final Object resource;
        private static final long serialVersionUID;
        Disposable upstream;

        UsingObserver(Observer observer0, Object object0, Consumer consumer0, boolean z) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void disposeAfter() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Consumer disposer;
    final boolean eager;
    final Function nks;
    final Callable resourceSupplier;

    public ObservableUsing(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

