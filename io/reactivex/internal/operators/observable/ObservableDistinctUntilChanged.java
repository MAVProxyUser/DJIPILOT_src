package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.observers.BasicFuseableObserver;

public final class ObservableDistinctUntilChanged extends AbstractObservableWithUpstream {
    static final class DistinctUntilChangedObserver extends BasicFuseableObserver {
        final BiPredicate comparer;
        boolean hasValue;
        final Function keySelector;
        Object last;

        DistinctUntilChangedObserver(Observer observer0, Function function0, BiPredicate biPredicate0) {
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

    final BiPredicate comparer;
    final Function keySelector;

    public ObservableDistinctUntilChanged(ObservableSource observableSource0, Function function0, BiPredicate biPredicate0) {
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

