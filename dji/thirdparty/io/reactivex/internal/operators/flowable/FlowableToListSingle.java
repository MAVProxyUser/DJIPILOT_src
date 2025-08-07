package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.fuseable.FuseToFlowable;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Collection;
import java.util.concurrent.Callable;

public final class FlowableToListSingle extends Single implements FuseToFlowable {
    static final class ToListSubscriber implements Disposable, Subscriber {
        final SingleObserver actual;
        Subscription s;
        Collection value;

        ToListSubscriber(SingleObserver singleObserver0, Collection collection0) {
            this.actual = singleObserver0;
            this.value = collection0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
            this.value.add(object0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Callable collectionSupplier;
    final Publisher source;

    public FlowableToListSingle(Publisher publisher0) {
    }

    public FlowableToListSingle(Publisher publisher0, Callable callable0) {
    }

    @Override  // dji.thirdparty.io.reactivex.internal.fuseable.FuseToFlowable
    public Flowable fuseToFlowable() {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

