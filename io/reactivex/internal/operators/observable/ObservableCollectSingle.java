package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.fuseable.FuseToObservable;
import java.util.concurrent.Callable;

public final class ObservableCollectSingle extends Single implements FuseToObservable {
    static final class CollectObserver implements Observer, Disposable {
        final BiConsumer collector;
        boolean done;
        final SingleObserver downstream;
        final Object u;
        Disposable upstream;

        CollectObserver(SingleObserver singleObserver0, Object object0, BiConsumer biConsumer0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.dispose();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            if(this.done) {
                return;
            }
            this.done = true;
            this.downstream.onSuccess(this.u);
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

    final BiConsumer collector;
    final Callable initialSupplier;
    final ObservableSource source;

    public ObservableCollectSingle(ObservableSource observableSource0, Callable callable0, BiConsumer biConsumer0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }

    @Override  // io.reactivex.internal.fuseable.FuseToObservable
    public Observable eiJ() {
    }
}

