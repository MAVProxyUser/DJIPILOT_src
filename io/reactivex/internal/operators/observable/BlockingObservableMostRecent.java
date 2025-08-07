package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.DefaultObserver;

public final class BlockingObservableMostRecent implements Iterable {
    static final class MostRecentObserver extends DefaultObserver {
        final class Iterator implements java.util.Iterator {
            private Object buf;
            final MostRecentObserver nlu;

            Iterator(MostRecentObserver blockingObservableMostRecent$MostRecentObserver0) {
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

        volatile Object value;

        MostRecentObserver(Object object0) {
        }

        public Iterator ejg() {
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
            this.value = NotificationLite.complete();
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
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
    public java.util.Iterator iterator() {
    }
}

