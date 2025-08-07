package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class CompletableMergeIterable extends Completable {
    static final class MergeCompletableObserver extends AtomicBoolean implements CompletableObserver {
        final CompletableObserver downstream;
        private static final long serialVersionUID;
        final CompositeDisposable set;
        final AtomicInteger wip;

        MergeCompletableObserver(CompletableObserver completableObserver0, CompositeDisposable compositeDisposable0, AtomicInteger atomicInteger0) {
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

    final Iterable sources;

    public CompletableMergeIterable(Iterable iterable0) {
    }

    @Override  // io.reactivex.Completable
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableObserver completableObserver0) {
        CompletableSource completableSource0;
        Iterator iterator0;
        CompositeDisposable compositeDisposable0 = new CompositeDisposable();
        completableObserver0.onSubscribe(compositeDisposable0);
        try {
            iterator0 = (Iterator)ObjectHelper.requireNonNull(this.sources.iterator(), "The source iterator returned is null");
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            completableObserver0.onError(throwable0);
            return;
        }
        AtomicInteger atomicInteger0 = new AtomicInteger(1);
        MergeCompletableObserver completableMergeIterable$MergeCompletableObserver0 = new MergeCompletableObserver(completableObserver0, compositeDisposable0, atomicInteger0);
        while(true) {
            if(compositeDisposable0.isDisposed()) {
                return;
            }
            try {
                boolean z = iterator0.hasNext();
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                compositeDisposable0.dispose();
                completableMergeIterable$MergeCompletableObserver0.onError(throwable1);
                return;
            }
            if(!z) {
                completableMergeIterable$MergeCompletableObserver0.onComplete();
                return;
            }
            if(compositeDisposable0.isDisposed()) {
                return;
            }
            try {
                Object object0 = iterator0.next();
                completableSource0 = (CompletableSource)ObjectHelper.requireNonNull(object0, "The iterator returned a null CompletableSource");
            }
            catch(Throwable throwable2) {
                Exceptions.throwIfFatal(throwable2);
                compositeDisposable0.dispose();
                completableMergeIterable$MergeCompletableObserver0.onError(throwable2);
                return;
            }
            if(compositeDisposable0.isDisposed()) {
                return;
            }
            atomicInteger0.getAndIncrement();
            completableSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completableMergeIterable$MergeCompletableObserver0);
        }
    }
}

