package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.io.reactivex.internal.observers.BasicFuseableObserver;

public final class ObservableFilter extends AbstractObservableWithUpstream {
    static final class FilterObserver extends BasicFuseableObserver {
        final Predicate filter;

        FilterObserver(Observer observer0, Predicate predicate0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            if(this.sourceMode == 0) {
                try {
                    boolean z = this.filter.test(object0);
                }
                catch(Throwable throwable0) {
                    this.fail(throwable0);
                    return;
                }
                if(z) {
                    this.actual.onNext(object0);
                    return;
                }
            }
            else {
                this.actual.onNext(null);
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            Object object0;
            do {
                object0 = this.qs.poll();
            }
            while(object0 != null && !this.filter.test(object0));
            return object0;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
            return this.transitiveBoundaryFusion(v);
        }
    }

    final Predicate predicate;

    public ObservableFilter(ObservableSource observableSource0, Predicate predicate0) {
        super(observableSource0);
        this.predicate = predicate0;
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

