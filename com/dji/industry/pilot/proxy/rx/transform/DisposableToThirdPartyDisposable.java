package com.dji.industry.pilot.proxy.rx.transform;

import dji.thirdparty.io.reactivex.disposables.Disposable;

public class DisposableToThirdPartyDisposable implements Disposable {
    private final io.reactivex.disposables.Disposable csu;

    public DisposableToThirdPartyDisposable(io.reactivex.disposables.Disposable disposable0) {
        this.csu = disposable0;
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.csu.isDisposed();
    }
}

