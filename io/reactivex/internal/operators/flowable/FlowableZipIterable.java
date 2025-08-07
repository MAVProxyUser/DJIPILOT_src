package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Iterator;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableZipIterable extends AbstractFlowableWithUpstream {
    static final class ZipIterableSubscriber implements FlowableSubscriber, Subscription {
        boolean done;
        final Subscriber downstream;
        final Iterator iterator;
        final BiFunction nkJ;
        Subscription upstream;

        ZipIterableSubscriber(Subscriber subscriber0, Iterator iterator0, BiFunction biFunction0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void error(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            this.done = true;
            this.upstream.cancel();
            this.downstream.onError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            Object object3;
            Object object2;
            if(this.done) {
                return;
            }
            try {
                Object object1 = this.iterator.next();
                object2 = ObjectHelper.requireNonNull(object1, "The iterator returned a null value");
            }
            catch(Throwable throwable0) {
                this.error(throwable0);
                return;
            }
            try {
                object3 = ObjectHelper.requireNonNull(this.nkJ.apply(object0, object2), "The zipper function returned a null value");
            }
            catch(Throwable throwable1) {
                this.error(throwable1);
                return;
            }
            this.downstream.onNext(object3);
            try {
                boolean z = this.iterator.hasNext();
            }
            catch(Throwable throwable2) {
                this.error(throwable2);
                return;
            }
            if(!z) {
                this.done = true;
                this.upstream.cancel();
                this.downstream.onComplete();
            }
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final BiFunction nkJ;
    final Iterable other;

    public FlowableZipIterable(Flowable flowable0, Iterable iterable0, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

