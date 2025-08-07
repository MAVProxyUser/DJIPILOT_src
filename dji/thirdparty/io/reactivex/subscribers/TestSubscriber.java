package dji.thirdparty.io.reactivex.subscribers;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.fuseable.QueueSubscription;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import dji.thirdparty.io.reactivex.observers.BaseTestConsumer;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public class TestSubscriber extends BaseTestConsumer implements Disposable, Subscriber, Subscription {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class EmptySubscriber extends Enum implements Subscriber {
        private static final EmptySubscriber[] $VALUES;
        public static final enum EmptySubscriber INSTANCE;

        static {
            EmptySubscriber.INSTANCE = new EmptySubscriber("INSTANCE", 0);
            EmptySubscriber.$VALUES = new EmptySubscriber[]{EmptySubscriber.INSTANCE};
        }

        private EmptySubscriber(String s, int v) {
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
        }

        public static EmptySubscriber valueOf(String s) {
        }

        public static EmptySubscriber[] values() {
        }
    }

    private final Subscriber actual;
    private volatile boolean cancelled;
    private final AtomicLong missedRequested;
    private QueueSubscription qs;
    private final AtomicReference subscription;

    public TestSubscriber() {
    }

    public TestSubscriber(long v) {
    }

    public TestSubscriber(Subscriber subscriber0) {
    }

    public TestSubscriber(Subscriber subscriber0, long v) {
        this.actual = subscriber0;
        this.subscription = new AtomicReference();
        this.missedRequested = new AtomicLong(v);
    }

    final TestSubscriber assertFuseable() {
    }

    final TestSubscriber assertFusionMode(int v) {
    }

    final TestSubscriber assertNotFuseable() {
    }

    @Override  // dji.thirdparty.io.reactivex.observers.BaseTestConsumer
    public BaseTestConsumer assertNotSubscribed() {
    }

    public final TestSubscriber assertNotSubscribed() {
    }

    public final TestSubscriber assertOf(Consumer consumer0) {
        try {
            consumer0.accept(this);
            return this;
        }
        catch(Throwable throwable0) {
            throw ExceptionHelper.wrapOrThrow(throwable0);
        }
    }

    @Override  // dji.thirdparty.io.reactivex.observers.BaseTestConsumer
    public BaseTestConsumer assertSubscribed() {
    }

    public final TestSubscriber assertSubscribed() {
        if(this.subscription.get() != null) {
            return this;
        }
        throw this.fail("Not subscribed!");
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public final void cancel() {
    }

    public static TestSubscriber create() {
    }

    public static TestSubscriber create(long v) {
    }

    public static TestSubscriber create(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    static String fusionModeToString(int v) {
    }

    public final boolean hasSubscription() {
    }

    public final boolean isCancelled() {
        return this.cancelled;
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.cancelled;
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

    protected void onStart() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription0) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscription
    public final void request(long v) {
        SubscriptionHelper.deferredRequest(this.subscription, this.missedRequested, v);
    }

    final TestSubscriber setInitialFusionMode(int v) {
    }
}

