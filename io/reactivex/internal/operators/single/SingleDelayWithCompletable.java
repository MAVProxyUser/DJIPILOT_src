package io.reactivex.internal.operators.single;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleDelayWithCompletable extends Single {
    static final class OtherObserver extends AtomicReference implements CompletableObserver, Disposable {
        final SingleObserver downstream;
        private static final long serialVersionUID;
        final SingleSource source;

        OtherObserver(SingleObserver singleObserver0, SingleSource singleSource0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.setOnce(this, disposable0)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    final CompletableSource other;
    final SingleSource source;

    public SingleDelayWithCompletable(SingleSource singleSource0, CompletableSource completableSource0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

