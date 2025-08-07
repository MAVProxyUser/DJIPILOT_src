package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservablePublishSelector extends AbstractObservableWithUpstream {
    static final class SourceObserver implements Observer {
        final PublishSubject nme;
        final AtomicReference target;

        SourceObserver(PublishSubject publishSubject0, AtomicReference atomicReference0) {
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

    static final class TargetObserver extends AtomicReference implements Observer, Disposable {
        final Observer downstream;
        private static final long serialVersionUID;
        Disposable upstream;

        TargetObserver(Observer observer0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.dispose(this);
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

    final Function njA;

    public ObservablePublishSelector(ObservableSource observableSource0, Function function0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        ObservableSource observableSource0;
        PublishSubject publishSubject0 = PublishSubject.ekT();
        try {
            observableSource0 = (ObservableSource)ObjectHelper.requireNonNull(this.njA.apply(publishSubject0), "The selector returned a null ObservableSource");
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, observer0);
            return;
        }
        TargetObserver observablePublishSelector$TargetObserver0 = new TargetObserver(observer0);
        observableSource0.subscribe(observablePublishSelector$TargetObserver0);
        this.source.subscribe(new SourceObserver(publishSubject0, observablePublishSelector$TargetObserver0));
    }
}

