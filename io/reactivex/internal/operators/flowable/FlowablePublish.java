package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowablePublish extends ConnectableFlowable implements HasUpstreamPublisher {
    static final class FlowablePublisher implements Publisher {
        private final int bufferSize;
        private final AtomicReference njU;

        FlowablePublisher(AtomicReference atomicReference0, int v) {
        }

        @Override  // org.reactivestreams.Publisher
        public void subscribe(Subscriber subscriber0) {
        }
    }

    static final class InnerSubscriber extends AtomicLong implements Subscription {
        final Subscriber child;
        long emitted;
        volatile PublishSubscriber parent;
        private static final long serialVersionUID;

        InnerSubscriber(Subscriber subscriber0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class PublishSubscriber extends AtomicInteger implements FlowableSubscriber, Disposable {
        final int bufferSize;
        final AtomicReference current;
        static final InnerSubscriber[] njV;
        static final InnerSubscriber[] njW;
        volatile SimpleQueue queue;
        private static final long serialVersionUID;
        final AtomicBoolean shouldConnect;
        int sourceMode;
        final AtomicReference subscribers;
        volatile Object terminalEvent;
        final AtomicReference upstream;

        static {
            PublishSubscriber.njV = new InnerSubscriber[0];
            PublishSubscriber.njW = new InnerSubscriber[0];
        }

        PublishSubscriber(AtomicReference atomicReference0, int v) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerSubscriber flowablePublish$InnerSubscriber0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerSubscriber flowablePublish$InnerSubscriber0) {
        }

        boolean checkTerminated(Object object0, boolean z) {
            int v = 0;
            if(object0 != null) {
                if(!NotificationLite.isComplete(object0)) {
                    goto label_11;
                }
                if(z) {
                    this.current.compareAndSet(this, null);
                    InnerSubscriber[] arr_flowablePublish$InnerSubscriber = (InnerSubscriber[])this.subscribers.getAndSet(PublishSubscriber.njW);
                    while(v < arr_flowablePublish$InnerSubscriber.length) {
                        arr_flowablePublish$InnerSubscriber[v].child.onComplete();
                        ++v;
                    }
                    return true;
                label_11:
                    Throwable throwable0 = NotificationLite.getError(object0);
                    this.current.compareAndSet(this, null);
                    InnerSubscriber[] arr_flowablePublish$InnerSubscriber1 = (InnerSubscriber[])this.subscribers.getAndSet(PublishSubscriber.njW);
                    if(arr_flowablePublish$InnerSubscriber1.length == 0) {
                        RxJavaPlugins.onError(throwable0);
                    }
                    else {
                        while(v < arr_flowablePublish$InnerSubscriber1.length) {
                            arr_flowablePublish$InnerSubscriber1[v].child.onError(throwable0);
                            ++v;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        void dispatch() {
            boolean z3;
            SimpleQueue simpleQueue1;
            Object object4;
            Object object2;
            boolean z;
            SimpleQueue simpleQueue0;
            if(this.getAndIncrement() != 0) {
                return;
            }
            AtomicReference atomicReference0 = this.subscribers;
            InnerSubscriber[] arr_flowablePublish$InnerSubscriber = (InnerSubscriber[])atomicReference0.get();
            int v = 1;
            while(true) {
            label_5:
                Object object0 = this.terminalEvent;
                simpleQueue0 = this.queue;
                z = simpleQueue0 == null || (simpleQueue0.isEmpty());
                if(this.checkTerminated(object0, z)) {
                    return;
                }
                if(z) {
                    goto label_91;
                }
                int v2 = 0;
                long v3 = 0x7FFFFFFFFFFFFFFFL;
                for(int v1 = 0; v1 < arr_flowablePublish$InnerSubscriber.length; ++v1) {
                    InnerSubscriber flowablePublish$InnerSubscriber0 = arr_flowablePublish$InnerSubscriber[v1];
                    long v4 = flowablePublish$InnerSubscriber0.get();
                    if(v4 == 0x8000000000000000L) {
                        ++v2;
                    }
                    else {
                        v3 = Math.min(v3, v4 - flowablePublish$InnerSubscriber0.emitted);
                    }
                }
                if(arr_flowablePublish$InnerSubscriber.length != v2) {
                    break;
                }
                Object object1 = this.terminalEvent;
                try {
                    object2 = simpleQueue0.poll();
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    ((Subscription)this.upstream.get()).cancel();
                    object1 = NotificationLite.error(throwable0);
                    this.terminalEvent = object1;
                    object2 = null;
                }
                if(this.checkTerminated(object1, object2 == null)) {
                    return;
                }
                if(this.sourceMode == 1) {
                    goto label_5;
                }
                ((Subscription)this.upstream.get()).request(1L);
            }
            boolean z1 = z;
            int v5 = 0;
            while(((long)v5) < v3) {
                Object object3 = this.terminalEvent;
                try {
                    object4 = simpleQueue0.poll();
                }
                catch(Throwable throwable1) {
                    Exceptions.throwIfFatal(throwable1);
                    ((Subscription)this.upstream.get()).cancel();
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
                int v6 = 0;
                int v7 = 0;
                while(v6 < arr_flowablePublish$InnerSubscriber.length) {
                    InnerSubscriber flowablePublish$InnerSubscriber1 = arr_flowablePublish$InnerSubscriber[v6];
                    long v8 = flowablePublish$InnerSubscriber1.get();
                    if(v8 == 0x8000000000000000L) {
                        simpleQueue1 = simpleQueue0;
                        z3 = z2;
                        v7 = 1;
                    }
                    else {
                        simpleQueue1 = simpleQueue0;
                        z3 = z2;
                        if(Long.compare(v8, 0x7FFFFFFFFFFFFFFFL) != 0) {
                            ++flowablePublish$InnerSubscriber1.emitted;
                        }
                        flowablePublish$InnerSubscriber1.child.onNext(object5);
                    }
                    ++v6;
                    simpleQueue0 = simpleQueue1;
                    z2 = z3;
                }
                ++v5;
                InnerSubscriber[] arr_flowablePublish$InnerSubscriber1 = (InnerSubscriber[])atomicReference0.get();
                if(v7 == 0 && arr_flowablePublish$InnerSubscriber1 == arr_flowablePublish$InnerSubscriber) {
                    simpleQueue0 = simpleQueue0;
                    z1 = z2;
                    continue;
                }
                arr_flowablePublish$InnerSubscriber = arr_flowablePublish$InnerSubscriber1;
                goto label_5;
            }
            if(v5 > 0 && this.sourceMode != 1) {
                ((Subscription)this.upstream.get()).request(((long)v5));
            }
            if(v3 != 0L && !z1) {
                goto label_5;
            }
        label_91:
            v = this.addAndGet(-v);
            if(v == 0) {
                return;
            }
            arr_flowablePublish$InnerSubscriber = (InnerSubscriber[])atomicReference0.get();
            goto label_5;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    static final long CANCELLED;
    final int bufferSize;
    final AtomicReference current;
    final Publisher njT;
    final Flowable nja;

    private FlowablePublish(Publisher publisher0, Flowable flowable0, AtomicReference atomicReference0, int v) {
    }

    @Override  // io.reactivex.flowables.ConnectableFlowable
    public void Wwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    public static ConnectableFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0, int v) {
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamPublisher
    public Publisher eiN() {
    }
}

