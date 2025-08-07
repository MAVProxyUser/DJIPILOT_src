package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import java.util.Iterator;

public final class BlockingOperatorMostRecent {
    static final class MostRecentObserver extends Subscriber {
        final NotificationLite nl;
        volatile Object value;

        MostRecentObserver(Object object0) {
        }

        public Iterator getIterable() {

            class dji.thirdparty.rx.internal.operators.BlockingOperatorMostRecent.MostRecentObserver.1 implements Iterator {
                private Object buf;

                dji.thirdparty.rx.internal.operators.BlockingOperatorMostRecent.MostRecentObserver.1(MostRecentObserver blockingOperatorMostRecent$MostRecentObserver0) {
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

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
            this.value = this.nl.next(object0);
        }
    }

    private BlockingOperatorMostRecent() {
        throw new IllegalStateException("No instances!");
    }

    public static Iterable mostRecent(Observable observable0, Object object0) {

        final class dji.thirdparty.rx.internal.operators.BlockingOperatorMostRecent.1 implements Iterable {
            final Object val$initialValue;
            final Observable val$source;

            dji.thirdparty.rx.internal.operators.BlockingOperatorMostRecent.1(Object object0, Observable observable0) {
            }

            @Override
            public Iterator iterator() {
            }
        }

    }
}

