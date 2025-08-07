package io.reactivex.internal.subscriptions;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Subscription;

public final class ArrayCompositeSubscription extends AtomicReferenceArray implements Disposable {
    private static final long serialVersionUID;

    public ArrayCompositeSubscription(int v) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public Subscription replaceResource(int v, Subscription subscription0) {
    }

    public boolean setResource(int v, Subscription subscription0) {
    }
}

