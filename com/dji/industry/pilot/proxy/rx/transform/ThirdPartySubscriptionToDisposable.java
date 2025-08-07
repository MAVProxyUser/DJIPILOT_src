package com.dji.industry.pilot.proxy.rx.transform;

import dji.thirdparty.rx.Subscription;
import io.reactivex.disposables.Disposable;

public class ThirdPartySubscriptionToDisposable implements Disposable {
    private Subscription eTF;

    public ThirdPartySubscriptionToDisposable(Subscription subscription0) {
    }

    @Override  // io.reactivex.disposables.Disposable
    public void dispose() {
        this.eTF.unsubscribe();
    }

    @Override  // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
    }
}

