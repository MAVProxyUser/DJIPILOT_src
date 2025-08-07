package com.dji.industry.pilot.proxy.rx.transform;

import dji.thirdparty.rx.Subscription;
import io.reactivex.disposables.Disposable;

public class DisposableToThirdPartySubscription implements Subscription {
    private final Disposable csu;

    public DisposableToThirdPartySubscription(Disposable disposable0) {
    }

    @Override  // dji.thirdparty.rx.Subscription
    public boolean isUnsubscribed() {
        return this.csu.isDisposed();
    }

    @Override  // dji.thirdparty.rx.Subscription
    public void unsubscribe() {
        this.csu.dispose();
    }
}

