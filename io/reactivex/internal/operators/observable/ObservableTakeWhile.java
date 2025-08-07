package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

public final class ObservableTakeWhile extends AbstractObservableWithUpstream {
    static final class TakeWhileObserver implements Observer, Disposable {
        boolean done;
        final Observer downstream;
        final Predicate predicate;
        Disposable upstream;

        TakeWhileObserver(Observer observer0, Predicate predicate0) {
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
            try {
                boolean z = this.predicate.test(object0);
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.upstream.dispose();
                this.onError(throwable0);
                return;
            }
            if(!z) {
                this.done = true;
                this.upstream.dispose();
                this.downstream.onComplete();
                return;
            }
            this.downstream.onNext(object0);
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.validate(this.upstream, disposable0)) {
                this.upstream = disposable0;
                this.downstream.onSubscribe(this);
            }
        }
    }

    final Predicate predicate;

    public ObservableTakeWhile(ObservableSource observableSource0, Predicate predicate0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        this.source.subscribe(new TakeWhileObserver(observer0, this.predicate));
    }
}

