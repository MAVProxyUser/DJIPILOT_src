package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.BackpressureOverflow.Strategy;
import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.internal.util.BackpressureDrainManager.BackpressureQueueCallback;
import dji.thirdparty.rx.internal.util.BackpressureDrainManager;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public class OperatorOnBackpressureBuffer implements Operator {
    static final class BufferSubscriber extends Subscriber implements BackpressureQueueCallback {
        private final Long baseCapacity;
        private final AtomicLong capacity;
        private final Subscriber child;
        private final BackpressureDrainManager manager;
        private final NotificationLite on;
        private final Action0 onOverflow;
        private final Strategy overflowStrategy;
        private final ConcurrentLinkedQueue queue;
        private final AtomicBoolean saturated;

        public BufferSubscriber(Subscriber subscriber0, Long long0, Action0 action00, Strategy backpressureOverflow$Strategy0) {
        }

        @Override  // dji.thirdparty.rx.internal.util.BackpressureDrainManager$BackpressureQueueCallback
        public boolean accept(Object object0) {
        }

        private boolean assertCapacity() {
        }

        @Override  // dji.thirdparty.rx.internal.util.BackpressureDrainManager$BackpressureQueueCallback
        public void complete(Throwable throwable0) {
        }

        protected Producer manager() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
            if(!this.saturated.get()) {
                this.manager.terminateAndDrain(throwable0);
            }
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
            if(!this.assertCapacity()) {
                return;
            }
            this.queue.offer(this.on.next(object0));
            this.manager.drain();
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void onStart() {
        }

        @Override  // dji.thirdparty.rx.internal.util.BackpressureDrainManager$BackpressureQueueCallback
        public Object peek() {
        }

        @Override  // dji.thirdparty.rx.internal.util.BackpressureDrainManager$BackpressureQueueCallback
        public Object poll() {
        }
    }

    static class Holder {
        static final OperatorOnBackpressureBuffer INSTANCE;

        static {
            Holder.INSTANCE = new OperatorOnBackpressureBuffer();
        }
    }

    private final Long capacity;
    private final Action0 onOverflow;
    private final Strategy overflowStrategy;

    OperatorOnBackpressureBuffer() {
    }

    public OperatorOnBackpressureBuffer(long v) {
    }

    public OperatorOnBackpressureBuffer(long v, Action0 action00) {
    }

    public OperatorOnBackpressureBuffer(long v, Action0 action00, Strategy backpressureOverflow$Strategy0) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }

    public static OperatorOnBackpressureBuffer instance() {
    }
}

