package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableOperator;
import io.reactivex.CompletableSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;

public final class CompletableLift extends Completable {
    final CompletableOperator niP;
    final CompletableSource source;

    public CompletableLift(CompletableSource completableSource0, CompletableOperator completableOperator0) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
        try {
            CompletableObserver completableObserver1 = this.niP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completableObserver0);
            this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completableObserver1);
            return;
        }
        catch(NullPointerException nullPointerException0) {
            throw nullPointerException0;
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            RxJavaPlugins.onError(throwable0);
            return;
        }
    }
}

