package dji.thirdparty.rx.observables;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Action2;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func2;
import java.util.concurrent.atomic.AtomicLong;

public abstract class SyncOnSubscribe implements OnSubscribe {
    static class SubscriptionProducer extends AtomicLong implements Observer, Producer, Subscription {
        private final Subscriber actualSubscriber;
        private boolean hasTerminated;
        private boolean onNextCalled;
        private final SyncOnSubscribe parent;
        private static final long serialVersionUID;
        private Object state;

        SubscriptionProducer(Subscriber subscriber0, SyncOnSubscribe syncOnSubscribe0, Object object0) {
            this.actualSubscriber = subscriber0;
            this.parent = syncOnSubscribe0;
            this.state = object0;
        }

        private void doUnsubscribe() {
        }

        private void fastpath() {
        }

        private void handleThrownError(Subscriber subscriber0, Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        private void nextIteration(SyncOnSubscribe syncOnSubscribe0) {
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

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }

        private void slowPath(long v) {
        }

        private boolean tryUnsubscribe() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    static final class SyncOnSubscribeImpl extends SyncOnSubscribe {
        private final Func0 generator;
        private final Func2 next;
        private final Action1 onUnsubscribe;

        public SyncOnSubscribeImpl(Func0 func00, Func2 func20) {
        }

        SyncOnSubscribeImpl(Func0 func00, Func2 func20, Action1 action10) {
        }

        public SyncOnSubscribeImpl(Func2 func20) {
            this(null, func20, null);
        }

        public SyncOnSubscribeImpl(Func2 func20, Action1 action10) {
        }

        @Override  // dji.thirdparty.rx.observables.SyncOnSubscribe
        public void call(Object object0) {
        }

        @Override  // dji.thirdparty.rx.observables.SyncOnSubscribe
        protected Object generateState() {
        }

        @Override  // dji.thirdparty.rx.observables.SyncOnSubscribe
        protected Object next(Object object0, Observer observer0) {
        }

        @Override  // dji.thirdparty.rx.observables.SyncOnSubscribe
        protected void onUnsubscribe(Object object0) {
            Action1 action10 = this.onUnsubscribe;
            if(action10 != null) {
                action10.call(object0);
            }
        }
    }

    public final void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }

    public static SyncOnSubscribe createSingleState(Func0 func00, Action2 action20) {

        final class dji.thirdparty.rx.observables.SyncOnSubscribe.1 implements Func2 {
            final Action2 val$next;

            dji.thirdparty.rx.observables.SyncOnSubscribe.1(Action2 action20) {
            }

            public Object call(Object object0, Observer observer0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func2
            public Object call(Object object0, Object object1) {
            }
        }

    }

    public static SyncOnSubscribe createSingleState(Func0 func00, Action2 action20, Action1 action10) {

        final class dji.thirdparty.rx.observables.SyncOnSubscribe.2 implements Func2 {
            final Action2 val$next;

            dji.thirdparty.rx.observables.SyncOnSubscribe.2(Action2 action20) {
                this.val$next = action20;
                super();
            }

            public Object call(Object object0, Observer observer0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func2
            public Object call(Object object0, Object object1) {
            }
        }

    }

    public static SyncOnSubscribe createStateful(Func0 func00, Func2 func20) {
        return new SyncOnSubscribeImpl(func00, func20);
    }

    public static SyncOnSubscribe createStateful(Func0 func00, Func2 func20, Action1 action10) {
    }

    public static SyncOnSubscribe createStateless(Action1 action10) {

        final class dji.thirdparty.rx.observables.SyncOnSubscribe.3 implements Func2 {
            final Action1 val$next;

            dji.thirdparty.rx.observables.SyncOnSubscribe.3(Action1 action10) {
                this.val$next = action10;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Func2
            public Object call(Object object0, Object object1) {
            }

            public Void call(Void void0, Observer observer0) {
            }
        }

    }

    public static SyncOnSubscribe createStateless(Action1 action10, Action0 action00) {

        final class dji.thirdparty.rx.observables.SyncOnSubscribe.4 implements Func2 {
            final Action1 val$next;

            dji.thirdparty.rx.observables.SyncOnSubscribe.4(Action1 action10) {
            }

            @Override  // dji.thirdparty.rx.functions.Func2
            public Object call(Object object0, Object object1) {
            }

            public Void call(Void void0, Observer observer0) {
            }
        }


        final class dji.thirdparty.rx.observables.SyncOnSubscribe.5 implements Action1 {
            final Action0 val$onUnsubscribe;

            dji.thirdparty.rx.observables.SyncOnSubscribe.5(Action0 action00) {
                this.val$onUnsubscribe = action00;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }

            public void call(Void void0) {
            }
        }

    }

    protected abstract Object generateState();

    protected abstract Object next(Object arg1, Observer arg2);

    protected void onUnsubscribe(Object object0) {
    }
}

