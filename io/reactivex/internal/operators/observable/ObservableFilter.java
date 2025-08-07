package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.observers.BasicFuseableObserver;

public final class ObservableFilter extends AbstractObservableWithUpstream {
    static final class FilterObserver extends BasicFuseableObserver {
        final Predicate njF;

        FilterObserver(Observer observer0, Predicate predicate0) {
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

    final Predicate predicate;

    public ObservableFilter(ObservableSource observableSource0, Predicate predicate0) {
        super(observableSource0);
        this.predicate = predicate0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

