package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;

public final class CompletableDoOnEvent extends Completable {
    final Consumer onEvent;
    final CompletableSource source;

    public CompletableDoOnEvent(CompletableSource completableSource0, Consumer consumer0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
        dji.thirdparty.io.reactivex.internal.operators.completable.CompletableDoOnEvent.1 completableDoOnEvent$10 = new CompletableObserver(completableObserver0) {
            final CompletableObserver val$s;

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
                this.val$s.onSubscribe(disposable0);
            }
        };
        this.source.subscribe(completableDoOnEvent$10);
    }
}

