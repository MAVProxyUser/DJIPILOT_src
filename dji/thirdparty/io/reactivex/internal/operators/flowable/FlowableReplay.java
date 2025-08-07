package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.flowables.ConnectableFlowable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamPublisher;
import dji.thirdparty.io.reactivex.internal.subscribers.SubscriberResourceWrapper;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.BackpressureHelper;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import dji.thirdparty.io.reactivex.internal.util.NotificationLite;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableReplay extends ConnectableFlowable implements HasUpstreamPublisher {
    static class BoundedReplayBuffer extends AtomicReference implements ReplayBuffer {
        long index;
        private static final long serialVersionUID;
        int size;
        Node tail;

        final void addLast(Node flowableReplay$Node0) {
        }

        final void collect(Collection collection0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public final void complete() {
        }

        Object enterTransform(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public final void error(Throwable throwable0) {
        }

        boolean hasCompleted() {
            return this.tail.value != null && (NotificationLite.isComplete(this.leaveTransform(this.tail.value)));
        }

        boolean hasError() {
        }

        Object leaveTransform(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public final void next(Object object0) {
        }

        final void removeFirst() {
            Node flowableReplay$Node0 = (Node)((Node)this.get()).get();
            if(flowableReplay$Node0 != null) {
                --this.size;
                this.setFirst(flowableReplay$Node0);
                return;
            }
            throw new IllegalStateException("Empty list!");
        }

        final void removeSome(int v) {
            Node flowableReplay$Node0 = (Node)this.get();
            while(v > 0) {
                flowableReplay$Node0 = (Node)flowableReplay$Node0.get();
                --v;
                --this.size;
            }
            this.setFirst(flowableReplay$Node0);
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public final void replay(InnerSubscription flowableReplay$InnerSubscription0) {
        }

        final void setFirst(Node flowableReplay$Node0) {
        }

        void truncate() {
        }

        void truncateFinal() {
        }
    }

    static final class InnerSubscription extends AtomicLong implements Disposable, Subscription {
        static final long CANCELLED;
        final Subscriber child;
        boolean emitting;
        Object index;
        boolean missed;
        final ReplaySubscriber parent;
        private static final long serialVersionUID;
        final AtomicLong totalRequested;

        InnerSubscription(ReplaySubscriber flowableReplay$ReplaySubscriber0, Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        Object index() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.get() == 0x8000000000000000L;
        }

        public long produced(long v) {
            return BackpressureHelper.producedCancel(this, v);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
            if(SubscriptionHelper.validate(v)) {
                do {
                    long v1 = this.get();
                    if(v1 == 0x8000000000000000L) {
                        return;
                    }
                    if(v1 >= 0L && v == 0L) {
                        return;
                    }
                }
                while(!this.compareAndSet(v1, BackpressureHelper.addCap(v1, v)));
                BackpressureHelper.add(this.totalRequested, v);
                this.parent.manageRequests();
                this.parent.buffer.replay(this);
            }
        }
    }

    static final class Node extends AtomicReference {
        final long index;
        private static final long serialVersionUID;
        final Object value;

        Node(Object object0, long v) {
        }
    }

    interface ReplayBuffer {
        void complete();

        void error(Throwable arg1);

        void next(Object arg1);

        void replay(InnerSubscription arg1);
    }

    static final class ReplaySubscriber implements Disposable, Subscriber {
        static final InnerSubscription[] EMPTY;
        static final InnerSubscription[] TERMINATED;
        final ReplayBuffer buffer;
        boolean done;
        final AtomicInteger management;
        long maxChildRequested;
        long maxUpstreamRequested;
        final AtomicBoolean shouldConnect;
        final AtomicReference subscribers;
        volatile Subscription subscription;

        static {
        }

        ReplaySubscriber(ReplayBuffer flowableReplay$ReplayBuffer0) {
        }

        boolean add(InnerSubscription flowableReplay$InnerSubscription0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void manageRequests() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.validate(this.subscription, subscription0)) {
                this.subscription = subscription0;
                this.manageRequests();
                InnerSubscription[] arr_flowableReplay$InnerSubscription = (InnerSubscription[])this.subscribers.get();
                for(int v = 0; v < arr_flowableReplay$InnerSubscription.length; ++v) {
                    this.buffer.replay(arr_flowableReplay$InnerSubscription[v]);
                }
            }
        }

        void remove(InnerSubscription flowableReplay$InnerSubscription0) {
            InnerSubscription[] arr_flowableReplay$InnerSubscription1;
            do {
                InnerSubscription[] arr_flowableReplay$InnerSubscription = (InnerSubscription[])this.subscribers.get();
                int v = arr_flowableReplay$InnerSubscription.length;
                if(v == 0) {
                    return;
                }
                int v1 = -1;
                for(int v2 = 0; v2 < v; ++v2) {
                    if(arr_flowableReplay$InnerSubscription[v2].equals(flowableReplay$InnerSubscription0)) {
                        v1 = v2;
                        break;
                    }
                }
                if(v1 < 0) {
                    return;
                }
                if(v == 1) {
                    arr_flowableReplay$InnerSubscription1 = ReplaySubscriber.EMPTY;
                }
                else {
                    InnerSubscription[] arr_flowableReplay$InnerSubscription2 = new InnerSubscription[v - 1];
                    System.arraycopy(arr_flowableReplay$InnerSubscription, 0, arr_flowableReplay$InnerSubscription2, 0, v1);
                    System.arraycopy(arr_flowableReplay$InnerSubscription, v1 + 1, arr_flowableReplay$InnerSubscription2, v1, v - v1 - 1);
                    arr_flowableReplay$InnerSubscription1 = arr_flowableReplay$InnerSubscription2;
                }
            }
            while(!this.subscribers.compareAndSet(arr_flowableReplay$InnerSubscription, arr_flowableReplay$InnerSubscription1));
        }
    }

    static final class SizeAndTimeBoundReplayBuffer extends BoundedReplayBuffer {
        final int limit;
        final long maxAge;
        final Scheduler scheduler;
        private static final long serialVersionUID;
        final TimeUnit unit;

        SizeAndTimeBoundReplayBuffer(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
        Object enterTransform(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
        Object leaveTransform(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
        void truncate() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
        void truncateFinal() {
        }
    }

    static final class SizeBoundReplayBuffer extends BoundedReplayBuffer {
        final int limit;
        private static final long serialVersionUID;

        SizeBoundReplayBuffer(int v) {
            this.limit = v;
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
        void truncate() {
        }
    }

    static final class UnboundedReplayBuffer extends ArrayList implements ReplayBuffer {
        private static final long serialVersionUID;
        volatile int size;

        UnboundedReplayBuffer(int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public void complete() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public void error(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public void next(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public void replay(InnerSubscription flowableReplay$InnerSubscription0) {
        }
    }

    static final Callable DEFAULT_UNBOUNDED_FACTORY;
    final Callable bufferFactory;
    final AtomicReference current;
    final Publisher onSubscribe;
    final Publisher source;

    static {
    }

    private FlowableReplay(Publisher publisher0, Publisher publisher1, AtomicReference atomicReference0, Callable callable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.flowables.ConnectableFlowable
    public void connect(Consumer consumer0) {
        ReplaySubscriber flowableReplay$ReplaySubscriber1;
        ReplayBuffer flowableReplay$ReplayBuffer0;
        ReplaySubscriber flowableReplay$ReplaySubscriber0;
        do {
            flowableReplay$ReplaySubscriber0 = (ReplaySubscriber)this.current.get();
            if(flowableReplay$ReplaySubscriber0 != null && !flowableReplay$ReplaySubscriber0.isDisposed()) {
                goto label_10;
            }
            try {
                flowableReplay$ReplayBuffer0 = (ReplayBuffer)this.bufferFactory.call();
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                throw ExceptionHelper.wrapOrThrow(throwable0);
            }
            flowableReplay$ReplaySubscriber1 = new ReplaySubscriber(flowableReplay$ReplayBuffer0);
        }
        while(!this.current.compareAndSet(flowableReplay$ReplaySubscriber0, flowableReplay$ReplaySubscriber1));
        flowableReplay$ReplaySubscriber0 = flowableReplay$ReplaySubscriber1;
    label_10:
        int v = (flowableReplay$ReplaySubscriber0.shouldConnect.get()) || !flowableReplay$ReplaySubscriber0.shouldConnect.compareAndSet(false, true) ? 0 : 1;
        try {
            consumer0.accept(flowableReplay$ReplaySubscriber0);
        }
        catch(Throwable throwable1) {
            if(v != 0) {
                flowableReplay$ReplaySubscriber0.shouldConnect.compareAndSet(true, false);
            }
            Exceptions.throwIfFatal(throwable1);
            throw ExceptionHelper.wrapOrThrow(throwable1);
        }
        if(v != 0) {
            this.source.subscribe(flowableReplay$ReplaySubscriber0);
        }
    }

    public static ConnectableFlowable create(Publisher publisher0, int v) {

        final class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay.4 implements Callable {
            final int val$bufferSize;

            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay.4(int v) {
            }

            public ReplayBuffer call() {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public static ConnectableFlowable create(Publisher publisher0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static ConnectableFlowable create(Publisher publisher0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
        return FlowableReplay.create(publisher0, new Callable(v1, v, timeUnit0, scheduler0) {
            final int val$bufferSize;
            final long val$maxAge;
            final Scheduler val$scheduler;
            final TimeUnit val$unit;

            public ReplayBuffer call() {
            }

            @Override
            public Object call() throws Exception {
                return this.call();
            }
        });
    }

    static ConnectableFlowable create(Publisher publisher0, Callable callable0) {
        AtomicReference atomicReference0 = new AtomicReference();
        return RxJavaPlugins.onAssembly(new FlowableReplay(new Publisher(atomicReference0, callable0) {
            final Callable val$bufferFactory;
            final AtomicReference val$curr;

            @Override  // dji.thirdparty.org.reactivestreams.Publisher
            public void subscribe(Subscriber subscriber0) {
            }
        }, publisher0, atomicReference0, callable0));
    }

    public static ConnectableFlowable createFrom(Publisher publisher0) {
    }

    public static Flowable multicastSelector(Callable callable0, Function function0) {

        final class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay.2 implements Publisher {
            final Callable val$connectableFactory;
            final Function val$selector;

            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay.2(Callable callable0, Function function0) {
            }

            @Override  // dji.thirdparty.org.reactivestreams.Publisher
            public void subscribe(Subscriber subscriber0) {

                class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay.2.1 implements Consumer {
                    final SubscriberResourceWrapper val$srw;

                    dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay.2.1(dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay.2 flowableReplay$20, SubscriberResourceWrapper subscriberResourceWrapper0) {
                    }

                    public void accept(Disposable disposable0) {
                    }

                    @Override  // dji.thirdparty.io.reactivex.functions.Consumer
                    public void accept(Object object0) throws Exception {
                        this.accept(((Disposable)object0));
                    }
                }

            }
        }

    }

    public static ConnectableFlowable observeOn(ConnectableFlowable connectableFlowable0, Scheduler scheduler0) {

        final class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay.3 extends ConnectableFlowable {
            final ConnectableFlowable val$co;
            final Flowable val$observable;

            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay.3(ConnectableFlowable connectableFlowable0, Flowable flowable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.flowables.ConnectableFlowable
            public void connect(Consumer consumer0) {
                this.val$co.connect(consumer0);
            }

            @Override  // dji.thirdparty.io.reactivex.Flowable
            public void subscribeActual(Subscriber subscriber0) {
            }
        }

    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.HasUpstreamPublisher
    public Publisher source() {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }

    final class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay.1 implements Callable {
        @Override
        public Object call() {
        }
    }

}

