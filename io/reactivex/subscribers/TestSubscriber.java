package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.observers.BaseTestConsumer;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public class TestSubscriber extends BaseTestConsumer implements FlowableSubscriber, Disposable, Subscription {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class EmptySubscriber extends Enum implements FlowableSubscriber {
        public static final enum EmptySubscriber nqh;
        private static final EmptySubscriber[] nqi;

        static {
        }

        private EmptySubscriber(String s, int v) {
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

        public static EmptySubscriber valueOf(String s) {
            return (EmptySubscriber)Enum.valueOf(EmptySubscriber.class, s);
        }

        public static EmptySubscriber[] values() {
        }
    }

    private volatile boolean cancelled;
    private final Subscriber downstream;
    private final AtomicLong missedRequested;
    private QueueSubscription qs;
    private final AtomicReference upstream;

    public TestSubscriber() {
    }

    public TestSubscriber(long v) {
    }

    public TestSubscriber(Subscriber subscriber0) {
    }

    public TestSubscriber(Subscriber subscriber0, long v) {
    }

    final TestSubscriber WG(int v) {
    }

    final TestSubscriber WH(int v) {
    }

    public final TestSubscriber Wwwww(Consumer consumer0) {
    }

    public static TestSubscriber Wwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    public static TestSubscriber aQ(long v) {
    }

    public final TestSubscriber aR(long v) {
    }

    @Override  // org.reactivestreams.Subscription
    public final void cancel() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.cancel();
    }

    @Override  // io.reactivex.observers.BaseTestConsumer
    public BaseTestConsumer ejL() {
    }

    @Override  // io.reactivex.observers.BaseTestConsumer
    public BaseTestConsumer ejM() {
    }

    public static TestSubscriber ela() {
    }

    public final TestSubscriber elb() {
    }

    public final TestSubscriber elc() {
        if(this.upstream.get() == null) {
            if(this.errors.isEmpty()) {
                return this;
            }
            throw this.fail("Not subscribed but errors found");
        }
        throw this.fail("Subscribed!");
    }

    final TestSubscriber eld() {
    }

    final TestSubscriber ele() {
    }

    static String fusionModeToString(int v) {
    }

    public final boolean hasSubscription() {
    }

    public final boolean isCancelled() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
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

    protected void onStart() {
    }

    @Override  // io.reactivex.FlowableSubscriber
    public void onSubscribe(Subscription subscription0) {
    }

    @Override  // org.reactivestreams.Subscription
    public final void request(long v) {
        SubscriptionHelper.deferredRequest(this.upstream, this.missedRequested, v);
    }
}

