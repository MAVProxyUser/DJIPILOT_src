package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.internal.util.RxRingBuffer;
import dji.thirdparty.rx.internal.util.SynchronizedQueue;
import dji.thirdparty.rx.internal.util.unsafe.SpscArrayQueue;
import dji.thirdparty.rx.internal.util.unsafe.UnsafeAccess;
import dji.thirdparty.rx.observables.ConnectableObservable;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class OperatorPublish extends ConnectableObservable {
    static final class InnerProducer extends AtomicLong implements Producer, Subscription {
        static final long NOT_REQUESTED;
        static final long UNSUBSCRIBED;
        final Subscriber child;
        final PublishSubscriber parent;
        private static final long serialVersionUID;

        public InnerProducer(PublishSubscriber operatorPublish$PublishSubscriber0, Subscriber subscriber0) {
            this.parent = operatorPublish$PublishSubscriber0;
            this.child = subscriber0;
            this.lazySet(0xC000000000000000L);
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
        }
    }

    static final class PublishSubscriber extends Subscriber implements Subscription {
        static final InnerProducer[] EMPTY;
        static final InnerProducer[] TERMINATED;
        final AtomicReference current;
        boolean emitting;
        boolean missed;
        final NotificationLite nl;
        final AtomicReference producers;
        final Queue queue;
        final AtomicBoolean shouldConnect;
        volatile Object terminalEvent;

        static {
        }

        public PublishSubscriber(AtomicReference atomicReference0) {
            SpscArrayQueue spscArrayQueue0 = UnsafeAccess.isUnsafeAvailable() ? new SpscArrayQueue(RxRingBuffer.SIZE) : new SynchronizedQueue(RxRingBuffer.SIZE);
            this.queue = spscArrayQueue0;
            this.nl = NotificationLite.instance();
            this.producers = new AtomicReference(PublishSubscriber.EMPTY);
            this.current = atomicReference0;
            this.shouldConnect = new AtomicBoolean();
        }

        boolean add(InnerProducer operatorPublish$InnerProducer0) {
            if(operatorPublish$InnerProducer0 != null) {
                do {
                    InnerProducer[] arr_operatorPublish$InnerProducer = (InnerProducer[])this.producers.get();
                    if(arr_operatorPublish$InnerProducer == PublishSubscriber.TERMINATED) {
                        return false;
                    }
                    InnerProducer[] arr_operatorPublish$InnerProducer1 = new InnerProducer[arr_operatorPublish$InnerProducer.length + 1];
                    System.arraycopy(arr_operatorPublish$InnerProducer, 0, arr_operatorPublish$InnerProducer1, 0, arr_operatorPublish$InnerProducer.length);
                    arr_operatorPublish$InnerProducer1[arr_operatorPublish$InnerProducer.length] = operatorPublish$InnerProducer0;
                }
                while(!this.producers.compareAndSet(arr_operatorPublish$InnerProducer, arr_operatorPublish$InnerProducer1));
                return true;
            }
            throw new NullPointerException();
        }

        boolean checkTerminated(Object object0, boolean z) {
        }

        void dispatch() {
        }

        void init() {

            class dji.thirdparty.rx.internal.operators.OperatorPublish.PublishSubscriber.1 implements Action0 {
                dji.thirdparty.rx.internal.operators.OperatorPublish.PublishSubscriber.1(PublishSubscriber operatorPublish$PublishSubscriber0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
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
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void onStart() {
        }

        void remove(InnerProducer operatorPublish$InnerProducer0) {
        }
    }

    final AtomicReference current;
    final Observable source;

    private OperatorPublish(OnSubscribe observable$OnSubscribe0, Observable observable0, AtomicReference atomicReference0) {
        super(observable$OnSubscribe0);
        this.source = observable0;
        this.current = atomicReference0;
    }

    @Override  // dji.thirdparty.rx.observables.ConnectableObservable
    public void connect(Action1 action10) {
    }

    public static Observable create(Observable observable0, Func1 func10) {
        return OperatorPublish.create(observable0, func10, false);
    }

    public static Observable create(Observable observable0, Func1 func10, boolean z) {

        final class dji.thirdparty.rx.internal.operators.OperatorPublish.2 implements OnSubscribe {
            final boolean val$delayError;
            final Func1 val$selector;
            final Observable val$source;

            dji.thirdparty.rx.internal.operators.OperatorPublish.2(boolean z, Func1 func10, Observable observable0) {
                this.val$delayError = z;
                this.val$selector = func10;
                this.val$source = observable0;
                super();
            }

            public void call(Subscriber subscriber0) {

                class dji.thirdparty.rx.internal.operators.OperatorPublish.2.1 extends Subscriber {
                    final Subscriber val$child;
                    final OnSubscribePublishMulticast val$op;

                    dji.thirdparty.rx.internal.operators.OperatorPublish.2.1(dji.thirdparty.rx.internal.operators.OperatorPublish.2 operatorPublish$20, Subscriber subscriber0, OnSubscribePublishMulticast onSubscribePublishMulticast0) {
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

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static ConnectableObservable create(Observable observable0) {
        AtomicReference atomicReference0 = new AtomicReference();
        return new OperatorPublish(new OnSubscribe(atomicReference0) {
            final AtomicReference val$curr;

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }, observable0, atomicReference0);
    }
}

