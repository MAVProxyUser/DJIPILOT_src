package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.observers.ResumeSingleObserver;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleDelayWithCompletable extends Single {
    static final class OtherObserver extends AtomicReference implements CompletableObserver, Disposable {
        final SingleObserver actual;
        private static final long serialVersionUID;
        final SingleSource source;

        OtherObserver(SingleObserver singleObserver0, SingleSource singleSource0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onComplete() {
            ResumeSingleObserver resumeSingleObserver0 = new ResumeSingleObserver(this, this.actual);
            this.source.subscribe(resumeSingleObserver0);
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
            this.actual.onError(throwable0);
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
            if(DisposableHelper.setOnce(this, disposable0)) {
                this.actual.onSubscribe(this);
            }
        }
    }

    final CompletableSource other;
    final SingleSource source;

    public SingleDelayWithCompletable(SingleSource singleSource0, CompletableSource completableSource0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

