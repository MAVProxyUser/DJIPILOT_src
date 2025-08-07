package io.reactivex.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.QueueDisposable;
import java.util.concurrent.atomic.AtomicReference;

public class TestObserver extends BaseTestConsumer implements CompletableObserver, MaybeObserver, Observer, SingleObserver, Disposable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class EmptyObserver extends Enum implements Observer {
        public static final enum EmptyObserver noK;
        private static final EmptyObserver[] noL;

        static {
            EmptyObserver.noK = new EmptyObserver("INSTANCE", 0);
            EmptyObserver.noL = new EmptyObserver[]{EmptyObserver.noK};
        }

        private EmptyObserver(String s, int v) {
            super(s, v);
        }

        @Override  // io.reactivex.Observer
        public void onComplete() {
        }

        @Override  // io.reactivex.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.Observer
        public void onNext(Object object0) {
        }

        @Override  // io.reactivex.Observer
        public void onSubscribe(Disposable disposable0) {
        }

        public static EmptyObserver valueOf(String s) {
        }

        public static EmptyObserver[] values() {
        }
    }

    private final Observer downstream;
    private QueueDisposable qd;
    private final AtomicReference upstream;

    public TestObserver() {
    }

    public TestObserver(Observer observer0) {
        this.upstream = new AtomicReference();
        this.downstream = observer0;
    }

    final TestObserver Wv(int v) {
    }

    final TestObserver Ww(int v) {
        int v1 = this.establishedFusionMode;
        if(v1 != v) {
            throw this.qd == null ? this.fail("Upstream is not fuseable") : new AssertionError("Fusion mode different. Expected: " + TestObserver.fusionModeToString(v) + ", actual: " + TestObserver.fusionModeToString(v1));
        }
        return this;
    }

    public final TestObserver Wwwwwwwwwww(Consumer consumer0) {
    }

    public static TestObserver Wwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
    }

    public final void cancel() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // io.reactivex.observers.BaseTestConsumer
    public BaseTestConsumer ejL() {
    }

    @Override  // io.reactivex.observers.BaseTestConsumer
    public BaseTestConsumer ejM() {
    }

    public static TestObserver ejS() {
    }

    public final TestObserver ejT() {
    }

    public final TestObserver ejU() {
    }

    final TestObserver ejV() {
    }

    final TestObserver ejW() {
    }

    static String fusionModeToString(int v) {
        switch(v) {
            case 0: {
                return "NONE";
            }
            case 1: {
                return "SYNC";
            }
            case 2: {
                return "ASYNC";
            }
            default: {
                return "Unknown(" + v + ")";
            }
        }
    }

    public final boolean hasSubscription() {
    }

    public final boolean isCancelled() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    @Override  // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver, io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver, io.reactivex.Observer, io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
    }

    @Override  // io.reactivex.Observer
    public void onNext(Object object0) {
    }

    @Override  // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver, io.reactivex.Observer, io.reactivex.SingleObserver
    public void onSubscribe(Disposable disposable0) {
    }

    @Override  // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
    public void onSuccess(Object object0) {
    }
}

