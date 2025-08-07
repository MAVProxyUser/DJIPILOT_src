package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeObserver;
import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiPredicate;
import dji.thirdparty.io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class MaybeEqualSingle extends Single {
    static final class EqualCoordinator extends AtomicInteger implements Disposable {
        final SingleObserver actual;
        final BiPredicate isEqual;
        final EqualObserver observer1;
        final EqualObserver observer2;

        EqualCoordinator(SingleObserver singleObserver0, BiPredicate biPredicate0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        void done() {
        }

        void error(EqualObserver maybeEqualSingle$EqualObserver0, Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(((Disposable)this.observer1.get()));
        }

        void subscribe(MaybeSource maybeSource0, MaybeSource maybeSource1) {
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

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onComplete() {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSubscribe(Disposable disposable0) {
            DisposableHelper.setOnce(this, disposable0);
        }

        @Override  // dji.thirdparty.io.reactivex.MaybeObserver
        public void onSuccess(Object object0) {
        }
    }

    final BiPredicate isEqual;
    final MaybeSource source1;
    final MaybeSource source2;

    public MaybeEqualSingle(MaybeSource maybeSource0, MaybeSource maybeSource1, BiPredicate biPredicate0) {
        this.source1 = maybeSource0;
        this.source2 = maybeSource1;
        this.isEqual = biPredicate0;
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

