package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.observables.ConnectableObservable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class OperatorReplay extends ConnectableObservable {
    static class BoundedReplayBuffer extends AtomicReference implements ReplayBuffer {
        long index;
        final NotificationLite nl;
        private static final long serialVersionUID;
        int size;
        Node tail;

        public BoundedReplayBuffer() {
            this.nl = NotificationLite.instance();
            Node operatorReplay$Node0 = new Node(null, 0L);
            this.tail = operatorReplay$Node0;
            this.set(operatorReplay$Node0);
        }

        final void addLast(Node operatorReplay$Node0) {
        }

        final void collect(Collection collection0) {
            Node operatorReplay$Node0 = (Node)this.get();
            while(true) {
                operatorReplay$Node0 = (Node)operatorReplay$Node0.get();
                if(operatorReplay$Node0 == null) {
                    return;
                }
                Object object0 = this.leaveTransform(operatorReplay$Node0.value);
                if((this.nl.isCompleted(object0)) || (this.nl.isError(object0))) {
                    return;
                }
                collection0.add(this.nl.getValue(object0));
            }
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$ReplayBuffer
        public final void complete() {
        }

        Object enterTransform(Object object0) {
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$ReplayBuffer
        public final void error(Throwable throwable0) {
        }

        boolean hasCompleted() {
        }

        boolean hasError() {
        }

        Object leaveTransform(Object object0) {
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$ReplayBuffer
        public final void next(Object object0) {
        }

        final void removeFirst() {
        }

        final void removeSome(int v) {
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$ReplayBuffer
        public final void replay(InnerProducer operatorReplay$InnerProducer0) {
        }

        final void setFirst(Node operatorReplay$Node0) {
        }

        void truncate() {
        }

        void truncateFinal() {
        }
    }

    static final class InnerProducer extends AtomicLong implements Producer, Subscription {
        static final long UNSUBSCRIBED;
        final Subscriber child;
        boolean emitting;
        Object index;
        boolean missed;
        final ReplaySubscriber parent;
        private static final long serialVersionUID;
        final AtomicLong totalRequested;

        public InnerProducer(ReplaySubscriber operatorReplay$ReplaySubscriber0, Subscriber subscriber0) {
            this.parent = operatorReplay$ReplaySubscriber0;
            this.child = subscriber0;
            this.totalRequested = new AtomicLong();
        }

        void addTotalRequested(long v) {
        }

        Object index() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        public long produced(long v) {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
            if(this.get() != 0x8000000000000000L && this.getAndSet(0x8000000000000000L) != 0x8000000000000000L) {
                this.parent.remove(this);
                this.parent.manageRequests();
            }
        }
    }

    static final class Node extends AtomicReference {
        final long index;
        private static final long serialVersionUID;
        final Object value;

        public Node(Object object0, long v) {
        }
    }

    interface ReplayBuffer {
        void complete();

        void error(Throwable arg1);

        void next(Object arg1);

        void replay(InnerProducer arg1);
    }

    static final class ReplaySubscriber extends Subscriber implements Subscription {
        static final InnerProducer[] EMPTY;
        static final InnerProducer[] TERMINATED;
        final ReplayBuffer buffer;
        boolean done;
        boolean emitting;
        long maxChildRequested;
        long maxUpstreamRequested;
        boolean missed;
        final NotificationLite nl;
        volatile Producer producer;
        final AtomicReference producers;
        final AtomicBoolean shouldConnect;

        static {
        }

        public ReplaySubscriber(AtomicReference atomicReference0, ReplayBuffer operatorReplay$ReplayBuffer0) {
        }

        boolean add(InnerProducer operatorReplay$InnerProducer0) {
            if(operatorReplay$InnerProducer0 != null) {
                do {
                    InnerProducer[] arr_operatorReplay$InnerProducer = (InnerProducer[])this.producers.get();
                    if(arr_operatorReplay$InnerProducer == ReplaySubscriber.TERMINATED) {
                        return false;
                    }
                    InnerProducer[] arr_operatorReplay$InnerProducer1 = new InnerProducer[arr_operatorReplay$InnerProducer.length + 1];
                    System.arraycopy(arr_operatorReplay$InnerProducer, 0, arr_operatorReplay$InnerProducer1, 0, arr_operatorReplay$InnerProducer.length);
                    arr_operatorReplay$InnerProducer1[arr_operatorReplay$InnerProducer.length] = operatorReplay$InnerProducer0;
                }
                while(!this.producers.compareAndSet(arr_operatorReplay$InnerProducer, arr_operatorReplay$InnerProducer1));
                return true;
            }
            throw new NullPointerException();
        }

        void init() {

            class dji.thirdparty.rx.internal.operators.OperatorReplay.ReplaySubscriber.1 implements Action0 {
                dji.thirdparty.rx.internal.operators.OperatorReplay.ReplaySubscriber.1(ReplaySubscriber operatorReplay$ReplaySubscriber0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }

        }

        void manageRequests() {
            if(this.isUnsubscribed()) {
                return;
            }
            synchronized(this) {
                if(this.emitting) {
                    this.missed = true;
                    return;
                }
                this.emitting = true;
            }
            while(true) {
                if(this.isUnsubscribed()) {
                    return;
                }
                InnerProducer[] arr_operatorReplay$InnerProducer = (InnerProducer[])this.producers.get();
                long v = this.maxChildRequested;
                long v1 = v;
                for(int v2 = 0; v2 < arr_operatorReplay$InnerProducer.length; ++v2) {
                    v1 = Math.max(v1, arr_operatorReplay$InnerProducer[v2].totalRequested.get());
                }
                long v3 = this.maxUpstreamRequested;
                Producer producer0 = this.producer;
                long v4 = v1 - v;
                if(v4 != 0L) {
                    this.maxChildRequested = v1;
                    if(producer0 == null) {
                        this.maxUpstreamRequested = v3 + v4 >= 0L ? v3 + v4 : 0x7FFFFFFFFFFFFFFFL;
                    }
                    else if(v3 != 0L) {
                        this.maxUpstreamRequested = 0L;
                        producer0.request(v3 + v4);
                    }
                    else {
                        producer0.request(v4);
                    }
                }
                else if(v3 != 0L && producer0 != null) {
                    this.maxUpstreamRequested = 0L;
                    producer0.request(v3);
                }
                synchronized(this) {
                    if(!this.missed) {
                        this.emitting = false;
                        return;
                    }
                    this.missed = false;
                }
            }
            throw throwable1;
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

        void remove(InnerProducer operatorReplay$InnerProducer0) {
            InnerProducer[] arr_operatorReplay$InnerProducer1;
            do {
                InnerProducer[] arr_operatorReplay$InnerProducer = (InnerProducer[])this.producers.get();
                if(arr_operatorReplay$InnerProducer == ReplaySubscriber.EMPTY || arr_operatorReplay$InnerProducer == ReplaySubscriber.TERMINATED) {
                    return;
                }
                int v = -1;
                for(int v1 = 0; v1 < arr_operatorReplay$InnerProducer.length; ++v1) {
                    if(arr_operatorReplay$InnerProducer[v1].equals(operatorReplay$InnerProducer0)) {
                        v = v1;
                        break;
                    }
                }
                if(v < 0) {
                    return;
                }
                if(arr_operatorReplay$InnerProducer.length == 1) {
                    arr_operatorReplay$InnerProducer1 = ReplaySubscriber.EMPTY;
                }
                else {
                    InnerProducer[] arr_operatorReplay$InnerProducer2 = new InnerProducer[arr_operatorReplay$InnerProducer.length - 1];
                    System.arraycopy(arr_operatorReplay$InnerProducer, 0, arr_operatorReplay$InnerProducer2, 0, v);
                    System.arraycopy(arr_operatorReplay$InnerProducer, v + 1, arr_operatorReplay$InnerProducer2, v, arr_operatorReplay$InnerProducer.length - v - 1);
                    arr_operatorReplay$InnerProducer1 = arr_operatorReplay$InnerProducer2;
                }
            }
            while(!this.producers.compareAndSet(arr_operatorReplay$InnerProducer, arr_operatorReplay$InnerProducer1));
        }

        void replay() {
            InnerProducer[] arr_operatorReplay$InnerProducer = (InnerProducer[])this.producers.get();
            for(int v = 0; v < arr_operatorReplay$InnerProducer.length; ++v) {
                this.buffer.replay(arr_operatorReplay$InnerProducer[v]);
            }
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void setProducer(Producer producer0) {
        }
    }

    static final class SizeAndTimeBoundReplayBuffer extends BoundedReplayBuffer {
        final int limit;
        final long maxAgeInMillis;
        final Scheduler scheduler;
        private static final long serialVersionUID;

        public SizeAndTimeBoundReplayBuffer(int v, long v1, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$BoundedReplayBuffer
        Object enterTransform(Object object0) {
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$BoundedReplayBuffer
        Object leaveTransform(Object object0) {
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$BoundedReplayBuffer
        void truncate() {
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$BoundedReplayBuffer
        void truncateFinal() {
        }
    }

    static final class SizeBoundReplayBuffer extends BoundedReplayBuffer {
        final int limit;
        private static final long serialVersionUID;

        public SizeBoundReplayBuffer(int v) {
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$BoundedReplayBuffer
        void truncate() {
        }
    }

    static final class UnboundedReplayBuffer extends ArrayList implements ReplayBuffer {
        final NotificationLite nl;
        private static final long serialVersionUID;
        volatile int size;

        public UnboundedReplayBuffer(int v) {
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$ReplayBuffer
        public void complete() {
            this.add(this.nl.completed());
            ++this.size;
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$ReplayBuffer
        public void error(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$ReplayBuffer
        public void next(Object object0) {
        }

        @Override  // dji.thirdparty.rx.internal.operators.OperatorReplay$ReplayBuffer
        public void replay(InnerProducer operatorReplay$InnerProducer0) {
        }
    }

    static final Func0 DEFAULT_UNBOUNDED_FACTORY;
    final Func0 bufferFactory;
    final AtomicReference current;
    final Observable source;

    static {
        OperatorReplay.DEFAULT_UNBOUNDED_FACTORY = new Func0() {
            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        };
    }

    private OperatorReplay(OnSubscribe observable$OnSubscribe0, Observable observable0, AtomicReference atomicReference0, Func0 func00) {
    }

    @Override  // dji.thirdparty.rx.observables.ConnectableObservable
    public void connect(Action1 action10) {
    }

    public static ConnectableObservable create(Observable observable0) {
    }

    public static ConnectableObservable create(Observable observable0, int v) {
        return v == 0x7FFFFFFF ? OperatorReplay.create(observable0) : OperatorReplay.create(observable0, new Func0(v) {
            final int val$bufferSize;

            public ReplayBuffer call() {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        });
    }

    public static ConnectableObservable create(Observable observable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        return OperatorReplay.create(observable0, v, timeUnit0, scheduler0, 0x7FFFFFFF);
    }

    public static ConnectableObservable create(Observable observable0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {

        final class dji.thirdparty.rx.internal.operators.OperatorReplay.6 implements Func0 {
            final int val$bufferSize;
            final long val$maxAgeInMillis;
            final Scheduler val$scheduler;

            dji.thirdparty.rx.internal.operators.OperatorReplay.6(int v, long v1, Scheduler scheduler0) {
            }

            public ReplayBuffer call() {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        }

    }

    static ConnectableObservable create(Observable observable0, Func0 func00) {
        AtomicReference atomicReference0 = new AtomicReference();
        return new OperatorReplay(new OnSubscribe(atomicReference0, func00) {
            final Func0 val$bufferFactory;
            final AtomicReference val$curr;

            public void call(Subscriber subscriber0) {
                ReplaySubscriber operatorReplay$ReplaySubscriber1;
                ReplaySubscriber operatorReplay$ReplaySubscriber0;
                do {
                    operatorReplay$ReplaySubscriber0 = (ReplaySubscriber)this.val$curr.get();
                    if(operatorReplay$ReplaySubscriber0 != null) {
                        goto label_7;
                    }
                    ReplayBuffer operatorReplay$ReplayBuffer0 = (ReplayBuffer)this.val$bufferFactory.call();
                    operatorReplay$ReplaySubscriber1 = new ReplaySubscriber(this.val$curr, operatorReplay$ReplayBuffer0);
                    operatorReplay$ReplaySubscriber1.init();
                }
                while(!this.val$curr.compareAndSet(null, operatorReplay$ReplaySubscriber1));
                operatorReplay$ReplaySubscriber0 = operatorReplay$ReplaySubscriber1;
            label_7:
                InnerProducer operatorReplay$InnerProducer0 = new InnerProducer(operatorReplay$ReplaySubscriber0, subscriber0);
                operatorReplay$ReplaySubscriber0.add(operatorReplay$InnerProducer0);
                subscriber0.add(operatorReplay$InnerProducer0);
                operatorReplay$ReplaySubscriber0.buffer.replay(operatorReplay$InnerProducer0);
                subscriber0.setProducer(operatorReplay$InnerProducer0);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }, observable0, atomicReference0, func00);
    }

    public static Observable multicastSelector(Func0 func00, Func1 func10) {
        return Observable.create(new OnSubscribe(func00, func10) {
            final Func0 val$connectableFactory;
            final Func1 val$selector;

            public void call(Subscriber subscriber0) {

                class dji.thirdparty.rx.internal.operators.OperatorReplay.2.1 implements Action1 {
                    final Subscriber val$child;

                    dji.thirdparty.rx.internal.operators.OperatorReplay.2.1(dji.thirdparty.rx.internal.operators.OperatorReplay.2 operatorReplay$20, Subscriber subscriber0) {
                    }

                    public void call(Subscription subscription0) {
                        this.val$child.add(subscription0);
                    }

                    @Override  // dji.thirdparty.rx.functions.Action1
                    public void call(Object object0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        });
    }

    public static ConnectableObservable observeOn(ConnectableObservable connectableObservable0, Scheduler scheduler0) {

        final class dji.thirdparty.rx.internal.operators.OperatorReplay.4 extends ConnectableObservable {
            final ConnectableObservable val$co;

            dji.thirdparty.rx.internal.operators.OperatorReplay.4(OnSubscribe observable$OnSubscribe0, ConnectableObservable connectableObservable0) {
                this.val$co = connectableObservable0;
                super(observable$OnSubscribe0);
            }

            @Override  // dji.thirdparty.rx.observables.ConnectableObservable
            public void connect(Action1 action10) {
            }
        }


        final class dji.thirdparty.rx.internal.operators.OperatorReplay.3 implements OnSubscribe {
            final Observable val$observable;

            dji.thirdparty.rx.internal.operators.OperatorReplay.3(Observable observable0) {
            }

            public void call(Subscriber subscriber0) {

                class dji.thirdparty.rx.internal.operators.OperatorReplay.3.1 extends Subscriber {
                    final Subscriber val$child;

                    dji.thirdparty.rx.internal.operators.OperatorReplay.3.1(Subscriber subscriber0, Subscriber subscriber1) {
                        dji.thirdparty.rx.internal.operators.OperatorReplay.3.this = operatorReplay$30;
                        this.val$child = subscriber1;
                        super(subscriber0);
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onError(Throwable throwable0) {
                        this.val$child.onError(throwable0);
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onNext(Object object0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }
}

