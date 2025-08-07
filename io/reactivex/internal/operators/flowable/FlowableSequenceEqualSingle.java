package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;

public final class FlowableSequenceEqualSingle extends Single implements FuseToFlowable {
    static final class EqualCoordinator extends AtomicInteger implements Disposable, EqualCoordinatorHelper {
        final BiPredicate comparer;
        final SingleObserver downstream;
        final AtomicThrowable error;
        final EqualSubscriber first;
        final EqualSubscriber second;
        private static final long serialVersionUID;
        Object v1;
        Object v2;

        EqualCoordinator(SingleObserver singleObserver0, int v, BiPredicate biPredicate0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, Publisher publisher1) {
        }

        void cancelAndClear() {
        }

        @Override  // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableSequenceEqual$EqualCoordinatorHelper
        public void drain() {
        }

        @Override  // io.reactivex.internal.operators.flowable.FlowableSequenceEqual$EqualCoordinatorHelper
        public void innerError(Throwable throwable0) {
        }

        @Override  // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }
    }

    final BiPredicate comparer;
    final Publisher nkl;
    final Publisher nkm;
    final int prefetch;

    public FlowableSequenceEqualSingle(Publisher publisher0, Publisher publisher1, BiPredicate biPredicate0, int v) {
        this.nkl = publisher0;
        this.nkm = publisher1;
        this.comparer = biPredicate0;
        this.prefetch = v;
    }

    @Override  // io.reactivex.Single
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleObserver singleObserver0) {
        EqualCoordinator flowableSequenceEqualSingle$EqualCoordinator0 = new EqualCoordinator(singleObserver0, this.prefetch, this.comparer);
        singleObserver0.onSubscribe(flowableSequenceEqualSingle$EqualCoordinator0);
        flowableSequenceEqualSingle$EqualCoordinator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nkl, this.nkm);
    }

    @Override  // io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable eiH() {
    }
}

