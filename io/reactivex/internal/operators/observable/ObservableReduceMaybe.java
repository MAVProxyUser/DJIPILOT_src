package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;

public final class ObservableReduceMaybe extends Maybe {
    static final class ReduceObserver implements Observer, Disposable {
        boolean done;
        final MaybeObserver downstream;
        final BiFunction reducer;
        Disposable upstream;
        Object value;

        ReduceObserver(MaybeObserver maybeObserver0, BiFunction biFunction0) {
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
            Object object0 = this.value;
            this.value = null;
            if(object0 != null) {
                this.downstream.onSuccess(object0);
                return;
            }
            this.downstream.onComplete();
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

    final BiFunction reducer;
    final ObservableSource source;

    public ObservableReduceMaybe(ObservableSource observableSource0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

