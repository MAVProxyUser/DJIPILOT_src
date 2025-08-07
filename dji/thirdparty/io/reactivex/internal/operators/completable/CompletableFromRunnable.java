package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;

public final class CompletableFromRunnable extends Completable {
    final Runnable runnable;

    public CompletableFromRunnable(Runnable runnable0) {
        this.runnable = runnable0;
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
    }
}

