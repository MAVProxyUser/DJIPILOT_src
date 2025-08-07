package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Func1;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class OperatorEagerConcatMap implements Operator {
    static final class EagerInnerSubscriber extends Subscriber {
        volatile boolean done;
        Throwable error;
        final NotificationLite nl;
        final EagerOuterSubscriber parent;
        final Queue queue;

        public EagerInnerSubscriber(EagerOuterSubscriber operatorEagerConcatMap$EagerOuterSubscriber0, int v) {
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

        void requestMore(long v) {
        }
    }

    static final class EagerOuterProducer extends AtomicLong implements Producer {
        final EagerOuterSubscriber parent;
        private static final long serialVersionUID;

        public EagerOuterProducer(EagerOuterSubscriber operatorEagerConcatMap$EagerOuterSubscriber0) {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }
    }

    static final class EagerOuterSubscriber extends Subscriber {
        final Subscriber actual;
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        final Func1 mapper;
        private EagerOuterProducer sharedProducer;
        final LinkedList subscribers;
        final AtomicInteger wip;

        public EagerOuterSubscriber(Func1 func10, int v, int v1, Subscriber subscriber0) {
            this.mapper = func10;
            this.bufferSize = v;
            this.actual = subscriber0;
            this.subscribers = new LinkedList();
            this.wip = new AtomicInteger();
            this.request((v1 == 0x7FFFFFFF ? 0x7FFFFFFFFFFFFFFFL : ((long)v1)));
        }

        void cleanup() {
            LinkedList linkedList0 = this.subscribers;
            synchronized(linkedList0) {
                ArrayList arrayList0 = new ArrayList(this.subscribers);
                this.subscribers.clear();
            }
            for(Object object0: arrayList0) {
                ((Subscription)object0).unsubscribe();
            }
        }

        void drain() {
        }

        void init() {

            class dji.thirdparty.rx.internal.operators.OperatorEagerConcatMap.EagerOuterSubscriber.1 implements Action0 {
                dji.thirdparty.rx.internal.operators.OperatorEagerConcatMap.EagerOuterSubscriber.1(EagerOuterSubscriber operatorEagerConcatMap$EagerOuterSubscriber0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }

        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
            this.done = true;
            this.drain();
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }
    }

    final int bufferSize;
    final Func1 mapper;
    private final int maxConcurrent;

    public OperatorEagerConcatMap(Func1 func10, int v, int v1) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

