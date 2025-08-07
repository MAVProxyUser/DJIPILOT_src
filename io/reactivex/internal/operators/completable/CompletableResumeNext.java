package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

public final class CompletableResumeNext extends Completable {
    static final class ResumeNextObserver extends AtomicReference implements CompletableObserver, Disposable {
        final CompletableObserver downstream;
        final Function errorMapper;
        boolean once;
        private static final long serialVersionUID;

        ResumeNextObserver(CompletableObserver completableObserver0, Function function0) {
            this.downstream = completableObserver0;
            this.errorMapper = function0;
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.CompletableObserver
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override  // io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
            CompletableSource completableSource0;
            if(this.once) {
                this.downstream.onError(throwable0);
                return;
            }
            this.once = true;
            try {
                completableSource0 = (CompletableSource)ObjectHelper.requireNonNull(this.errorMapper.apply(throwable0), "The errorMapper returned a null CompletableSource");
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
                this.downstream.onError(compositeException0);
                return;
            }
            completableSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }

        @Override  // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Function errorMapper;
    final CompletableSource source;

    public CompletableResumeNext(CompletableSource completableSource0, Function function0) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
    }
}

