package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import dji.thirdparty.io.reactivex.observers.DefaultObserver;
import java.util.Iterator;

public final class BlockingObservableMostRecent implements Iterable {
    static final class MostRecentObserver extends DefaultObserver {
        volatile Object value;

        MostRecentObserver(Object object0) {
        }

        public Iterator getIterable() {

            class dji.thirdparty.io.reactivex.internal.operators.observable.BlockingObservableMostRecent.MostRecentObserver.1 implements Iterator {
                private Object buf;

                dji.thirdparty.io.reactivex.internal.operators.observable.BlockingObservableMostRecent.MostRecentObserver.1(MostRecentObserver blockingObservableMostRecent$MostRecentObserver0) {
                }

                @Override
                public boolean hasNext() {
                }

                @Override
                public Object next() {
                }

                @Override
                public void remove() {
                }
            }

        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
            this.value = NotificationLite.complete();
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }
    }

    final Object initialValue;
    final ObservableSource source;

    public BlockingObservableMostRecent(ObservableSource observableSource0, Object object0) {
        this.source = observableSource0;
        this.initialValue = object0;
    }

    @Override
    public Iterator iterator() {
    }
}

