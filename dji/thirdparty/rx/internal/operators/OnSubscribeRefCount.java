package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.observables.ConnectableObservable;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public final class OnSubscribeRefCount implements OnSubscribe {
    volatile CompositeSubscription baseSubscription;
    final ReentrantLock lock;
    private final ConnectableObservable source;
    final AtomicInteger subscriptionCount;

    public OnSubscribeRefCount(ConnectableObservable connectableObservable0) {
    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }

    private Subscription disconnect(CompositeSubscription compositeSubscription0) {

        class dji.thirdparty.rx.internal.operators.OnSubscribeRefCount.3 implements Action0 {
            final CompositeSubscription val$current;

            dji.thirdparty.rx.internal.operators.OnSubscribeRefCount.3(OnSubscribeRefCount onSubscribeRefCount0, CompositeSubscription compositeSubscription0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
            }
        }

    }

    void doSubscribe(Subscriber subscriber0, CompositeSubscription compositeSubscription0) {

        class dji.thirdparty.rx.internal.operators.OnSubscribeRefCount.2 extends Subscriber {
            final CompositeSubscription val$currentBase;
            final Subscriber val$subscriber;

            dji.thirdparty.rx.internal.operators.OnSubscribeRefCount.2(OnSubscribeRefCount onSubscribeRefCount0, Subscriber subscriber0, Subscriber subscriber1, CompositeSubscription compositeSubscription0) {
            }

            void cleanup() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        }

    }

    private Action1 onSubscribe(Subscriber subscriber0, AtomicBoolean atomicBoolean0) {

        class dji.thirdparty.rx.internal.operators.OnSubscribeRefCount.1 implements Action1 {
            final Subscriber val$subscriber;
            final AtomicBoolean val$writeLocked;

            dji.thirdparty.rx.internal.operators.OnSubscribeRefCount.1(Subscriber subscriber0, AtomicBoolean atomicBoolean0) {
                OnSubscribeRefCount.this = onSubscribeRefCount0;
                this.val$subscriber = subscriber0;
                this.val$writeLocked = atomicBoolean0;
                super();
            }

            public void call(Subscription subscription0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Subscription)object0));
            }
        }

    }
}

