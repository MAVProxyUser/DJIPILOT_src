package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import java.util.concurrent.Callable;

public final class CompletableDefer extends Completable {
    final Callable completableSupplier;

    public CompletableDefer(Callable callable0) {
        this.completableSupplier = callable0;
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

