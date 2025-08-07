package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BooleanSupplier;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

public final class ObservableRepeatUntil extends AbstractObservableWithUpstream {
    static final class RepeatUntilObserver extends AtomicInteger implements Observer {
        final Observer actual;
        final SequentialDisposable sd;
        private static final long serialVersionUID;
        final ObservableSource source;
        final BooleanSupplier stop;

        RepeatUntilObserver(Observer observer0, BooleanSupplier booleanSupplier0, SequentialDisposable sequentialDisposable0, ObservableSource observableSource0) {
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

        void subscribeNext() {
            if(this.getAndIncrement() == 0) {
                int v = 1;
                do {
                label_2:
                    this.source.subscribe(this);
                    v = this.addAndGet(-v);
                    if(v != 0) {
                        goto label_2;
                    }
                    return;
                }
                while(true);
            }
        }
    }

    final BooleanSupplier until;

    public ObservableRepeatUntil(Observable observable0, BooleanSupplier booleanSupplier0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

