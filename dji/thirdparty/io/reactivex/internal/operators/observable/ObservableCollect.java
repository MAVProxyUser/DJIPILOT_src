package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiConsumer;
import java.util.concurrent.Callable;

public final class ObservableCollect extends AbstractObservableWithUpstream {
    static final class CollectObserver implements Observer, Disposable {
        final Observer actual;
        final BiConsumer collector;
        boolean done;
        Disposable s;
        final Object u;

        CollectObserver(Observer observer0, Object object0, BiConsumer biConsumer0) {
            this.actual = observer0;
            this.collector = biConsumer0;
            this.u = object0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.actual.onNext(this.u);
            this.actual.onComplete();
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

    final BiConsumer collector;
    final Callable initialSupplier;

    public ObservableCollect(ObservableSource observableSource0, Callable callable0, BiConsumer biConsumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

