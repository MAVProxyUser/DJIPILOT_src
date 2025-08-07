package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import java.util.Iterator;

public final class ObservableZipIterable extends Observable {
    static final class ZipIterableObserver implements Observer, Disposable {
        final Observer actual;
        boolean done;
        final Iterator iterator;
        Disposable s;
        final BiFunction zipper;

        ZipIterableObserver(Observer observer0, Iterator iterator0, BiFunction biFunction0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void error(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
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

    final Iterable other;
    final Observable source;
    final BiFunction zipper;

    public ObservableZipIterable(Observable observable0, Iterable iterable0, BiFunction biFunction0) {
        this.source = observable0;
        this.other = iterable0;
        this.zipper = biFunction0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

