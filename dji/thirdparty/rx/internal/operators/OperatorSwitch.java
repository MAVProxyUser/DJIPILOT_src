package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.internal.util.atomic.SpscLinkedArrayQueue;
import dji.thirdparty.rx.plugins.RxJavaPlugins;
import dji.thirdparty.rx.subscriptions.SerialSubscription;
import dji.thirdparty.rx.subscriptions.Subscriptions;
import java.util.concurrent.atomic.AtomicLong;

public final class OperatorSwitch implements Operator {
    static final class Holder {
        static final OperatorSwitch INSTANCE;

        static {
            Holder.INSTANCE = new OperatorSwitch(false);
        }
    }

    static final class HolderDelayError {
        static final OperatorSwitch INSTANCE;

        static {
        }
    }

    static final class InnerSubscriber extends Subscriber {
        private final long id;
        private final SwitchSubscriber parent;

        InnerSubscriber(long v, SwitchSubscriber operatorSwitch$SwitchSubscriber0) {
            this.id = v;
            this.parent = operatorSwitch$SwitchSubscriber0;
        }

        static long access$000(InnerSubscriber operatorSwitch$InnerSubscriber0) {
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

        @Override  // dji.thirdparty.rx.Subscriber
        public void setProducer(Producer producer0) {
        }
    }

    static final class SwitchSubscriber extends Subscriber {
        static final Throwable TERMINAL_ERROR;
        final Subscriber child;
        final boolean delayError;
        boolean emitting;
        Throwable error;
        final AtomicLong index;
        boolean innerActive;
        volatile boolean mainDone;
        boolean missed;
        final NotificationLite nl;
        Producer producer;
        final SpscLinkedArrayQueue queue;
        long requested;
        final SerialSubscription ssub;

        static {
        }

        SwitchSubscriber(Subscriber subscriber0, boolean z) {
        }

        protected boolean checkTerminated(boolean z, boolean z1, Throwable throwable0, SpscLinkedArrayQueue spscLinkedArrayQueue0, Subscriber subscriber0, boolean z2) {
        }

        void childRequested(long v) {
        }

        void clearProducer() {
        }

        void complete(long v) {
        }

        void drain() {
        }

        void emit(Object object0, InnerSubscriber operatorSwitch$InnerSubscriber0) {
        }

        void error(Throwable throwable0, long v) {
            boolean z;
            synchronized(this) {
                if(this.index.get() == v) {
                    z = this.updateError(throwable0);
                    this.innerActive = false;
                    this.producer = null;
                }
                else {
                    z = true;
                }
            }
            if(z) {
                this.drain();
                return;
            }
            this.pluginError(throwable0);
        }

        void init() {
            this.child.add(this.ssub);
            Subscription subscription0 = Subscriptions.create(new Action0() {
                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            });
            this.child.add(subscription0);
            dji.thirdparty.rx.internal.operators.OperatorSwitch.SwitchSubscriber.2 operatorSwitch$SwitchSubscriber$20 = new Producer() {
                @Override  // dji.thirdparty.rx.Producer
                public void request(long v) {
                }
            };
            this.child.setProducer(operatorSwitch$SwitchSubscriber$20);
        }

        void innerProducer(Producer producer0, long v) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        public void onNext(Observable observable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        void pluginError(Throwable throwable0) {
            RxJavaPlugins.getInstance().getErrorHandler();
        }

        boolean updateError(Throwable throwable0) {
        }
    }

    final boolean delayError;

    OperatorSwitch(boolean z) {
        this.delayError = z;
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }

    public static OperatorSwitch instance(boolean z) {
    }
}

