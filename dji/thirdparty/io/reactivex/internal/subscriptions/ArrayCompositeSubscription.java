package dji.thirdparty.io.reactivex.internal.subscriptions;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ArrayCompositeSubscription extends AtomicReferenceArray implements Disposable {
    private static final long serialVersionUID;

    public ArrayCompositeSubscription(int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }

    public Subscription replaceResource(int v, Subscription subscription0) {
    }

    public boolean setResource(int v, Subscription subscription0) {
    }
}

