package com.dji.industry.pilot.common;

import io.reactivex.SingleObserver;

public abstract class BaseSingleObserver implements SingleObserver {
    @Override  // io.reactivex.SingleObserver
    public void onError(Throwable throwable0) {
    }
}

