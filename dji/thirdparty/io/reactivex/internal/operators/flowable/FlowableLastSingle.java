package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.internal.subscriptions.SubscriptionHelper;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.NoSuchElementException;

public final class FlowableLastSingle extends Single {
    static final class LastSubscriber implements Disposable, Subscriber {
        final SingleObserver actual;
        final Object defaultItem;
        Object item;
        Subscription s;

        LastSubscriber(SingleObserver singleObserver0, Object object0) {
            this.actual = singleObserver0;
            this.defaultItem = object0;
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override  // dji.thirdparty.io.reactivex.disposables.Disposable
        public boolean isDisposed() {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onComplete() {
            this.s = SubscriptionHelper.CANCELLED;
            Object object0 = this.item;
            if(object0 != null) {
                this.item = null;
                this.actual.onSuccess(object0);
                return;
            }
            Object object1 = this.defaultItem;
            if(object1 != null) {
                this.actual.onSuccess(object1);
                return;
            }
            NoSuchElementException noSuchElementException0 = new NoSuchElementException();
            this.actual.onError(noSuchElementException0);
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription0) {
        }
    }

    final Object defaultItem;
    final Publisher source;

    public FlowableLastSingle(Publisher publisher0, Object object0) {
    }

    @Override  // dji.thirdparty.io.reactivex.Single
    public void subscribeActual(SingleObserver singleObserver0) {
    }
}

