package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

public final class CompletableDoOnEvent extends Completable {
    final class DoOnEvent implements CompletableObserver {
        private final CompletableObserver niH;
        final CompletableDoOnEvent niI;

        DoOnEvent(CompletableDoOnEvent completableDoOnEvent0, CompletableObserver completableObserver0) {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Consumer niG;
    final CompletableSource source;

    public CompletableDoOnEvent(CompletableSource completableSource0, Consumer consumer0) {
        this.source = completableSource0;
        this.niG = consumer0;
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
        DoOnEvent completableDoOnEvent$DoOnEvent0 = new DoOnEvent(this, completableObserver0);
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completableDoOnEvent$DoOnEvent0);
    }
}

