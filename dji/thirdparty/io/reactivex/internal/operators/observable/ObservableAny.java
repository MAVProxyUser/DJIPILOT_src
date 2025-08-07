package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Predicate;

public final class ObservableAny extends AbstractObservableWithUpstream {
    static final class AnyObserver implements Observer, Disposable {
        final Observer actual;
        boolean done;
        final Predicate predicate;
        Disposable s;

        AnyObserver(Observer observer0, Predicate predicate0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.s.isDisposed();
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            if(this.done) {
                return;
            }
            try {
                boolean z = this.predicate.test(object0);
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.s.dispose();
                this.onError(throwable0);
                return;
            }
            if(z) {
                this.done = true;
                this.s.dispose();
                this.actual.onNext(Boolean.valueOf(true));
                this.actual.onComplete();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Predicate predicate;

    public ObservableAny(ObservableSource observableSource0, Predicate predicate0) {
        super(observableSource0);
        this.predicate = predicate0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

