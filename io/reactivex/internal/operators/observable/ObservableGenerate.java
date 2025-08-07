package io.reactivex.internal.operators.observable;

import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import java.util.concurrent.Callable;

public final class ObservableGenerate extends Observable {
    static final class GeneratorDisposable implements Emitter, Disposable {
        volatile boolean cancelled;
        final Consumer disposeState;
        final Observer downstream;
        final BiFunction generator;
        boolean hasNext;
        Object state;
        boolean terminate;

        GeneratorDisposable(Observer observer0, BiFunction biFunction0, Consumer consumer0, Object object0) {
        }

        private void dispose(Object object0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override  // io.reactivex.Emitter
        public void onComplete() {
        }

        @Override  // io.reactivex.Emitter
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Emitter
        public void onNext(Object object0) {
        }

        public void run() {
            Object object0 = this.state;
            if(this.cancelled) {
                this.state = null;
                this.dispose(object0);
                return;
            }
            BiFunction biFunction0 = this.generator;
            do {
                if(this.cancelled) {
                    this.state = null;
                    this.dispose(object0);
                    return;
                }
                this.hasNext = false;
                try {
                    object0 = biFunction0.apply(object0, this);
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.state = null;
                    this.cancelled = true;
                    this.onError(throwable0);
                    this.dispose(object0);
                    return;
                }
            }
            while(!this.terminate);
            this.cancelled = true;
            this.state = null;
            this.dispose(object0);
        }
    }

    final Consumer disposeState;
    final BiFunction generator;
    final Callable stateSupplier;

    public ObservableGenerate(Callable callable0, BiFunction biFunction0, Consumer consumer0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

