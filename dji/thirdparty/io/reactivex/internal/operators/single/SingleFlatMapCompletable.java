package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class SingleFlatMapCompletable extends Completable {
    static final class FlatMapCompletableObserver extends AtomicReference implements CompletableObserver, SingleObserver, Disposable {
        final CompletableObserver actual;
        final Function mapper;
        private static final long serialVersionUID;

        FlatMapCompletableObserver(CompletableObserver completableObserver0, Function function0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver, dji.thirdparty.io.reactivex.SingleObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver, dji.thirdparty.io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
            CompletableSource completableSource0;
            try {
                completableSource0 = (CompletableSource)ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper returned a null CompletableSource");
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.onError(throwable0);
                return;
            }
            completableSource0.subscribe(this);
        }
    }

    final Function mapper;
    final SingleSource source;

    public SingleFlatMapCompletable(SingleSource singleSource0, Function function0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
        FlatMapCompletableObserver singleFlatMapCompletable$FlatMapCompletableObserver0 = new FlatMapCompletableObserver(completableObserver0, this.mapper);
        completableObserver0.onSubscribe(singleFlatMapCompletable$FlatMapCompletableObserver0);
        this.source.subscribe(singleFlatMapCompletable$FlatMapCompletableObserver0);
    }
}

