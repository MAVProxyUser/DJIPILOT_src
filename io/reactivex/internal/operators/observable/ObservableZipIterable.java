package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import java.util.Iterator;

public final class ObservableZipIterable extends Observable {
    static final class ZipIterableObserver implements Observer, Disposable {
        boolean done;
        final Observer downstream;
        final Iterator iterator;
        final BiFunction nkJ;
        Disposable upstream;

        ZipIterableObserver(Observer observer0, Iterator iterator0, BiFunction biFunction0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void error(Throwable throwable0) {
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

    final BiFunction nkJ;
    final Observable nlq;
    final Iterable other;

    public ObservableZipIterable(Observable observable0, Iterable iterable0, BiFunction biFunction0) {
        this.nlq = observable0;
        this.other = iterable0;
        this.nkJ = biFunction0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

