package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWithLatestFrom extends AbstractObservableWithUpstream {
    static final class WithLatestFromObserver extends AtomicReference implements Observer, Disposable {
        final BiFunction combiner;
        final Observer downstream;
        final AtomicReference other;
        private static final long serialVersionUID;
        final AtomicReference upstream;

        WithLatestFromObserver(Observer observer0, BiFunction biFunction0) {
            this.upstream = new AtomicReference();
            this.other = new AtomicReference();
            this.downstream = observer0;
            this.combiner = biFunction0;
        }

        public boolean Wwwwwwwwwwwwwwwww(Disposable disposable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.dispose(this.other);
            this.downstream.onComplete();
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
            Object object2;
            Object object1 = this.get();
            if(object1 != null) {
                try {
                    object2 = ObjectHelper.requireNonNull(this.combiner.apply(object0, object1), "The combiner returned a null value");
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.dispose();
                    this.downstream.onError(throwable0);
                    return;
                }
                this.downstream.onNext(object2);
                return;
            }
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        public void otherError(Throwable throwable0) {
        }
    }

    final class WithLatestFromOtherObserver implements Observer {
        private final WithLatestFromObserver nmI;
        final ObservableWithLatestFrom nmJ;

        WithLatestFromOtherObserver(WithLatestFromObserver observableWithLatestFrom$WithLatestFromObserver0) {
            this.nmI = observableWithLatestFrom$WithLatestFromObserver0;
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

    final BiFunction combiner;
    final ObservableSource other;

    public ObservableWithLatestFrom(ObservableSource observableSource0, BiFunction biFunction0, ObservableSource observableSource1) {
        super(observableSource0);
        this.combiner = biFunction0;
        this.other = observableSource1;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

