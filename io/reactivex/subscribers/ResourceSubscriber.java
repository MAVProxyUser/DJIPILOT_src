package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

public abstract class ResourceSubscriber implements FlowableSubscriber, Disposable {
    private final AtomicLong missedRequested;
    private final ListCompositeDisposable noJ;
    private final AtomicReference upstream;

    public final void Wwwwwwwwwwwwwwww(Disposable disposable0) {
        ObjectHelper.requireNonNull(disposable0, "resource is null");
        this.noJ.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    @Override  // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
    }

    protected void onStart() {
        this.request(0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // io.reactivex.FlowableSubscriber
    public final void onSubscribe(Subscription subscription0) {
        Class class0 = this.getClass();
        if(EndConsumerHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.upstream, subscription0, class0)) {
            long v = this.missedRequested.getAndSet(0L);
            if(v != 0L) {
                subscription0.request(v);
            }
            this.onStart();
        }
    }

    protected final void request(long v) {
    }
}

