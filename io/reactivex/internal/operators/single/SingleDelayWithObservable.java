package io.reactivex.internal.operators.single;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.observers.ResumeSingleObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleDelayWithObservable extends Single {
    static final class OtherSubscriber extends AtomicReference implements Observer, Disposable {
        boolean done;
        final SingleObserver downstream;
        private static final long serialVersionUID;
        final SingleSource source;

        OtherSubscriber(SingleObserver singleObserver0, SingleSource singleSource0) {
            this.downstream = singleObserver0;
            this.source = singleSource0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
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
            ResumeSingleObserver resumeSingleObserver0 = new ResumeSingleObserver(this, this.downstream);
            this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resumeSingleObserver0);
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
            if(this.done) {
                RxJavaPlugins.onError(throwable0);
                return;
            }
            this.done = true;
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final ObservableSource other;
    final SingleSource source;

    public SingleDelayWithObservable(SingleSource singleSource0, ObservableSource observableSource0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        OtherSubscriber singleDelayWithObservable$OtherSubscriber0 = new OtherSubscriber(singleObserver0, this.source);
        this.other.subscribe(singleDelayWithObservable$OtherSubscriber0);
    }
}

