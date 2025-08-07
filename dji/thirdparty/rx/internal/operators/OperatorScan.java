package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func2;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

public final class OperatorScan implements Operator {
    static final class InitialProducer implements Observer, Producer {
        final Subscriber child;
        volatile boolean done;
        boolean emitting;
        Throwable error;
        boolean missed;
        long missedRequested;
        volatile Producer producer;
        final Queue queue;
        final AtomicLong requested;

        public InitialProducer(Object object0, Subscriber subscriber0) {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0) {
        }

        void emit() {
        }

        void emitLoop() {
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
            int v1 = Long.compare(v, 0L);
            if(v1 >= 0) {
                if(v1 != 0) {
                    BackpressureUtils.getAndAddRequest(this.requested, v);
                    Producer producer0 = this.producer;
                    if(producer0 == null) {
                        AtomicLong atomicLong0 = this.requested;
                        synchronized(atomicLong0) {
                            producer0 = this.producer;
                            if(producer0 == null) {
                                this.missedRequested = BackpressureUtils.addCap(this.missedRequested, v);
                            }
                        }
                    }
                    if(producer0 != null) {
                        producer0.request(v);
                    }
                    this.emit();
                }
                return;
            }
            throw new IllegalArgumentException("n >= required but it was " + v);
        }

        public void setProducer(Producer producer0) {
        }
    }

    private static final Object NO_INITIAL_VALUE;
    final Func2 accumulator;
    private final Func0 initialValueFactory;

    static {
    }

    public OperatorScan(Func0 func00, Func2 func20) {
    }

    public OperatorScan(Func2 func20) {
    }

    public OperatorScan(Object object0, Func2 func20) {

        class dji.thirdparty.rx.internal.operators.OperatorScan.1 implements Func0 {
            final Object val$initialValue;

            dji.thirdparty.rx.internal.operators.OperatorScan.1(Object object0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        }

    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorScan.2 extends Subscriber {
            boolean once;
            final Subscriber val$child;
            Object value;

            dji.thirdparty.rx.internal.operators.OperatorScan.2(OperatorScan operatorScan0, Subscriber subscriber0, Subscriber subscriber1) {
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


        class dji.thirdparty.rx.internal.operators.OperatorScan.3 extends Subscriber {
            final Object val$initialValue;
            final InitialProducer val$ip;
            private Object value;

            dji.thirdparty.rx.internal.operators.OperatorScan.3(OperatorScan operatorScan0, Object object0, InitialProducer operatorScan$InitialProducer0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                Object object1;
                try {
                    object1 = OperatorScan.this.accumulator.call(this.value, object0);
                }
                catch(Throwable throwable0) {
                    Exceptions.throwOrReport(throwable0, this, object0);
                    return;
                }
                this.value = object1;
                this.val$ip.onNext(object1);
            }

            @Override  // dji.thirdparty.rx.Subscriber
            public void setProducer(Producer producer0) {
                this.val$ip.setProducer(producer0);
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

