package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.fuseable.SimpleQueue;
import dji.thirdparty.io.reactivex.internal.queue.SpscLinkedArrayQueue;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class FlowableGroupJoin extends AbstractFlowableWithUpstream {
    static final class GroupJoinSubscription extends AtomicInteger implements JoinSupport, Subscription {
        static final Integer LEFT_CLOSE;
        static final Integer LEFT_VALUE;
        static final Integer RIGHT_CLOSE;
        static final Integer RIGHT_VALUE;
        final AtomicInteger active;
        final Subscriber actual;
        volatile boolean cancelled;
        final CompositeDisposable disposables;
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

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void cancel() {
            if(this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.cancelAll();
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        void cancelAll() {
            this.disposables.dispose();
        }

        void drain() {
        }

        void errorAll(Subscriber subscriber0) {
        }

        void fail(Throwable throwable0, Subscriber subscriber0, SimpleQueue simpleQueue0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerClose(boolean z, LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerCloseError(Throwable throwable0) {
            if(ExceptionHelper.addThrowable(this.error, throwable0)) {
                this.drain();
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerComplete(LeftRightSubscriber flowableGroupJoin$LeftRightSubscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableGroupJoin$JoinSupport
        public void innerValue(boolean z, Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscription
        public void request(long v) {
        }
    }

    interface JoinSupport {
        void innerClose(boolean arg1, LeftRightEndSubscriber arg2);

        void innerCloseError(Throwable arg1);

        void innerComplete(LeftRightSubscriber arg1);

        void innerError(Throwable arg1);

        void innerValue(boolean arg1, Object arg2);
    }

    static final class LeftRightEndSubscriber extends AtomicReference implements Disposable, Subscriber {
        final int index;
        final boolean isLeft;
        final JoinSupport parent;
        private static final long serialVersionUID;

        LeftRightEndSubscriber(JoinSupport flowableGroupJoin$JoinSupport0, boolean z, int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            this.parent.innerClose(this.isLeft, this);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            if(SubscriptionHelper.cancel(this)) {
                this.parent.innerClose(this.isLeft, this);
            }
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
            if(SubscriptionHelper.setOnce(this, subscription0)) {
                subscription0.request(0x7FFFFFFFFFFFFFFFL);
            }
        }
    }

    static final class LeftRightSubscriber extends AtomicReference implements Disposable, Subscriber {
        final boolean isLeft;
        final JoinSupport parent;
        private static final long serialVersionUID;

        LeftRightSubscriber(JoinSupport flowableGroupJoin$JoinSupport0, boolean z) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
            this.parent.innerError(throwable0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Function leftEnd;
    final Publisher other;
    final BiFunction resultSelector;
    final Function rightEnd;

    public FlowableGroupJoin(Publisher publisher0, Publisher publisher1, Function function0, Function function1, BiFunction biFunction0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Flowable
    public void subscribeActual(Subscriber subscriber0) {
    }
}

