package dji.thirdparty.io.reactivex.internal.operators.completable;

import dji.thirdparty.io.reactivex.Completable;
import dji.thirdparty.io.reactivex.CompletableObserver;
import dji.thirdparty.io.reactivex.CompletableSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.internal.disposables.SequentialDisposable;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableConcatIterable extends Completable {
    static final class ConcatInnerObserver extends AtomicInteger implements CompletableObserver {
        final CompletableObserver actual;
        final SequentialDisposable sd;
        private static final long serialVersionUID;
        final Iterator sources;

        ConcatInnerObserver(CompletableObserver completableObserver0, Iterator iterator0) {
        }

        void next() {
            CompletableSource completableSource0;
            if(this.sd.isDisposed()) {
                return;
            }
            if(this.getAndIncrement() != 0) {
                return;
            }
            Iterator iterator0 = this.sources;
            do {
                if(this.sd.isDisposed()) {
                    return;
                }
                try {
                    boolean z = iterator0.hasNext();
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    this.actual.onError(throwable0);
                    return;
                }
                if(!z) {
                    this.actual.onComplete();
                    return;
                }
                try {
                    Object object0 = iterator0.next();
                    completableSource0 = (CompletableSource)ObjectHelper.requireNonNull(object0, "The CompletableSource returned is null");
                }
                catch(Throwable throwable1) {
                    Exceptions.throwIfFatal(throwable1);
                    this.actual.onError(throwable1);
                    return;
                }
                completableSource0.subscribe(this);
            }
            while(this.decrementAndGet() != 0);
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onComplete() {
            this.next();
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable0) {
        }
    }

    final Iterable sources;

    public CompletableConcatIterable(Iterable iterable0) {
        this.sources = iterable0;
    }

    @Override  // dji.thirdparty.io.reactivex.Completable
    public void subscribeActual(CompletableObserver completableObserver0) {
    }
}

