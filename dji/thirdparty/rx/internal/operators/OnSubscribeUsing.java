package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func1;
import java.util.concurrent.atomic.AtomicBoolean;

public final class OnSubscribeUsing implements OnSubscribe {
    static final class DisposeAction extends AtomicBoolean implements Subscription, Action0 {
        private Action1 dispose;
        private Object resource;
        private static final long serialVersionUID;

        DisposeAction(Action1 action10, Object object0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action0
        public void call() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    private final Action1 dispose;
    private final boolean disposeEagerly;
    private final Func1 observableFactory;
    private final Func0 resourceFactory;

    public OnSubscribeUsing(Func0 func00, Func1 func10, Action1 action10, boolean z) {
    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }

    private Throwable disposeEagerlyIfRequested(Action0 action00) {
    }
}

