package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.observables.ConnectableObservable;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public final class OperatorMulticast extends ConnectableObservable {
    final AtomicReference connectedSubject;
    final Object guard;
    Subscription guardedSubscription;
    final Observable source;
    final Func0 subjectFactory;
    Subscriber subscription;
    final List waitingForConnect;

    public OperatorMulticast(Observable observable0, Func0 func00) {
    }

    private OperatorMulticast(Object object0, AtomicReference atomicReference0, List list0, Observable observable0, Func0 func00) {

        class dji.thirdparty.rx.internal.operators.OperatorMulticast.1 implements OnSubscribe {
            final AtomicReference val$connectedSubject;
            final Object val$guard;
            final List val$waitingForConnect;

            dji.thirdparty.rx.internal.operators.OperatorMulticast.1(Object object0, AtomicReference atomicReference0, List list0) {
            }

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.observables.ConnectableObservable
    public void connect(Action1 action10) {

        class dji.thirdparty.rx.internal.operators.OperatorMulticast.3 extends Subscriber {
            final Subscriber val$s;

            dji.thirdparty.rx.internal.operators.OperatorMulticast.3(OperatorMulticast operatorMulticast0, Subscriber subscriber0, Subscriber subscriber1) {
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


        class dji.thirdparty.rx.internal.operators.OperatorMulticast.2 implements Action0 {
            final AtomicReference val$gs;

            dji.thirdparty.rx.internal.operators.OperatorMulticast.2(OperatorMulticast operatorMulticast0, AtomicReference atomicReference0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
                Object object0 = OperatorMulticast.this.guard;
                synchronized(object0) {
                    if(OperatorMulticast.this.guardedSubscription == this.val$gs.get()) {
                        Subscriber subscriber0 = OperatorMulticast.this.subscription;
                        OperatorMulticast.this.subscription = null;
                        OperatorMulticast.this.guardedSubscription = null;
                        OperatorMulticast.this.connectedSubject.set(null);
                        if(subscriber0 != null) {
                            subscriber0.unsubscribe();
                        }
                        return;
                    }
                    return;
                }
            }
        }

    }
}

