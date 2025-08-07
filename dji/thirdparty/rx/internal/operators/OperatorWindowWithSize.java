package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.subjects.Subject;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class OperatorWindowWithSize implements Operator {
    static final class WindowExact extends Subscriber implements Action0 {
        final Subscriber actual;
        final Subscription cancel;
        int index;
        final int size;
        Subject window;
        final AtomicInteger wip;

        public WindowExact(Subscriber subscriber0, int v) {
        }

        static void access$000(WindowExact operatorWindowWithSize$WindowExact0, long v) {
        }

        @Override  // dji.thirdparty.rx.functions.Action0
        public void call() {
        }

        Producer createProducer() {

            class dji.thirdparty.rx.internal.operators.OperatorWindowWithSize.WindowExact.1 implements Producer {
                dji.thirdparty.rx.internal.operators.OperatorWindowWithSize.WindowExact.1() {
                    WindowExact.this = operatorWindowWithSize$WindowExact0;
                    super();
                }

                @Override  // dji.thirdparty.rx.Producer
                public void request(long v) {
                    int v1 = Long.compare(v, 0L);
                    if(v1 >= 0) {
                        if(v1 != 0) {
                            long v2 = BackpressureUtils.multiplyCap(WindowExact.this.size, v);
                            WindowExact.access$000(WindowExact.this, v2);
                        }
                        return;
                    }
                    throw new IllegalArgumentException("n >= 0 required but it was " + v);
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
    }

    static final class WindowOverlap extends Subscriber implements Action0 {
        final class WindowOverlapProducer extends AtomicBoolean implements Producer {
            private static final long serialVersionUID;

            WindowOverlapProducer(WindowOverlap operatorWindowWithSize$WindowOverlap0) {
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
            }
        }

        final Subscriber actual;
        final Subscription cancel;
        volatile boolean done;
        final AtomicInteger drainWip;
        Throwable error;
        int index;
        int produced;
        final Queue queue;
        final AtomicLong requested;
        final int size;
        final int skip;
        final ArrayDeque windows;
        final AtomicInteger wip;

        public WindowOverlap(Subscriber subscriber0, int v, int v1) {
        }

        static void access$300(WindowOverlap operatorWindowWithSize$WindowOverlap0, long v) {
        }

        static void access$400(WindowOverlap operatorWindowWithSize$WindowOverlap0, long v) {
        }

        @Override  // dji.thirdparty.rx.functions.Action0
        public void call() {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0, Queue queue0) {
            if(subscriber0.isUnsubscribed()) {
                queue0.clear();
                return true;
            }
            if(z) {
                Throwable throwable0 = this.error;
                if(throwable0 != null) {
                    queue0.clear();
                    subscriber0.onError(throwable0);
                    return true;
                }
                if(z1) {
                    subscriber0.onCompleted();
                    return true;
                }
            }
            return false;
        }

        Producer createProducer() {
            return new WindowOverlapProducer(this);
        }

        void drain() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
            int v = this.index;
            ArrayDeque arrayDeque0 = this.windows;
            if(v == 0 && !this.actual.isUnsubscribed()) {
                this.wip.getAndIncrement();
                UnicastSubject unicastSubject0 = UnicastSubject.create(16, this);
                arrayDeque0.offer(unicastSubject0);
                this.queue.offer(unicastSubject0);
                this.drain();
            }
            for(Object object1: this.windows) {
                ((Subject)object1).onNext(object0);
            }
            int v1 = this.produced + 1;
            if(v1 == this.size) {
                this.produced = v1 - this.skip;
                Subject subject0 = (Subject)arrayDeque0.poll();
                if(subject0 != null) {
                    subject0.onCompleted();
                }
            }
            else {
                this.produced = v1;
            }
            if(v + 1 == this.skip) {
                this.index = 0;
                return;
            }
            this.index = v + 1;
        }
    }

    static final class WindowSkip extends Subscriber implements Action0 {
        final class WindowSkipProducer extends AtomicBoolean implements Producer {
            private static final long serialVersionUID;

            WindowSkipProducer(WindowSkip operatorWindowWithSize$WindowSkip0) {
            }

            @Override  // dji.thirdparty.rx.Producer
            public void request(long v) {
            }
        }

        final Subscriber actual;
        final Subscription cancel;
        int index;
        final int size;
        final int skip;
        Subject window;
        final AtomicInteger wip;

        public WindowSkip(Subscriber subscriber0, int v, int v1) {
        }

        static void access$100(WindowSkip operatorWindowWithSize$WindowSkip0, long v) {
        }

        static void access$200(WindowSkip operatorWindowWithSize$WindowSkip0, long v) {
        }

        @Override  // dji.thirdparty.rx.functions.Action0
        public void call() {
        }

        Producer createProducer() {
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

    final int size;
    final int skip;

    public OperatorWindowWithSize(int v, int v1) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

