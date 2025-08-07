package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.internal.producers.ProducerArbiter;
import dji.thirdparty.rx.observables.GroupedObservable;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class OperatorGroupBy implements Operator {
    public static final class GroupByProducer implements Producer {
        final GroupBySubscriber parent;

        public GroupByProducer(GroupBySubscriber operatorGroupBy$GroupBySubscriber0) {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }
    }

    public static final class GroupBySubscriber extends Subscriber {
        static final AtomicIntegerFieldUpdater CANCELLED;
        static final AtomicIntegerFieldUpdater GROUP_COUNT;
        static final Object NULL_KEY;
        static final AtomicLongFieldUpdater REQUESTED;
        static final AtomicIntegerFieldUpdater WIP;
        final Subscriber actual;
        final int bufferSize;
        volatile int cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        volatile int groupCount;
        final Map groups;
        final Func1 keySelector;
        final GroupByProducer producer;
        final Queue queue;
        volatile long requested;
        final ProducerArbiter s;
        final Func1 valueSelector;
        volatile int wip;

        static {
        }

        public GroupBySubscriber(Subscriber subscriber0, Func1 func10, Func1 func11, int v, boolean z) {
            this.actual = subscriber0;
            this.keySelector = func10;
            this.valueSelector = func11;
            this.bufferSize = v;
            this.delayError = z;
            this.groups = new ConcurrentHashMap();
            this.queue = new ConcurrentLinkedQueue();
            GroupBySubscriber.GROUP_COUNT.lazySet(this, 1);
            this.s = new ProducerArbiter();
            this.s.request(((long)v));
            this.producer = new GroupByProducer(this);
        }

        public void cancel() {
        }

        public void cancel(Object object0) {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, Queue queue0) {
        }

        void drain() {
        }

        void errorAll(Subscriber subscriber0, Queue queue0, Throwable throwable0) {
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

        public void requestMore(long v) {
            if(v >= 0L) {
                BackpressureUtils.getAndAddRequest(GroupBySubscriber.REQUESTED, this, v);
                this.drain();
                return;
            }
            throw new IllegalArgumentException("n >= 0 required but it was " + v);
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void setProducer(Producer producer0) {
        }
    }

    static final class GroupedUnicast extends GroupedObservable {
        final State state;

        protected GroupedUnicast(Object object0, State operatorGroupBy$State0) {
        }

        public static GroupedUnicast createWith(Object object0, int v, GroupBySubscriber operatorGroupBy$GroupBySubscriber0, boolean z) {
        }

        public void onComplete() {
        }

        public void onError(Throwable throwable0) {
        }

        public void onNext(Object object0) {
        }
    }

    static final class State extends AtomicInteger implements OnSubscribe, Producer, Subscription {
        static final AtomicReferenceFieldUpdater ACTUAL;
        static final AtomicIntegerFieldUpdater CANCELLED;
        static final AtomicIntegerFieldUpdater ONCE;
        static final AtomicLongFieldUpdater REQUESTED;
        volatile Subscriber actual;
        volatile int cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final Object key;
        volatile int once;
        final GroupBySubscriber parent;
        final Queue queue;
        volatile long requested;
        private static final long serialVersionUID;

        static {
        }

        public State(int v, GroupBySubscriber operatorGroupBy$GroupBySubscriber0, Object object0, boolean z) {
        }

        public void call(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
            this.call(((Subscriber)object0));
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, boolean z2) {
        }

        void drain() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        public void onComplete() {
        }

        public void onError(Throwable throwable0) {
        }

        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    final int bufferSize;
    final boolean delayError;
    final Func1 keySelector;
    final Func1 valueSelector;

    public OperatorGroupBy(Func1 func10) {
    }

    public OperatorGroupBy(Func1 func10, Func1 func11) {
    }

    public OperatorGroupBy(Func1 func10, Func1 func11, int v, boolean z) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorGroupBy.1 implements Action0 {
            final GroupBySubscriber val$parent;

            dji.thirdparty.rx.internal.operators.OperatorGroupBy.1(OperatorGroupBy operatorGroupBy0, GroupBySubscriber operatorGroupBy$GroupBySubscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

