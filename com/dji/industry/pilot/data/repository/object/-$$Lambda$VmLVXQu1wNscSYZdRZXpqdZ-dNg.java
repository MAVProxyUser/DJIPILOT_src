package com.dji.industry.pilot.data.repository.object;

import io.reactivex.ObservableEmitter;
import io.reactivex.functions.Consumer;

public final class -..Lambda.VmLVXQu1wNscSYZdRZXpqdZ-dNg implements Consumer {
    private final ObservableEmitter f$0;

    public -..Lambda.VmLVXQu1wNscSYZdRZXpqdZ-dNg(ObservableEmitter observableEmitter0) {
        this.f$0 = observableEmitter0;
    }

    @Override  // io.reactivex.functions.Consumer
    public final void accept(Object object0) {
        this.f$0.onError(((Throwable)object0));
    }
}

