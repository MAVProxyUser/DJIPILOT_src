package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

public final class ObservableLastSingle extends Single {
    static final class LastObserver implements Observer, Disposable {
        final Object defaultItem;
        final SingleObserver downstream;
        Object item;
        Disposable upstream;

        LastObserver(SingleObserver singleObserver0, Object object0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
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
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Object defaultItem;
    final ObservableSource source;

    public ObservableLastSingle(ObservableSource observableSource0, Object object0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        LastObserver observableLastSingle$LastObserver0 = new LastObserver(singleObserver0, this.defaultItem);
        this.source.subscribe(observableLastSingle$LastObserver0);
    }
}

