package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Iterator;

public final class FlowableZipIterable extends Flowable {
    static final class ZipIterableSubscriber implements Subscriber, Subscription {
        final Subscriber actual;
        boolean done;
        final Iterator iterator;
        Subscription s;
        final BiFunction zipper;

        ZipIterableSubscriber(Subscriber subscriber0, Iterator iterator0, BiFunction biFunction0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            this.s.cancel();
        }

        void error(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            this.s.request(v);
        }
    }

    final Iterable other;
    final Publisher source;
    final BiFunction zipper;

    public FlowableZipIterable(Publisher publisher0, Iterable iterable0, BiFunction biFunction0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

