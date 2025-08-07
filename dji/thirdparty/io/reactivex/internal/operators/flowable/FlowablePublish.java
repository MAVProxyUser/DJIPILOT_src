package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.flowables.ConnectableFlowable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamPublisher;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowablePublish extends ConnectableFlowable implements HasUpstreamPublisher {
    static final class InnerSubscriber extends AtomicLong implements Subscription {
        final Subscriber child;
        volatile PublishSubscriber parent;
        private static final long serialVersionUID;

        InnerSubscriber(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        public long produced(long v) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            if(SubscriptionHelper.validate(v)) {
                BackpressureHelper.addCancel(this, v);
                PublishSubscriber flowablePublish$PublishSubscriber0 = this.parent;
                if(flowablePublish$PublishSubscriber0 != null) {
                    flowablePublish$PublishSubscriber0.dispatch();
                }
            }
        }
    }

    static final class PublishSubscriber extends AtomicInteger implements Disposable, Subscriber {
        static final InnerSubscriber[] EMPTY;
        static final InnerSubscriber[] TERMINATED;
        final int bufferSize;
        final AtomicReference current;
        volatile SimpleQueue queue;
        final AtomicReference s;
        private static final long serialVersionUID;
        final AtomicBoolean shouldConnect;
        int sourceMode;
        final AtomicReference subscribers;
        volatile Object terminalEvent;

        static {
        }

        PublishSubscriber(AtomicReference atomicReference0, int v) {
        }

        boolean add(InnerSubscriber flowablePublish$InnerSubscriber0) {
        }

        boolean checkTerminated(Object object0, boolean z) {
        }

        void dispatch() {
            Object object4;
            int v5;
            Object object2;
            if(this.getAndIncrement() != 0) {
                return;
            }
            int v = 1;
            while(true) {
            label_3:
                Object object0 = this.terminalEvent;
                SimpleQueue simpleQueue0 = this.queue;
                boolean z = simpleQueue0 == null || (simpleQueue0.isEmpty());
                if(this.checkTerminated(object0, z)) {
                    return;
                }
                if(z) {
                    break;
                }
                InnerSubscriber[] arr_flowablePublish$InnerSubscriber = (InnerSubscriber[])this.subscribers.get();
                long v1 = 0x7FFFFFFFFFFFFFFFL;
                int v2 = 0;
                int v3 = 0;
                while(v2 < arr_flowablePublish$InnerSubscriber.length) {
                    long v4 = arr_flowablePublish$InnerSubscriber[v2].get();
                    if(v4 >= 0L) {
                        v1 = Math.min(v1, v4);
                    }
                    else if(v4 == 0x8000000000000000L) {
                        ++v3;
                    }
                    ++v2;
                    z = z;
                }
                boolean z1 = z;
                if(arr_flowablePublish$InnerSubscriber.length == v3) {
                    Object object1 = this.terminalEvent;
                    try {
                        object2 = simpleQueue0.poll();
                    }
                    catch(Throwable throwable0) {
                        Exceptions.throwIfFatal(throwable0);
                        ((Subscription)this.s.get()).cancel();
                        object1 = NotificationLite.error(throwable0);
                        this.terminalEvent = object1;
                        object2 = null;
                    }
                    if(this.checkTerminated(object1, object2 == null)) {
                        return;
                    }
                    if(this.sourceMode != 1) {
                        ((Subscription)this.s.get()).request(1L);
                    }
                    v5 = v;
                }
                else {
                    v5 = v;
                    int v6 = 0;
                    while(((long)v6) < v1) {
                        Object object3 = this.terminalEvent;
                        try {
                            object4 = simpleQueue0.poll();
                        }
                        catch(Throwable throwable1) {
                            Exceptions.throwIfFatal(throwable1);
                            ((Subscription)this.s.get()).cancel();
                            object3 = NotificationLite.error(throwable1);
                            this.terminalEvent = object3;
                            object4 = null;
                        }
                        boolean z2 = object4 == null;
                        if(this.checkTerminated(object3, z2)) {
                            return;
                        }
                        if(z2) {
                            z1 = z2;
                            break;
                        }
                        Object object5 = NotificationLite.getValue(object4);
                        for(int v7 = 0; v7 < arr_flowablePublish$InnerSubscriber.length; ++v7) {
                            InnerSubscriber flowablePublish$InnerSubscriber0 = arr_flowablePublish$InnerSubscriber[v7];
                            if(flowablePublish$InnerSubscriber0.get() > 0L) {
                                flowablePublish$InnerSubscriber0.child.onNext(object5);
                                flowablePublish$InnerSubscriber0.produced(1L);
                            }
                        }
                        ++v6;
                        z1 = z2;
                    }
                    if(v6 > 0 && this.sourceMode != 1) {
                        ((Subscription)this.s.get()).request(((long)v6));
                    }
                    if(v1 == 0L || (z1)) {
                        goto label_80;
                    }
                }
                v = v5;
            }
            v5 = v;
        label_80:
            v = this.addAndGet(-v5);
            if(v != 0) {
                goto label_3;
            }
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            if(this.terminalEvent == null) {
                this.terminalEvent = NotificationLite.complete();
                this.dispatch();
            }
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

        void remove(InnerSubscriber flowablePublish$InnerSubscriber0) {
        }
    }

    static final long CANCELLED;
    final int bufferSize;
    final AtomicReference current;
    final Publisher onSubscribe;
    final Publisher source;

    private FlowablePublish(Publisher publisher0, Publisher publisher1, AtomicReference atomicReference0, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.flowables.ConnectableFlowable
    public void connect(Consumer consumer0) {
    }

    public static ConnectableFlowable create(Flowable flowable0, int v) {

        final class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowablePublish.1 implements Publisher {
            final int val$bufferSize;
            final AtomicReference val$curr;

            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowablePublish.1(AtomicReference atomicReference0, int v) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Publisher
            public void subscribe(Subscriber subscriber0) {
                PublishSubscriber flowablePublish$PublishSubscriber0;
                InnerSubscriber flowablePublish$InnerSubscriber0 = new InnerSubscriber(subscriber0);
                subscriber0.onSubscribe(flowablePublish$InnerSubscriber0);
                do {
                label_2:
                    flowablePublish$PublishSubscriber0 = (PublishSubscriber)this.val$curr.get();
                    if(flowablePublish$PublishSubscriber0 == null || (flowablePublish$PublishSubscriber0.isDisposed())) {
                        PublishSubscriber flowablePublish$PublishSubscriber1 = new PublishSubscriber(this.val$curr, this.val$bufferSize);
                        if(!this.val$curr.compareAndSet(flowablePublish$PublishSubscriber0, flowablePublish$PublishSubscriber1)) {
                            goto label_2;
                        }
                        flowablePublish$PublishSubscriber0 = flowablePublish$PublishSubscriber1;
                    }
                }
                while(!flowablePublish$PublishSubscriber0.add(flowablePublish$InnerSubscriber0));
                if(flowablePublish$InnerSubscriber0.get() == 0x8000000000000000L) {
                    flowablePublish$PublishSubscriber0.remove(flowablePublish$InnerSubscriber0);
                }
                else {
                    flowablePublish$InnerSubscriber0.parent = flowablePublish$PublishSubscriber0;
                }
                flowablePublish$PublishSubscriber0.dispatch();
            }
        }

    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamPublisher
    public Publisher source() {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

