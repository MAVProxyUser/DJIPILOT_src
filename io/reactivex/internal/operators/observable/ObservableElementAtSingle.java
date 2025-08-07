package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToObservable;

public final class ObservableElementAtSingle extends Single implements FuseToObservable {
    static final class ElementAtObserver implements Observer, Disposable {
        long count;
        final Object defaultValue;
        boolean done;
        final SingleObserver downstream;
        final long index;
        Disposable upstream;

        ElementAtObserver(SingleObserver singleObserver0, long v, Object object0) {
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
            if(this.done) {
                return;
            }
            long v = this.count;
            if(v == this.index) {
                this.done = true;
                this.upstream.dispose();
                this.downstream.onSuccess(object0);
                return;
            }
            this.count = v + 1L;
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Object defaultValue;
    final long index;
    final ObservableSource source;

    public ObservableElementAtSingle(ObservableSource observableSource0, long v, Object object0) {
        this.source = observableSource0;
        this.index = v;
        this.defaultValue = object0;
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }

    @Override  // io.reactivex.internal.fuseable.FuseToObservable
    public Observable eiJ() {
    }
}

