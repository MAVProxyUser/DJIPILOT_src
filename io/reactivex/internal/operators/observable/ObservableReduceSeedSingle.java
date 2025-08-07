package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;

public final class ObservableReduceSeedSingle extends Single {
    static final class ReduceSeedObserver implements Observer, Disposable {
        final SingleObserver downstream;
        final BiFunction reducer;
        Disposable upstream;
        Object value;

        ReduceSeedObserver(SingleObserver singleObserver0, BiFunction biFunction0, Object object0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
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
            Object object1 = this.value;
            if(object1 != null) {
                try {
                    this.value = ObjectHelper.requireNonNull(this.reducer.apply(object1, object0), "The reducer returned a null value");
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.upstream.dispose();
                    this.onError(throwable0);
                }
                return;
            }
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Object nka;
    final BiFunction reducer;
    final ObservableSource source;

    public ObservableReduceSeedSingle(ObservableSource observableSource0, Object object0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        ReduceSeedObserver observableReduceSeedSingle$ReduceSeedObserver0 = new ReduceSeedObserver(singleObserver0, this.reducer, this.nka);
        this.source.subscribe(observableReduceSeedSingle$ReduceSeedObserver0);
    }
}

