package dji.thirdparty.io.reactivex.disposables;

import dji.thirdparty.org.reactivestreams.Subscription;

final class SubscriptionDisposable extends ReferenceDisposable {
    private static final long serialVersionUID;

    SubscriptionDisposable(Subscription subscription0) {
        super(subscription0);
    }

    protected void onDisposed(Subscription subscription0) {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.ReferenceDisposable
    protected void onDisposed(Object object0) {
    }
}

