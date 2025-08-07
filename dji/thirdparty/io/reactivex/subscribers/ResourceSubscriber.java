package dji.thirdparty.io.reactivex.subscribers;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.ListCompositeDisposable;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public abstract class ResourceSubscriber implements Disposable, Subscriber {
    private final AtomicLong missedRequested;
    private final ListCompositeDisposable resources;
    private final AtomicReference s;

    public final void add(Disposable disposable0) {
        ObjectHelper.requireNonNull(disposable0, "resource is null");
        this.resources.add(disposable0);
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    protected void onStart() {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription0) {
    }

    protected final void request(long v) {
        SubscriptionHelper.deferredRequest(this.s, this.missedRequested, v);
    }
}

