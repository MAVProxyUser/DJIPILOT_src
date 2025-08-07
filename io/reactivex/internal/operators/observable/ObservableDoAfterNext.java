package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.observers.BasicFuseableObserver;

public final class ObservableDoAfterNext extends AbstractObservableWithUpstream {
    static final class DoAfterObserver extends BasicFuseableObserver {
        final Consumer njB;

        DoAfterObserver(Observer observer0, Consumer consumer0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
        }

        @Override  // io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
            return this.transitiveBoundaryFusion(v);
        }
    }

    final Consumer njB;

    public ObservableDoAfterNext(ObservableSource observableSource0, Consumer consumer0) {
        super(observableSource0);
        this.njB = consumer0;
    }

    @Override  // io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

