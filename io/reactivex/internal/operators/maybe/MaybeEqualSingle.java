package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeEqualSingle extends Single {
    static final class EqualCoordinator extends AtomicInteger implements Disposable {
        final SingleObserver downstream;
        final BiPredicate isEqual;
        final EqualObserver observer1;
        final EqualObserver observer2;

        EqualCoordinator(SingleObserver singleObserver0, BiPredicate biPredicate0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1) {
            maybeSource0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.observer1);
            maybeSource1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.observer2);
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EqualObserver maybeEqualSingle$EqualObserver0, Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void done() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    static final class EqualObserver extends AtomicReference implements MaybeObserver {
        final EqualCoordinator parent;
        private static final long serialVersionUID;
        Object value;

        EqualObserver(EqualCoordinator maybeEqualSingle$EqualCoordinator0) {
        }

        public void dispose() {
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
        }
    }

    final BiPredicate isEqual;
    final MaybeSource nkT;
    final MaybeSource nkU;

    public MaybeEqualSingle(MaybeSource maybeSource0, MaybeSource maybeSource1, BiPredicate biPredicate0) {
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
    }
}

