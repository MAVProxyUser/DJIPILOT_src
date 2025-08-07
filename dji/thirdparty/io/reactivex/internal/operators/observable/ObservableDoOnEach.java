package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.CompositeException;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;

public final class ObservableDoOnEach extends AbstractObservableWithUpstream {
    static final class DoOnEachObserver implements Observer, Disposable {
        final Observer actual;
        boolean done;
        final Action onAfterTerminate;
        final Action onComplete;
        final Consumer onError;
        final Consumer onNext;
        Disposable s;

        DoOnEachObserver(Observer observer0, Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            try {
                this.onError.accept(throwable0);
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                throwable0 = new CompositeException(new Throwable[]{throwable0, throwable1});
            }
            this.actual.onError(throwable0);
            try {
                this.onAfterTerminate.run();
            }
            catch(Throwable throwable2) {
                Exceptions.throwIfFatal(throwable2);
                RxJavaPlugins.onError(throwable2);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Action onAfterTerminate;
    final Action onComplete;
    final Consumer onError;
    final Consumer onNext;

    public ObservableDoOnEach(ObservableSource observableSource0, Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

