package io.reactivex.disposables;

import org.reactivestreams.Subscription;

final class SubscriptionDisposable extends ReferenceDisposable {
    private static final long serialVersionUID;

    SubscriptionDisposable(Subscription subscription0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscription subscription0) {
        subscription0.cancel();
    }

    @Override  // io.reactivex.disposables.ReferenceDisposable
    protected void onDisposed(Object object0) {
    }
}

