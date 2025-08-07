package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import dji.thirdparty.io.reactivex.subscribers.DefaultSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import java.util.Iterator;

public final class BlockingFlowableMostRecent implements Iterable {
    static final class MostRecentSubscriber extends DefaultSubscriber {
        volatile Object value;

        MostRecentSubscriber(Object object0) {
            this.value = NotificationLite.next(object0);
        }

        public Iterator getIterable() {

            class dji.thirdparty.io.reactivex.internal.operators.flowable.BlockingFlowableMostRecent.MostRecentSubscriber.1 implements Iterator {
                private Object buf;

                dji.thirdparty.io.reactivex.internal.operators.flowable.BlockingFlowableMostRecent.MostRecentSubscriber.1(MostRecentSubscriber blockingFlowableMostRecent$MostRecentSubscriber0) {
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

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            this.value = NotificationLite.complete();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }
    }

    final Object initialValue;
    final Publisher source;

    public BlockingFlowableMostRecent(Publisher publisher0, Object object0) {
    }

    @Override
    public Iterator iterator() {
    }
}

