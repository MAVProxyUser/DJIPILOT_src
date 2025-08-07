package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicFuseableObserver;
import java.util.Collection;
import java.util.concurrent.Callable;

public final class ObservableDistinct extends AbstractObservableWithUpstream {
    static final class DistinctObserver extends BasicFuseableObserver {
        final Collection collection;
        final Function keySelector;

        DistinctObserver(Observer observer0, Function function0, Collection collection0) {
            super(observer0);
            this.keySelector = function0;
            this.collection = collection0;
        }

        @Override  // io.reactivex.internal.observers.BasicFuseableObserver
        public void clear() {
            this.collection.clear();
            super.clear();
        }

        @Override  // io.reactivex.internal.observers.BasicFuseableObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.internal.observers.BasicFuseableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final Callable collectionSupplier;
    final Function keySelector;

    public ObservableDistinct(ObservableSource observableSource0, Function function0, Callable callable0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
        Collection collection0;
        try {
            collection0 = (Collection)ObjectHelper.requireNonNull(this.collectionSupplier.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, observer0);
            return;
        }
        this.source.subscribe(new DistinctObserver(observer0, this.keySelector, collection0));
    }
}

