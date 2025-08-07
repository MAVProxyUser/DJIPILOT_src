package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;

public final class MaybeOnErrorComplete extends AbstractMaybeWithUpstream {
    static final class OnErrorCompleteMaybeObserver implements MaybeObserver, Disposable {
        final MaybeObserver downstream;
        final Predicate predicate;
        Disposable upstream;

        OnErrorCompleteMaybeObserver(MaybeObserver maybeObserver0, Predicate predicate0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.dispose();
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
            try {
                boolean z = this.predicate.test(throwable0);
            }
            catch(Throwable throwable1) {
                Exceptions.throwIfFatal(throwable1);
                CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
                this.downstream.onError(compositeException0);
                return;
            }
            if(z) {
                this.downstream.onComplete();
                return;
            }
            this.downstream.onError(throwable0);
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final Predicate predicate;

    public MaybeOnErrorComplete(MaybeSource maybeSource0, Predicate predicate0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
        this.source.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnErrorCompleteMaybeObserver(maybeObserver0, this.predicate));
    }
}

