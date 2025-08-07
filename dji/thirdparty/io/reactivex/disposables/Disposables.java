package dji.thirdparty.io.reactivex.disposables;

import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.Future;

public final class Disposables {
    public static Disposable disposed() {
    }

    public static Disposable empty() {
    }

    public static Disposable fromAction(Action action0) {
    }

    public static Disposable fromFuture(Future future0) {
    }

    public static Disposable fromFuture(Future future0, boolean z) {
    }

    public static Disposable fromRunnable(Runnable runnable0) {
        ObjectHelper.requireNonNull(runnable0, "run is null");
        return new RunnableDisposable(runnable0);
    }

    public static Disposable fromSubscription(Subscription subscription0) {
    }
}

