package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSubscribeOn extends AbstractObservableWithUpstream {
    static final class SubscribeOnObserver extends AtomicReference implements Observer, Disposable {
        final Observer downstream;
        private static final long serialVersionUID;
        final AtomicReference upstream;

        SubscribeOnObserver(Observer observer0) {
            this.downstream = observer0;
            this.upstream = new AtomicReference();
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.get()));
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.setOnce(this.upstream, disposable0);
        }
    }

    final class SubscribeTask implements Runnable {
        private final SubscribeOnObserver nmt;
        final ObservableSubscribeOn nmu;

        SubscribeTask(ObservableSubscribeOn observableSubscribeOn0, SubscribeOnObserver observableSubscribeOn$SubscribeOnObserver0) {
        }

        @Override
        public void run() {
        }
    }

    final Scheduler scheduler;

    public ObservableSubscribeOn(ObservableSource observableSource0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        SubscribeOnObserver observableSubscribeOn$SubscribeOnObserver0 = new SubscribeOnObserver(observer0);
        observer0.onSubscribe(observableSubscribeOn$SubscribeOnObserver0);
        SubscribeTask observableSubscribeOn$SubscribeTask0 = new SubscribeTask(this, observableSubscribeOn$SubscribeOnObserver0);
        observableSubscribeOn$SubscribeOnObserver0.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.scheduler.Wwwwwwwwwwwwww(observableSubscribeOn$SubscribeTask0));
    }
}

