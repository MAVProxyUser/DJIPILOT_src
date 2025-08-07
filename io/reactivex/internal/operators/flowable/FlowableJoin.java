package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableJoin extends AbstractFlowableWithUpstream {
    static final class JoinSubscription extends AtomicInteger implements JoinSupport, Subscription {
        static final Integer LEFT_CLOSE;
        static final Integer LEFT_VALUE;
        static final Integer RIGHT_CLOSE;
        static final Integer RIGHT_VALUE;
        final AtomicInteger active;
        volatile boolean cancelled;
        final CompositeDisposable disposables;
        final Subscriber downstream;
        final AtomicReference error;
        final Function leftEnd;
        int leftIndex;
        final Map lefts;
        final SpscLinkedArrayQueue queue;
        final AtomicLong requested;
        final BiFunction resultSelector;
        final Function rightEnd;
        int rightIndex;
        final Map rights;
        private static final long serialVersionUID;

        static {
        }

        JoinSubscription(Subscriber subscriber0, Function function0, Function function1, BiFunction biFunction0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftRightSubscriber flowableGroupJoin$LeftRightSubscriber0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Subscriber subscriber0, SimpleQueue simpleQueue0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber0) {
            synchronized(this) {
                this.queue.offer((z ? JoinSubscription.LEFT_CLOSE : JoinSubscription.RIGHT_CLOSE), flowableGroupJoin$LeftRightEndSubscriber0);
            }
            this.drain();
        }

        @Override  // org.reactivestreams.Subscription
        public void cancel() {
        }

        void cancelAll() {
        }

        void drain() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerCloseError(Throwable throwable0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerError(Throwable throwable0) {
            if(ExceptionHelper.addThrowable(this.error, throwable0)) {
                this.active.decrementAndGet();
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerValue(boolean z, Object object0) {
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    final Function leftEnd;
    final Publisher other;
    final BiFunction resultSelector;
    final Function rightEnd;

    public FlowableJoin(Flowable flowable0, Publisher publisher0, Function function0, Function function1, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        JoinSubscription flowableJoin$JoinSubscription0 = new JoinSubscription(subscriber0, this.leftEnd, this.rightEnd, this.resultSelector);
        subscriber0.onSubscribe(flowableJoin$JoinSubscription0);
        LeftRightSubscriber flowableGroupJoin$LeftRightSubscriber0 = new LeftRightSubscriber(flowableJoin$JoinSubscription0, true);
        flowableJoin$JoinSubscription0.disposables.Wwwwwwwwwwwwwwwwwwwwwwww(flowableGroupJoin$LeftRightSubscriber0);
        LeftRightSubscriber flowableGroupJoin$LeftRightSubscriber1 = new LeftRightSubscriber(flowableJoin$JoinSubscription0, false);
        flowableJoin$JoinSubscription0.disposables.Wwwwwwwwwwwwwwwwwwwwwwww(flowableGroupJoin$LeftRightSubscriber1);
        this.nja.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableGroupJoin$LeftRightSubscriber0);
        this.other.subscribe(flowableGroupJoin$LeftRightSubscriber1);
    }
}

