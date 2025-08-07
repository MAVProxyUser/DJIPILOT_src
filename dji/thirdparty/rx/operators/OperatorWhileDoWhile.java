package dji.thirdparty.rx.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.subscriptions.SerialSubscription;

public final class OperatorWhileDoWhile implements OnSubscribe {
    final class SourceObserver implements Observer {
        final Subscriber actual;
        final SerialSubscription cancel;

        public SourceObserver(OperatorWhileDoWhile operatorWhileDoWhile0, Subscriber subscriber0, SerialSubscription serialSubscription0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {

            class dji.thirdparty.rx.operators.OperatorWhileDoWhile.SourceObserver.1 extends Subscriber {
                dji.thirdparty.rx.operators.OperatorWhileDoWhile.SourceObserver.1(SourceObserver operatorWhileDoWhile$SourceObserver0) {
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onCompleted() {
                    SourceObserver.this.onCompleted();
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onError(Throwable throwable0) {
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onNext(Object object0) {
                }
            }

        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }
    }

    final Func0 postCondition;
    final Func0 preCondition;
    final Observable source;

    public OperatorWhileDoWhile(Observable observable0, Func0 func00, Func0 func01) {
    }

    public void call(Subscriber subscriber0) {

        class dji.thirdparty.rx.operators.OperatorWhileDoWhile.1 extends Subscriber {
            final SourceObserver val$sourceObserver;

            dji.thirdparty.rx.operators.OperatorWhileDoWhile.1(OperatorWhileDoWhile operatorWhileDoWhile0, SourceObserver operatorWhileDoWhile$SourceObserver0) {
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

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
        this.call(((Subscriber)object0));
    }
}

