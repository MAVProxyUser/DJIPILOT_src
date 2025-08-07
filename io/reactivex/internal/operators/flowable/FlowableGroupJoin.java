package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.processors.UnicastProcessor;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableGroupJoin extends AbstractFlowableWithUpstream {
    static final class GroupJoinSubscription extends AtomicInteger implements JoinSupport, Subscription {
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

        GroupJoinSubscription(Subscriber subscriber0, Function function0, Function function1, BiFunction biFunction0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
            Throwable throwable0 = ExceptionHelper.terminate(this.error);
            for(Object object0: this.lefts.values()) {
                ((UnicastProcessor)object0).onError(throwable0);
            }
            this.lefts.clear();
            this.rights.clear();
            subscriber0.onError(throwable0);
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftRightSubscriber flowableGroupJoin$LeftRightSubscriber0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Subscriber subscriber0, SimpleQueue simpleQueue0) {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber0) {
            synchronized(this) {
                this.queue.offer((z ? GroupJoinSubscription.LEFT_CLOSE : GroupJoinSubscription.RIGHT_CLOSE), flowableGroupJoin$LeftRightEndSubscriber0);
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
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerValue(boolean z, Object object0) {
            synchronized(this) {
                this.queue.offer((z ? GroupJoinSubscription.LEFT_VALUE : GroupJoinSubscription.RIGHT_VALUE), object0);
            }
            this.drain();
        }

        @Override  // org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    interface JoinSupport {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftRightSubscriber arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, LeftRightEndSubscriber arg2);

        void innerCloseError(Throwable arg1);

        void innerError(Throwable arg1);

        void innerValue(boolean arg1, Object arg2);
    }

    static final class LeftRightEndSubscriber extends AtomicReference implements FlowableSubscriber, Disposable {
        final int index;
        final boolean isLeft;
        final JoinSupport parent;
        private static final long serialVersionUID;

        LeftRightEndSubscriber(JoinSupport flowableGroupJoin$JoinSupport0, boolean z, int v) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.get() == SubscriptionHelper.CANCELLED;
        }

        @Override  // org.reactivestreams.Subscriber
        public void onComplete() {
            this.parent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.isLeft, this);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.parent.innerCloseError(throwable0);
        }

        @Override  // org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.FlowableSubscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    static final class LeftRightSubscriber extends AtomicReference implements FlowableSubscriber, Disposable {
        final boolean isLeft;
        final JoinSupport parent;
        private static final long serialVersionUID;

        LeftRightSubscriber(JoinSupport flowableGroupJoin$JoinSupport0, boolean z) {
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

    final Function leftEnd;
    final Publisher other;
    final BiFunction resultSelector;
    final Function rightEnd;

    public FlowableGroupJoin(Flowable flowable0, Publisher publisher0, Function function0, Function function1, BiFunction biFunction0) {
    }

    @Override  // io.reactivex.Flowable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }
}

