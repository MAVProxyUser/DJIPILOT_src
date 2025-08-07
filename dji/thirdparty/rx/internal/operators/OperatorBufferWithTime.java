package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Action0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public final class OperatorBufferWithTime implements Operator {
    final class ExactSubscriber extends Subscriber {
        final Subscriber child;
        List chunk;
        boolean done;
        final Worker inner;

        public ExactSubscriber(OperatorBufferWithTime operatorBufferWithTime0, Subscriber subscriber0, Worker scheduler$Worker0) {
        }

        void emit() {
            List list0;
            synchronized(this) {
                if(this.done) {
                    return;
                }
                list0 = this.chunk;
                this.chunk = new ArrayList();
            }
            try {
                this.child.onNext(list0);
                return;
            }
            catch(Throwable throwable1) {
            }
            Exceptions.throwOrReport(throwable1, this);
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
            List list0;
            try {
                this.inner.unsubscribe();
                __monitor_enter(this);
            }
            catch(Throwable throwable0) {
                Exceptions.throwOrReport(throwable0, this.child);
                return;
            }
            try {
                if(this.done) {
                    __monitor_exit(this);
                    return;
                }
                this.done = true;
                list0 = this.chunk;
                this.chunk = null;
                __monitor_exit(this);
                goto label_13;
            label_11:
                __monitor_exit(this);
            }
            catch(Throwable throwable1) {
                goto label_11;
            }
            try {
                throw throwable1;
            label_13:
                this.child.onNext(list0);
            }
            catch(Throwable throwable0) {
                Exceptions.throwOrReport(throwable0, this.child);
                return;
            }
            this.child.onCompleted();
            this.unsubscribe();
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        void scheduleExact() {

            class dji.thirdparty.rx.internal.operators.OperatorBufferWithTime.ExactSubscriber.1 implements Action0 {
                dji.thirdparty.rx.internal.operators.OperatorBufferWithTime.ExactSubscriber.1(ExactSubscriber operatorBufferWithTime$ExactSubscriber0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                    ExactSubscriber.this.emit();
                }
            }

        }
    }

    final class InexactSubscriber extends Subscriber {
        final Subscriber child;
        final List chunks;
        boolean done;
        final Worker inner;

        public InexactSubscriber(OperatorBufferWithTime operatorBufferWithTime0, Subscriber subscriber0, Worker scheduler$Worker0) {
        }

        void emitChunk(List list0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
            synchronized(this) {
                if(this.done) {
                    return;
                }
                this.done = true;
                this.chunks.clear();
            }
            this.child.onError(throwable0);
            this.unsubscribe();
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        void scheduleChunk() {

            class dji.thirdparty.rx.internal.operators.OperatorBufferWithTime.InexactSubscriber.1 implements Action0 {
                dji.thirdparty.rx.internal.operators.OperatorBufferWithTime.InexactSubscriber.1(InexactSubscriber operatorBufferWithTime$InexactSubscriber0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                    InexactSubscriber.this.startNewChunk();
                }
            }

        }

        void startNewChunk() {
            ArrayList arrayList0 = new ArrayList();
            synchronized(this) {
                if(this.done) {
                    return;
                }
                this.chunks.add(arrayList0);
            }
            dji.thirdparty.rx.internal.operators.OperatorBufferWithTime.InexactSubscriber.2 operatorBufferWithTime$InexactSubscriber$20 = new Action0(arrayList0) {
                final List val$chunk;

                {
                    InexactSubscriber.this = operatorBufferWithTime$InexactSubscriber0;
                    this.val$chunk = list0;
                    super();
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                    InexactSubscriber.this.emitChunk(this.val$chunk);
                }
            };
            this.inner.schedule(operatorBufferWithTime$InexactSubscriber$20, OperatorBufferWithTime.this.timespan, OperatorBufferWithTime.this.unit);
        }
    }

    final int count;
    final Scheduler scheduler;
    final long timeshift;
    final long timespan;
    final TimeUnit unit;

    public OperatorBufferWithTime(long v, long v1, TimeUnit timeUnit0, int v2, Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

