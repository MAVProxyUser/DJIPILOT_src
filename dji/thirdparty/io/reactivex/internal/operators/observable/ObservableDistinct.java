package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.observers.BasicFuseableObserver;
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

        @Override  // dji.thirdparty.io.reactivex.internal.observers.BasicFuseableObserver
        public void clear() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.BasicFuseableObserver
        public void onComplete() {
            if(!this.done) {
                this.done = true;
                this.collection.clear();
                this.actual.onComplete();
            }
        }

        @Override  // dji.thirdparty.io.reactivex.internal.observers.BasicFuseableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
            if(this.done) {
                return;
            }
            if(this.sourceMode == 0) {
                try {
                    Object object1 = ObjectHelper.requireNonNull(this.keySelector.apply(object0), "The keySelector returned a null key");
                    boolean z = this.collection.add(object1);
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
        }

        @Override  // dji.thirdparty.io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int v) {
        }
    }

    final Callable collectionSupplier;
    final Function keySelector;

    public ObservableDistinct(ObservableSource observableSource0, Function function0, Callable callable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Observable
    public void subscribeActual(Observer observer0) {
    }
}

