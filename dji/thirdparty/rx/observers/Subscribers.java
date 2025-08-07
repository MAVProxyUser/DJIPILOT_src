package dji.thirdparty.rx.observers;

import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;

public final class Subscribers {
    public static Subscriber create(Action1 action10) {

        final class dji.thirdparty.rx.observers.Subscribers.2 extends Subscriber {
            final Action1 val$onNext;

            dji.thirdparty.rx.observers.Subscribers.2(Action1 action10) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onNext(Object object0) {
            }
        }

    }

    public static Subscriber create(Action1 action10, Action1 action11) {
        if(action10 != null) {
            if(action11 != null) {
                return new Subscriber(action11, action10) {
                    final Action1 val$onError;
                    final Action1 val$onNext;

                    @Override  // dji.thirdparty.rx.Observer
                    public final void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public final void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public final void onNext(Object object0) {
                    }
                };
            }
            throw new IllegalArgumentException("onError can not be null");
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    public static Subscriber create(Action1 action10, Action1 action11, Action0 action00) {

        final class dji.thirdparty.rx.observers.Subscribers.4 extends Subscriber {
            final Action0 val$onComplete;
            final Action1 val$onError;
            final Action1 val$onNext;

            dji.thirdparty.rx.observers.Subscribers.4(Action0 action00, Action1 action10, Action1 action11) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onNext(Object object0) {
            }
        }

    }

    public static Subscriber empty() {
    }

    public static Subscriber from(Observer observer0) {

        final class dji.thirdparty.rx.observers.Subscribers.1 extends Subscriber {
            final Observer val$o;

            dji.thirdparty.rx.observers.Subscribers.1(Observer observer0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
                this.val$o.onError(throwable0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }
        }

    }

    public static Subscriber wrap(Subscriber subscriber0) {

        final class dji.thirdparty.rx.observers.Subscribers.5 extends Subscriber {
            final Subscriber val$subscriber;

            dji.thirdparty.rx.observers.Subscribers.5(Subscriber subscriber0, Subscriber subscriber1) {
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
}

