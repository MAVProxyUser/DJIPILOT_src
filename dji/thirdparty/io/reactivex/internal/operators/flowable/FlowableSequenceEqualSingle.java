package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.BiPredicate;
import dji.thirdparty.io.reactivex.internal.fuseable.FuseToFlowable;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.io.reactivex.internal.util.AtomicThrowable;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;

public final class FlowableSequenceEqualSingle extends Single implements FuseToFlowable {
    static final class EqualCoordinator extends AtomicInteger implements Disposable, EqualCoordinatorHelper {
        final SingleObserver actual;
        final BiPredicate comparer;
        final AtomicThrowable error;
        final EqualSubscriber first;
        final EqualSubscriber second;
        private static final long serialVersionUID;
        Object v1;
        Object v2;

        EqualCoordinator(SingleObserver singleObserver0, int v, BiPredicate biPredicate0) {
        }

        void cancelAndClear() {
            this.first.cancel();
            this.first.clear();
            this.second.cancel();
            this.second.clear();
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableSequenceEqual$EqualCoordinatorHelper
        public void drain() {
        }

        @Override  // dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableSequenceEqual$EqualCoordinatorHelper
        public void innerError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return SubscriptionHelper.isCancelled(((Subscription)this.first.get()));
        }

        void subscribe(Publisher publisher0, Publisher publisher1) {
        }
    }

    final BiPredicate comparer;
    final Publisher first;
    final int prefetch;
    final Publisher second;

    public FlowableSequenceEqualSingle(Publisher publisher0, Publisher publisher1, BiPredicate biPredicate0, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable fuseToFlowable() {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

