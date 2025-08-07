package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

public final class OperatorObserveOn implements Operator {
    static final class ObserveOnSubscriber extends Subscriber implements Action0 {
        final Subscriber child;
        final AtomicLong counter;
        final boolean delayError;
        long emitted;
        Throwable error;
        volatile boolean finished;
        final int limit;
        final NotificationLite on;
        final Queue queue;
        final Worker recursiveScheduler;
        final AtomicLong requested;

        public ObserveOnSubscriber(Scheduler scheduler0, Subscriber subscriber0, boolean z, int v) {
        }

        @Override  // dji.thirdparty.rx.functions.Action0
        public void call() {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, Queue queue0) {
        }

        void init() {

            class dji.thirdparty.rx.internal.operators.OperatorObserveOn.ObserveOnSubscriber.1 implements Producer {
                dji.thirdparty.rx.internal.operators.OperatorObserveOn.ObserveOnSubscriber.1(ObserveOnSubscriber operatorObserveOn$ObserveOnSubscriber0) {
                }

                @Override  // dji.thirdparty.rx.Producer
                public void request(long v) {
                }
            }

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

        protected void schedule() {
        }
    }

    private final int bufferSize;
    private final boolean delayError;
    private final Scheduler scheduler;

    public OperatorObserveOn(Scheduler scheduler0, boolean z) {
    }

    public OperatorObserveOn(Scheduler scheduler0, boolean z, int v) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

