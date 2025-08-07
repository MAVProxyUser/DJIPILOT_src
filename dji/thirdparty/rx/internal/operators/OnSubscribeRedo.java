package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Notification;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.functions.Func2;
import dji.thirdparty.rx.internal.producers.ProducerArbiter;
import dji.thirdparty.rx.observers.Subscribers;
import dji.thirdparty.rx.subjects.BehaviorSubject;
import dji.thirdparty.rx.subscriptions.SerialSubscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public final class OnSubscribeRedo implements OnSubscribe {
    public static final class RedoFinite implements Func1 {
        final long count;

        public RedoFinite(long v) {
        }

        public Observable call(Observable observable0) {

            class dji.thirdparty.rx.internal.operators.OnSubscribeRedo.RedoFinite.1 implements Func1 {
                int num;

                dji.thirdparty.rx.internal.operators.OnSubscribeRedo.RedoFinite.1() {
                    RedoFinite.this = onSubscribeRedo$RedoFinite0;
                    super();
                    this.num = 0;
                }

                public Notification call(Notification notification0) {
                }

                @Override  // dji.thirdparty.rx.functions.Func1
                public Object call(Object object0) {
                }
            }

        }

        @Override  // dji.thirdparty.rx.functions.Func1
        public Object call(Object object0) {
        }
    }

    public static final class RetryWithPredicate implements Func1 {
        final Func2 predicate;

        public RetryWithPredicate(Func2 func20) {
        }

        public Observable call(Observable observable0) {

            class dji.thirdparty.rx.internal.operators.OnSubscribeRedo.RetryWithPredicate.1 implements Func2 {
                dji.thirdparty.rx.internal.operators.OnSubscribeRedo.RetryWithPredicate.1() {
                    RetryWithPredicate.this = onSubscribeRedo$RetryWithPredicate0;
                    super();
                }

                public Notification call(Notification notification0, Notification notification1) {
                }

                @Override  // dji.thirdparty.rx.functions.Func2
                public Object call(Object object0, Object object1) {
                }
            }

        }

        @Override  // dji.thirdparty.rx.functions.Func1
        public Object call(Object object0) {
        }
    }

    static final Func1 REDO_INFINITE;
    private final Func1 controlHandlerFunction;
    private final Scheduler scheduler;
    final Observable source;
    final boolean stopOnComplete;
    final boolean stopOnError;

    static {
    }

    private OnSubscribeRedo(Observable observable0, Func1 func10, boolean z, boolean z1, Scheduler scheduler0) {
    }

    public void call(Subscriber subscriber0) {
        AtomicBoolean atomicBoolean0 = new AtomicBoolean(true);
        AtomicLong atomicLong0 = new AtomicLong();
        Worker scheduler$Worker0 = this.scheduler.createWorker();
        subscriber0.add(scheduler$Worker0);
        SerialSubscription serialSubscription0 = new SerialSubscription();
        subscriber0.add(serialSubscription0);
        BehaviorSubject behaviorSubject0 = BehaviorSubject.create();
        behaviorSubject0.subscribe(Subscribers.empty());
        ProducerArbiter producerArbiter0 = new ProducerArbiter();
        dji.thirdparty.rx.internal.operators.OnSubscribeRedo.2 onSubscribeRedo$20 = new Action0(subscriber0, behaviorSubject0, producerArbiter0, atomicLong0, serialSubscription0) {
            final ProducerArbiter val$arbiter;
            final Subscriber val$child;
            final AtomicLong val$consumerCapacity;
            final SerialSubscription val$sourceSubscriptions;
            final BehaviorSubject val$terminals;

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
                if(this.val$child.isUnsubscribed()) {
                    return;
                }
                dji.thirdparty.rx.internal.operators.OnSubscribeRedo.2.1 onSubscribeRedo$2$10 = new Subscriber() {
                    boolean done;

                    private void decrementConsumerCapacity() {
                        do {
                            long v = dji.thirdparty.rx.internal.operators.OnSubscribeRedo.2.this.val$consumerCapacity.get();
                        }
                        while(v != 0x7FFFFFFFFFFFFFFFL && !dji.thirdparty.rx.internal.operators.OnSubscribeRedo.2.this.val$consumerCapacity.compareAndSet(v, v - 1L));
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
                };
                this.val$sourceSubscriptions.set(onSubscribeRedo$2$10);
                OnSubscribeRedo.this.source.unsafeSubscribe(onSubscribeRedo$2$10);
            }
        };
        Observable observable0 = behaviorSubject0.lift(new Operator() {
            public Subscriber call(Subscriber subscriber0) {

                class dji.thirdparty.rx.internal.operators.OnSubscribeRedo.3.1 extends Subscriber {
                    final Subscriber val$filteredTerminals;

                    dji.thirdparty.rx.internal.operators.OnSubscribeRedo.3.1(dji.thirdparty.rx.internal.operators.OnSubscribeRedo.3 onSubscribeRedo$30, Subscriber subscriber0, Subscriber subscriber1) {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onError(Throwable throwable0) {
                    }

                    public void onNext(Notification notification0) {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onNext(Object object0) {
                    }

                    @Override  // dji.thirdparty.rx.Subscriber
                    public void setProducer(Producer producer0) {
                        producer0.request(0x7FFFFFFFFFFFFFFFL);
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        });
        scheduler$Worker0.schedule(new Action0(((Observable)this.controlHandlerFunction.call(observable0)), subscriber0, atomicLong0, scheduler$Worker0, onSubscribeRedo$20, atomicBoolean0) {
            final Subscriber val$child;
            final AtomicLong val$consumerCapacity;
            final Observable val$restarts;
            final AtomicBoolean val$resumeBoundary;
            final Action0 val$subscribeToSource;
            final Worker val$worker;

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
                dji.thirdparty.rx.internal.operators.OnSubscribeRedo.4.1 onSubscribeRedo$4$10 = new Subscriber(this.val$child) {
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
                };
                this.val$restarts.unsafeSubscribe(onSubscribeRedo$4$10);
            }
        });
        subscriber0.setProducer(new Producer(atomicLong0, producerArbiter0, atomicBoolean0, scheduler$Worker0, onSubscribeRedo$20) {
            final ProducerArbiter val$arbiter;
            final AtomicLong val$consumerCapacity;
            final AtomicBoolean val$resumeBoundary;
            final Action0 val$subscribeToSource;
            final Worker val$worker;

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
            }
        });
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }

    public static Observable redo(Observable observable0, Func1 func10, Scheduler scheduler0) {
    }

    public static Observable repeat(Observable observable0) {
    }

    public static Observable repeat(Observable observable0, long v) {
    }

    public static Observable repeat(Observable observable0, long v, Scheduler scheduler0) {
        int v1 = Long.compare(v, 0L);
        if(v1 == 0) {
            return Observable.empty();
        }
        if(v1 >= 0) {
            return OnSubscribeRedo.repeat(observable0, new RedoFinite(v - 1L), scheduler0);
        }
        throw new IllegalArgumentException("count >= 0 expected");
    }

    public static Observable repeat(Observable observable0, Scheduler scheduler0) {
    }

    public static Observable repeat(Observable observable0, Func1 func10) {
    }

    public static Observable repeat(Observable observable0, Func1 func10, Scheduler scheduler0) {
    }

    public static Observable retry(Observable observable0) {
        return OnSubscribeRedo.retry(observable0, OnSubscribeRedo.REDO_INFINITE);
    }

    public static Observable retry(Observable observable0, long v) {
        int v1 = Long.compare(v, 0L);
        if(v1 >= 0) {
            return v1 == 0 ? observable0 : OnSubscribeRedo.retry(observable0, new RedoFinite(v));
        }
        throw new IllegalArgumentException("count >= 0 expected");
    }

    public static Observable retry(Observable observable0, Func1 func10) {
    }

    public static Observable retry(Observable observable0, Func1 func10, Scheduler scheduler0) {
    }

    final class dji.thirdparty.rx.internal.operators.OnSubscribeRedo.1 implements Func1 {
        public Observable call(Observable observable0) {

            class dji.thirdparty.rx.internal.operators.OnSubscribeRedo.1.1 implements Func1 {
                dji.thirdparty.rx.internal.operators.OnSubscribeRedo.1.1() {
                    dji.thirdparty.rx.internal.operators.OnSubscribeRedo.1.this = onSubscribeRedo$10;
                    super();
                }

                public Notification call(Notification notification0) {
                    return Notification.createOnNext(null);
                }

                @Override  // dji.thirdparty.rx.functions.Func1
                public Object call(Object object0) {
                }
            }

        }

        @Override  // dji.thirdparty.rx.functions.Func1
        public Object call(Object object0) {
        }
    }

}

