package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.subscribers.SubscriberResourceWrapper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableReplay extends ConnectableFlowable implements ResettableConnectable, HasUpstreamPublisher {
    static class BoundedReplayBuffer extends AtomicReference implements ReplayBuffer {
        long index;
        private static final long serialVersionUID;
        int size;
        Node tail;

        final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node flowableReplay$Node0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerSubscription flowableReplay$InnerSubscription0) {
        }

        final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node flowableReplay$Node0) {
        }

        final void collect(Collection collection0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public final void complete() {
        }

        final void eja() {
        }

        Node ejb() {
        }

        Object enterTransform(Object object0) {
            return object0;
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public final void error(Throwable throwable0) {
            Object object0 = this.enterTransform(NotificationLite.error(throwable0));
            long v = this.index + 1L;
            this.index = v;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Node(object0, v));
            this.truncateFinal();
        }

        boolean hasCompleted() {
        }

        boolean hasError() {
        }

        Object leaveTransform(Object object0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public final void next(Object object0) {
        }

        final void removeFirst() {
        }

        final void removeSome(int v) {
        }

        void truncate() {
        }

        void truncateFinal() {
        }
    }

    static final class ConnectableFlowableReplay extends ConnectableFlowable {
        private final ConnectableFlowable nkd;
        private final Flowable nke;

        ConnectableFlowableReplay(ConnectableFlowable connectableFlowable0, Flowable flowable0) {
        }

        @Override  // io.reactivex.flowables.ConnectableFlowable
        public void Wwwwwwwwwwwwwwww(Consumer consumer0) {
        }

        @Override  // io.reactivex.Flowable
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
            this.nke.subscribe(subscriber0);
        }
    }

    static final class DefaultUnboundedFactory implements Callable {
        @Override
        public Object call() {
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
            this.parent = flowableReplay$ReplaySubscriber0;
            this.child = subscriber0;
            this.totalRequested = new AtomicLong();
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        Object index() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        public long produced(long v) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    static final class MulticastFlowable extends Flowable {
        final class DisposableConsumer implements Consumer {
            private final SubscriberResourceWrapper nkg;
            final MulticastFlowable nkh;

            DisposableConsumer(MulticastFlowable flowableReplay$MulticastFlowable0, SubscriberResourceWrapper subscriberResourceWrapper0) {
            }

            public void Wwwwwwwwwwwwwwwwww(Disposable disposable0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwww(((Disposable)object0));
            }
        }

        private final Function njA;
        private final Callable nkf;

        MulticastFlowable(Callable callable0, Function function0) {
            this.nkf = callable0;
            this.njA = function0;
        }

        @Override  // io.reactivex.Flowable
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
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
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerSubscription arg1);

        void complete();

        void error(Throwable arg1);

        void next(Object arg1);
    }

    static final class ReplayBufferTask implements Callable {
        private final int bufferSize;

        ReplayBufferTask(int v) {
            this.bufferSize = v;
        }

        @Override
        public Object call() throws Exception {
        }

        public ReplayBuffer ejc() {
        }
    }

    static final class ReplayPublisher implements Publisher {
        private final Callable bufferFactory;
        private final AtomicReference njU;

        ReplayPublisher(AtomicReference atomicReference0, Callable callable0) {
        }

        @Override  // org.reactivestreams.Publisher
        public void subscribe(Subscriber subscriber0) {
        }
    }

    static final class ReplaySubscriber extends AtomicReference implements FlowableSubscriber, Disposable {
        final ReplayBuffer buffer;
        boolean done;
        final AtomicInteger management;
        long maxChildRequested;
        long maxUpstreamRequested;
        static final InnerSubscription[] nki;
        static final InnerSubscription[] nkj;
        private static final long serialVersionUID;
        final AtomicBoolean shouldConnect;
        final AtomicReference subscribers;

        static {
        }

        ReplaySubscriber(ReplayBuffer flowableReplay$ReplayBuffer0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerSubscription flowableReplay$InnerSubscription0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerSubscription flowableReplay$InnerSubscription0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.subscribers.set(ReplaySubscriber.nkj);
            SubscriptionHelper.cancel(this);
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        void manageRequests() {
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

    static final class ScheduledReplayBufferTask implements Callable {
        private final int bufferSize;
        private final long maxAge;
        private final Scheduler scheduler;
        private final TimeUnit unit;

        ScheduledReplayBufferTask(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override
        public Object call() throws Exception {
        }

        public ReplayBuffer ejc() {
            return new SizeAndTimeBoundReplayBuffer(this.bufferSize, this.maxAge, this.unit, this.scheduler);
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

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
        Node ejb() {
            Node flowableReplay$Node2;
            long v = this.scheduler.now(this.unit) - this.maxAge;
            Node flowableReplay$Node0 = (Node)this.get();
            for(Node flowableReplay$Node1 = (Node)flowableReplay$Node0.get(); true; flowableReplay$Node1 = (Node)flowableReplay$Node0.get()) {
                flowableReplay$Node2 = flowableReplay$Node0;
                flowableReplay$Node0 = flowableReplay$Node1;
                if(flowableReplay$Node0 == null) {
                    return flowableReplay$Node2;
                }
                Timed timed0 = (Timed)flowableReplay$Node0.value;
                if((NotificationLite.isComplete(timed0.value())) || (NotificationLite.isError(timed0.value())) || timed0.time() > v) {
                    return flowableReplay$Node2;
                }
            }
            return flowableReplay$Node2;
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
        Object enterTransform(Object object0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
        Object leaveTransform(Object object0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
        void truncate() {
            Node flowableReplay$Node2;
            long v = this.scheduler.now(this.unit) - this.maxAge;
            Node flowableReplay$Node0 = (Node)this.get();
            Node flowableReplay$Node1 = (Node)flowableReplay$Node0.get();
            int v1 = 0;
            while(true) {
            label_4:
                flowableReplay$Node2 = flowableReplay$Node0;
                flowableReplay$Node0 = flowableReplay$Node1;
                if(flowableReplay$Node0 == null) {
                    break;
                }
                if(this.size > this.limit) {
                    ++v1;
                    --this.size;
                    flowableReplay$Node1 = (Node)flowableReplay$Node0.get();
                    goto label_4;
                }
                if(((Timed)flowableReplay$Node0.value).time() > v) {
                    break;
                }
                ++v1;
                --this.size;
                flowableReplay$Node1 = (Node)flowableReplay$Node0.get();
            }
            if(v1 != 0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableReplay$Node2);
            }
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
        void truncateFinal() {
        }
    }

    static final class SizeBoundReplayBuffer extends BoundedReplayBuffer {
        final int limit;
        private static final long serialVersionUID;

        SizeBoundReplayBuffer(int v) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
        void truncate() {
        }
    }

    static final class UnboundedReplayBuffer extends ArrayList implements ReplayBuffer {
        private static final long serialVersionUID;
        volatile int size;

        UnboundedReplayBuffer(int v) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerSubscription flowableReplay$InnerSubscription0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public void complete() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public void error(Throwable throwable0) {
            this.add(NotificationLite.error(throwable0));
            ++this.size;
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$ReplayBuffer
        public void next(Object object0) {
            this.add(NotificationLite.next(object0));
            ++this.size;
        }
    }

    static final Callable DEFAULT_UNBOUNDED_FACTORY;
    final Callable bufferFactory;
    final AtomicReference current;
    final Publisher njT;
    final Flowable nja;

    static {
    }

    private FlowableReplay(Publisher publisher0, Flowable flowable0, AtomicReference atomicReference0, Callable callable0) {
    }

    @Override  // io.reactivex.flowables.ConnectableFlowable
    public void Wwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    @Override  // io.reactivex.internal.disposables.ResettableConnectable
    public void Wwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    public static ConnectableFlowable Wwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    public static ConnectableFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0, int v) {
    }

    public static ConnectableFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0, Function function0) {
        return new MulticastFlowable(callable0, function0);
    }

    public static ConnectableFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0, long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
    }

    static ConnectableFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0, Callable callable0) {
        AtomicReference atomicReference0 = new AtomicReference();
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FlowableReplay(new ReplayPublisher(atomicReference0, callable0), flowable0, atomicReference0, callable0));
    }

    public static ConnectableFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectableFlowable connectableFlowable0, Scheduler scheduler0) {
    }

    @Override  // io.reactivex.internal.fuseable.HasUpstreamPublisher
    public Publisher eiN() {
    }
}

