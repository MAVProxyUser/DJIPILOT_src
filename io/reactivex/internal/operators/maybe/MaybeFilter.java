package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;

public final class MaybeFilter extends AbstractMaybeWithUpstream {
    static final class FilterMaybeObserver implements MaybeObserver, Disposable {
        final MaybeObserver downstream;
        final Predicate predicate;
        Disposable upstream;

        FilterMaybeObserver(MaybeObserver maybeObserver0, Predicate predicate0) {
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
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
            try {
                boolean z = this.predicate.test(object0);
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                this.downstream.onError(throwable0);
                return;
            }
            if(z) {
                this.downstream.onSuccess(object0);
                return;
            }
            this.downstream.onComplete();
        }
    }

    final Predicate predicate;

    public MaybeFilter(MaybeSource maybeSource0, Predicate predicate0) {
    }

    @Override  // io.reactivex.Maybe
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }
}

