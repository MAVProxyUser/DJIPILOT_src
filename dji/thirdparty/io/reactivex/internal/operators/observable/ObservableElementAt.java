package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;

public final class ObservableElementAt extends AbstractObservableWithUpstream {
    static final class ElementAtObserver implements Observer, Disposable {
        final Observer actual;
        long count;
        final Object defaultValue;
        boolean done;
        final long index;
        Disposable s;

        ElementAtObserver(Observer observer0, long v, Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(!this.done) {
                this.done = true;
                Object object0 = this.defaultValue;
                if(object0 != null) {
                    this.actual.onNext(object0);
                }
                this.actual.onComplete();
            }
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

    final Object defaultValue;
    final long index;

    public ObservableElementAt(ObservableSource observableSource0, long v, Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

