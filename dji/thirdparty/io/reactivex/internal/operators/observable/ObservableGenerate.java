package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Emitter;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.Consumer;
import java.util.concurrent.Callable;

public final class ObservableGenerate extends Observable {
    static final class GeneratorDisposable implements Emitter, Disposable {
        final Observer actual;
        volatile boolean cancelled;
        final Consumer disposeState;
        final BiFunction generator;
        Object state;
        boolean terminate;

        GeneratorDisposable(Observer observer0, BiFunction biFunction0, Consumer consumer0, Object object0) {
        }

        private void dispose(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            this.cancelled = true;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Emitter
        public void onNext(Object object0) {
        }

        public void run() {
        }
    }

    final Consumer disposeState;
    final BiFunction generator;
    final Callable stateSupplier;

    public ObservableGenerate(Callable callable0, BiFunction biFunction0, Consumer consumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

