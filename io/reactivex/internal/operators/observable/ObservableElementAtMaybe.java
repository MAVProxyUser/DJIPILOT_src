package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;

public final class ObservableElementAtMaybe extends Maybe implements FuseToObservable {
    static final class ElementAtObserver implements Observer, Disposable {
        long count;
        boolean done;
        final MaybeObserver downstream;
        final long index;
        Disposable upstream;

        ElementAtObserver(MaybeObserver maybeObserver0, long v) {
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
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final long index;
    final ObservableSource source;

    public ObservableElementAtMaybe(ObservableSource observableSource0, long v) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }

    @Override  // io.reactivex.internal.fuseable.FuseToObservable
    public Observable eiJ() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableElementAt(this.source, this.index, null, false));
    }
}

