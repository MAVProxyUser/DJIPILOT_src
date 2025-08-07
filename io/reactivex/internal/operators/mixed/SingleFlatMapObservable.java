package io.reactivex.internal.operators.mixed;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleFlatMapObservable extends Observable {
    static final class FlatMapObserver extends AtomicReference implements Observer, SingleObserver, Disposable {
        final Observer downstream;
        final Function mapper;
        private static final long serialVersionUID;

        FlatMapObserver(Observer observer0, Function function0) {
            this.downstream = observer0;
            this.mapper = function0;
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

        @Override  // io.reactivex.Observer, io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer, io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.replace(this, disposable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

    final Function mapper;
    final SingleSource source;

    public SingleFlatMapObservable(SingleSource singleSource0, Function function0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        FlatMapObserver singleFlatMapObservable$FlatMapObserver0 = new FlatMapObserver(observer0, this.mapper);
        observer0.onSubscribe(singleFlatMapObservable$FlatMapObserver0);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(singleFlatMapObservable$FlatMapObserver0);
    }
}

