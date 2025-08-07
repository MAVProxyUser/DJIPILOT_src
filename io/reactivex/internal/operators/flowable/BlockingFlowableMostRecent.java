package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.subscribers.DefaultSubscriber;

public final class BlockingFlowableMostRecent implements Iterable {
    static final class MostRecentSubscriber extends DefaultSubscriber {
        final class Iterator implements java.util.Iterator {
            private Object buf;
            final MostRecentSubscriber njc;

            Iterator(MostRecentSubscriber blockingFlowableMostRecent$MostRecentSubscriber0) {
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

        MostRecentSubscriber(Object object0) {
        }

        public Iterator eiR() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }
    }

    final Object initialValue;
    final Flowable nja;

    public BlockingFlowableMostRecent(Flowable flowable0, Object object0) {
    }

    @Override
    public java.util.Iterator iterator() {
    }
}

