package dji.thirdparty.rx.observers;

import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;

public final class Observers {
    private static final Observer EMPTY;

    static {
    }

    public static Observer create(Action1 action10) {

        final class dji.thirdparty.rx.observers.Observers.2 implements Observer {
            final Action1 val$onNext;

            dji.thirdparty.rx.observers.Observers.2(Action1 action10) {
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

    public static Observer create(Action1 action10, Action1 action11) {

        final class dji.thirdparty.rx.observers.Observers.3 implements Observer {
            final Action1 val$onError;
            final Action1 val$onNext;

            dji.thirdparty.rx.observers.Observers.3(Action1 action10, Action1 action11) {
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

    public static Observer create(Action1 action10, Action1 action11, Action0 action00) {

        final class dji.thirdparty.rx.observers.Observers.4 implements Observer {
            final Action0 val$onComplete;
            final Action1 val$onError;
            final Action1 val$onNext;

            dji.thirdparty.rx.observers.Observers.4(Action0 action00, Action1 action10, Action1 action11) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onNext(Object object0) {
                this.val$onNext.call(object0);
            }
        }

    }

    public static Observer empty() {
    }

    final class dji.thirdparty.rx.observers.Observers.1 implements Observer {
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

