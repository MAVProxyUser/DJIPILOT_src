package dji.thirdparty.io.reactivex.observers;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.QueueDisposable;
import java.util.concurrent.atomic.AtomicReference;

public class TestObserver extends BaseTestConsumer implements CompletableObserver, MaybeObserver, Observer, SingleObserver, Disposable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class EmptyObserver extends Enum implements Observer {
        private static final EmptyObserver[] $VALUES;
        public static final enum EmptyObserver INSTANCE;

        static {
        }

        private EmptyObserver(String s, int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        public static EmptyObserver valueOf(String s) {
        }

        public static EmptyObserver[] values() {
        }
    }

    private final Observer actual;
    private QueueDisposable qs;
    private final AtomicReference subscription;

    public TestObserver() {
    }

    public TestObserver(Observer observer0) {
    }

    final TestObserver assertFuseable() {
    }

    final TestObserver assertFusionMode(int v) {
        int v1 = this.establishedFusionMode;
        if(v1 != v) {
            throw this.qs == null ? this.fail("Upstream is not fuseable") : new AssertionError("Fusion mode different. Expected: " + TestObserver.fusionModeToString(v) + ", actual: " + TestObserver.fusionModeToString(v1));
        }
        return this;
    }

    final TestObserver assertNotFuseable() {
    }

    @Override  // dji.thirdparty.io.reactivex.observers.BaseTestConsumer
    public BaseTestConsumer assertNotSubscribed() {
    }

    public final TestObserver assertNotSubscribed() {
    }

    public final TestObserver assertOf(Consumer consumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.observers.BaseTestConsumer
    public BaseTestConsumer assertSubscribed() {
    }

    public final TestObserver assertSubscribed() {
    }

    public final void cancel() {
        this.dispose();
    }

    public static TestObserver create() {
    }

    public static TestObserver create(Observer observer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    static String fusionModeToString(int v) {
    }

    public final boolean hasSubscription() {
    }

    public final boolean isCancelled() {
        return this.isDisposed();
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver, dji.thirdparty.io.reactivex.MaybeObserver, dji.thirdparty.io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver, dji.thirdparty.io.reactivex.MaybeObserver, dji.thirdparty.io.reactivex.Observer, dji.thirdparty.io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
        if(!this.checkSubscriptionOnce) {
            this.checkSubscriptionOnce = true;
            if(this.subscription.get() == null) {
                this.errors.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.lastThread = Thread.currentThread();
            if(throwable0 == null) {
                this.errors.add(new NullPointerException("onError received a null Throwable"));
            }
            else {
                this.errors.add(throwable0);
            }
            this.actual.onError(throwable0);
            this.subscription.lazySet(DisposableHelper.DISPOSED);
        }
        catch(Throwable throwable1) {
            this.done.countDown();
            throw throwable1;
        }
        this.done.countDown();
    }

    @Override  // dji.thirdparty.io.reactivex.Observer
    public void onNext(Object object0) {
        if(!this.checkSubscriptionOnce) {
            this.checkSubscriptionOnce = true;
            if(this.subscription.get() == null) {
                this.errors.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.lastThread = Thread.currentThread();
        if(this.establishedFusionMode == 2) {
            try {
                while(true) {
                    Object object1 = this.qs.poll();
                    if(object1 == null) {
                        return;
                    }
                    this.values.add(object1);
                }
            }
            catch(Throwable throwable0) {
                this.errors.add(throwable0);
            }
            return;
        }
        this.values.add(object0);
        if(object0 == null) {
            this.errors.add(new NullPointerException("onNext received a null Subscription"));
        }
        this.actual.onNext(object0);
    }

    @Override  // dji.thirdparty.io.reactivex.CompletableObserver, dji.thirdparty.io.reactivex.MaybeObserver, dji.thirdparty.io.reactivex.Observer, dji.thirdparty.io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.MaybeObserver, dji.thirdparty.io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
        this.onNext(object0);
        this.onComplete();
    }

    final TestObserver setInitialFusionMode(int v) {
    }
}

