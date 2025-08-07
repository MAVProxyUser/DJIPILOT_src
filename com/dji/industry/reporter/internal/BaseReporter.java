package com.dji.industry.reporter.internal;

import com.dji.industry.reporter.observer.KeyObserve;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;

public class BaseReporter {
    protected CompositeDisposable cCd;

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
        return KeyObserve.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0);
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void onStart() {
        this.cCd = new CompositeDisposable();
    }

    public void onStop() {
    }
}

