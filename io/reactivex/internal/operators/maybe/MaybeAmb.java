package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

public final class MaybeAmb extends Maybe {
    static final class AmbMaybeObserver extends AtomicBoolean implements MaybeObserver, Disposable {
        final MaybeObserver downstream;
        private static final long serialVersionUID;
        final CompositeDisposable set;

        AmbMaybeObserver(MaybeObserver maybeObserver0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            if(this.compareAndSet(false, true)) {
                this.set.dispose();
                this.downstream.onError(throwable0);
                return;
            }
            RxJavaPlugins.onError(throwable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
            if(this.compareAndSet(false, true)) {
                this.set.dispose();
                this.downstream.onSuccess(object0);
            }
        }
    }

    private final MaybeSource[] sources;
    private final Iterable sourcesIterable;

    public MaybeAmb(MaybeSource[] arr_maybeSource, Iterable iterable0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        int v1;
        MaybeSource[] arr_maybeSource = this.sources;
        if(arr_maybeSource == null) {
            arr_maybeSource = new MaybeSource[8];
            try {
                Iterator iterator0 = this.sourcesIterable.iterator();
                v1 = 0;
                while(true) {
                label_6:
                    if(!iterator0.hasNext()) {
                        goto label_24;
                    }
                    Object object0 = iterator0.next();
                    if(((MaybeSource)object0) == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), maybeObserver0);
                        return;
                    }
                    if(v1 == arr_maybeSource.length) {
                        MaybeSource[] arr_maybeSource1 = new MaybeSource[(v1 >> 2) + v1];
                        System.arraycopy(arr_maybeSource, 0, arr_maybeSource1, 0, v1);
                        arr_maybeSource = arr_maybeSource1;
                    }
                    arr_maybeSource[v1] = (MaybeSource)object0;
                    break;
                }
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                EmptyDisposable.error(throwable0, maybeObserver0);
                return;
            }
            ++v1;
            goto label_6;
        }
        else {
            v1 = arr_maybeSource.length;
        }
    label_24:
        AmbMaybeObserver maybeAmb$AmbMaybeObserver0 = new AmbMaybeObserver(maybeObserver0);
        maybeObserver0.onSubscribe(maybeAmb$AmbMaybeObserver0);
        for(int v = 0; v < v1; ++v) {
            MaybeSource maybeSource0 = arr_maybeSource[v];
            if(maybeAmb$AmbMaybeObserver0.isDisposed()) {
                return;
            }
            if(maybeSource0 == null) {
                maybeAmb$AmbMaybeObserver0.onError(new NullPointerException("One of the MaybeSources is null"));
                return;
            }
            maybeSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(maybeAmb$AmbMaybeObserver0);
        }
        if(v1 == 0) {
            maybeObserver0.onComplete();
        }
    }
}

