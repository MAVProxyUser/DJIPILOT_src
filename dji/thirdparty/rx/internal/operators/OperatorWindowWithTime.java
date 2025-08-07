package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Scheduler.Worker;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public final class OperatorWindowWithTime implements Operator {
    static final class CountedSerializedSubject {
        final Observer consumer;
        int count;
        final Observable producer;

        public CountedSerializedSubject(Observer observer0, Observable observable0) {
        }
    }

    final class ExactSubscriber extends Subscriber {
        final Subscriber child;
        boolean emitting;
        final Object guard;
        List queue;
        volatile State state;
        final Worker worker;

        public ExactSubscriber(OperatorWindowWithTime operatorWindowWithTime0, Subscriber subscriber0, Worker scheduler$Worker0) {

            class dji.thirdparty.rx.internal.operators.OperatorWindowWithTime.ExactSubscriber.1 implements Action0 {
                final OperatorWindowWithTime val$this$0;

                dji.thirdparty.rx.internal.operators.OperatorWindowWithTime.ExactSubscriber.1(OperatorWindowWithTime operatorWindowWithTime0) {
                    ExactSubscriber.this = operatorWindowWithTime$ExactSubscriber0;
                    this.val$this$0 = operatorWindowWithTime0;
                    super();
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }

        }

        void complete() {
        }

        boolean drain(List list0) {
        }

        boolean emitValue(Object object0) {
        }

        void error(Throwable throwable0) {
        }

        void nextWindow() {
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
        public void onStart() {
        }

        boolean replaceSubject() {
        }

        void scheduleExact() {

            class dji.thirdparty.rx.internal.operators.OperatorWindowWithTime.ExactSubscriber.2 implements Action0 {
                dji.thirdparty.rx.internal.operators.OperatorWindowWithTime.ExactSubscriber.2(ExactSubscriber operatorWindowWithTime$ExactSubscriber0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }

        }
    }

    final class InexactSubscriber extends Subscriber {
        final Subscriber child;
        final List chunks;
        boolean done;
        final Object guard;
        final Worker worker;

        public InexactSubscriber(OperatorWindowWithTime operatorWindowWithTime0, Subscriber subscriber0, Worker scheduler$Worker0) {
        }

        CountedSerializedSubject createCountedSerializedSubject() {
            UnicastSubject unicastSubject0 = UnicastSubject.create();
            return new CountedSerializedSubject(unicastSubject0, unicastSubject0);
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
            Object object0 = this.guard;
            synchronized(object0) {
                if(this.done) {
                    return;
                }
                this.done = true;
                ArrayList arrayList0 = new ArrayList(this.chunks);
                this.chunks.clear();
            }
            for(Object object1: arrayList0) {
                ((CountedSerializedSubject)object1).consumer.onError(throwable0);
            }
            this.child.onError(throwable0);
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void onStart() {
        }

        void scheduleChunk() {

            class dji.thirdparty.rx.internal.operators.OperatorWindowWithTime.InexactSubscriber.1 implements Action0 {
                dji.thirdparty.rx.internal.operators.OperatorWindowWithTime.InexactSubscriber.1(InexactSubscriber operatorWindowWithTime$InexactSubscriber0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }

        }

        void startNewChunk() {
            CountedSerializedSubject operatorWindowWithTime$CountedSerializedSubject0 = this.createCountedSerializedSubject();
            Object object0 = this.guard;
            synchronized(object0) {
                if(this.done) {
                    return;
                }
                this.chunks.add(operatorWindowWithTime$CountedSerializedSubject0);
            }
            try {
                this.child.onNext(operatorWindowWithTime$CountedSerializedSubject0.producer);
            }
            catch(Throwable throwable1) {
                this.onError(throwable1);
                return;
            }
            dji.thirdparty.rx.internal.operators.OperatorWindowWithTime.InexactSubscriber.2 operatorWindowWithTime$InexactSubscriber$20 = new Action0(operatorWindowWithTime$CountedSerializedSubject0) {
                final CountedSerializedSubject val$chunk;

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            };
            this.worker.schedule(operatorWindowWithTime$InexactSubscriber$20, OperatorWindowWithTime.this.timespan, OperatorWindowWithTime.this.unit);
        }

        void terminateChunk(CountedSerializedSubject operatorWindowWithTime$CountedSerializedSubject0) {
        }
    }

    static final class State {
        static final State EMPTY;
        final Observer consumer;
        final int count;
        final Observable producer;

        static {
            State.EMPTY = new State(null, null, 0);
        }

        public State(Observer observer0, Observable observable0, int v) {
        }

        public State clear() {
        }

        public State create(Observer observer0, Observable observable0) {
        }

        public static State empty() {
        }

        public State next() {
        }
    }

    static final Object NEXT_SUBJECT;
    static final NotificationLite nl;
    final Scheduler scheduler;
    final int size;
    final long timeshift;
    final long timespan;
    final TimeUnit unit;

    static {
    }

    public OperatorWindowWithTime(long v, long v1, TimeUnit timeUnit0, int v2, Scheduler scheduler0) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

