package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.internal.producers.ProducerArbiter;
import dji.thirdparty.rx.subscriptions.SerialSubscription;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class OnSubscribeConcatMap implements OnSubscribe {
    static final class ConcatMapInnerScalarProducer implements Producer {
        boolean once;
        final ConcatMapSubscriber parent;
        final Object value;

        public ConcatMapInnerScalarProducer(Object object0, ConcatMapSubscriber onSubscribeConcatMap$ConcatMapSubscriber0) {
            this.value = object0;
            this.parent = onSubscribeConcatMap$ConcatMapSubscriber0;
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }
    }

    static final class ConcatMapInnerSubscriber extends Subscriber {
        final ConcatMapSubscriber parent;
        long produced;

        public ConcatMapInnerSubscriber(ConcatMapSubscriber onSubscribeConcatMap$ConcatMapSubscriber0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void setProducer(Producer producer0) {
        }
    }

    static final class ConcatMapSubscriber extends Subscriber {
        volatile boolean active;
        final Subscriber actual;
        final ProducerArbiter arbiter;
        final int delayErrorMode;
        volatile boolean done;
        final AtomicReference error;
        final SerialSubscription inner;
        final Func1 mapper;
        final Queue queue;
        final AtomicInteger wip;

        public ConcatMapSubscriber(Subscriber subscriber0, Func1 func10, int v, int v1) {
        }

        void drain() {
        }

        void drainError(Throwable throwable0) {
        }

        void innerCompleted(long v) {
        }

        void innerError(Throwable throwable0, long v) {
        }

        void innerNext(Object object0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        void pluginError(Throwable throwable0) {
        }

        void requestMore(long v) {
            int v1 = Long.compare(v, 0L);
            if(v1 > 0) {
                this.arbiter.request(v);
                return;
            }
            if(v1 >= 0) {
                return;
            }
            throw new IllegalArgumentException("n >= 0 required but it was " + v);
        }
    }

    public static final int BOUNDARY;
    public static final int END;
    public static final int IMMEDIATE;
    final int delayErrorMode;
    final Func1 mapper;
    final int prefetch;
    final Observable source;

    public OnSubscribeConcatMap(Observable observable0, Func1 func10, int v, int v1) {
    }

    public void call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OnSubscribeConcatMap.1 implements Producer {
            final ConcatMapSubscriber val$parent;

            dji.thirdparty.rx.internal.operators.OnSubscribeConcatMap.1(OnSubscribeConcatMap onSubscribeConcatMap0, ConcatMapSubscriber onSubscribeConcatMap$ConcatMapSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

