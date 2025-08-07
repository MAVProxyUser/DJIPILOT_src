package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.internal.subscriptions.EmptySubscription;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableAmb extends Flowable {
    static final class AmbCoordinator implements Subscription {
        final Subscriber actual;
        final AmbInnerSubscriber[] subscribers;
        final AtomicInteger winner;

        AmbCoordinator(Subscriber subscriber0, int v) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }

        public void subscribe(Publisher[] arr_publisher) {
        }

        public boolean win(int v) {
        }
    }

    static final class AmbInnerSubscriber extends AtomicReference implements Subscriber, Subscription {
        final Subscriber actual;
        final int index;
        final AtomicLong missedRequested;
        final AmbCoordinator parent;
        private static final long serialVersionUID;
        boolean won;

        AmbInnerSubscriber(AmbCoordinator flowableAmb$AmbCoordinator0, int v, Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.won) {
                this.actual.onComplete();
                return;
            }
            if(this.parent.win(this.index)) {
                this.won = true;
                this.actual.onComplete();
                return;
            }
            ((Subscription)this.get()).cancel();
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            if(this.won) {
                this.actual.onError(throwable0);
                return;
            }
            if(this.parent.win(this.index)) {
                this.won = true;
                this.actual.onError(throwable0);
                return;
            }
            ((Subscription)this.get()).cancel();
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Publisher[] sources;
    final Iterable sourcesIterable;

    public FlowableAmb(Publisher[] arr_publisher, Iterable iterable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
        int v;
        Publisher[] arr_publisher = this.sources;
        if(arr_publisher == null) {
            arr_publisher = new Publisher[8];
            try {
                Iterator iterator0 = this.sourcesIterable.iterator();
                v = 0;
                while(true) {
                label_5:
                    if(!iterator0.hasNext()) {
                        goto label_23;
                    }
                    Object object0 = iterator0.next();
                    if(((Publisher)object0) == null) {
                        EmptySubscription.error(new NullPointerException("One of the sources is null"), subscriber0);
                        return;
                    }
                    if(v == arr_publisher.length) {
                        Publisher[] arr_publisher1 = new Publisher[(v >> 2) + v];
                        System.arraycopy(arr_publisher, 0, arr_publisher1, 0, v);
                        arr_publisher = arr_publisher1;
                    }
                    arr_publisher[v] = (Publisher)object0;
                    break;
                }
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                EmptySubscription.error(throwable0, subscriber0);
                return;
            }
            ++v;
            goto label_5;
        }
        else {
            v = arr_publisher.length;
        }
    label_23:
        if(v == 0) {
            EmptySubscription.complete(subscriber0);
            return;
        }
        if(v == 1) {
            arr_publisher[0].subscribe(subscriber0);
            return;
        }
        new AmbCoordinator(subscriber0, v).subscribe(arr_publisher);
    }
}

