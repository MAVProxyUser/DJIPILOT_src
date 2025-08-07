package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.internal.producers.ProducerArbiter;
import dji.thirdparty.rx.plugins.RxJavaPlugins;
import dji.thirdparty.rx.subscriptions.SerialSubscription;

public final class OperatorOnErrorResumeNextViaFunction implements Operator {
    final Func1 resumeFunction;

    public OperatorOnErrorResumeNextViaFunction(Func1 func10) {
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorOnErrorResumeNextViaFunction.4 extends Subscriber {
            private boolean done;
            long produced;
            final Subscriber val$child;
            final ProducerArbiter val$pa;
            final SerialSubscription val$ssub;

            dji.thirdparty.rx.internal.operators.OperatorOnErrorResumeNextViaFunction.4(OperatorOnErrorResumeNextViaFunction operatorOnErrorResumeNextViaFunction0, Subscriber subscriber0, ProducerArbiter producerArbiter0, SerialSubscription serialSubscription0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
                if(this.done) {
                    return;
                }
                this.done = true;
                this.val$child.onCompleted();
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
                if(this.done) {
                    Exceptions.throwIfFatal(throwable0);
                    RxJavaPlugins.getInstance().getErrorHandler();
                    return;
                }
                this.done = true;
                try {
                    this.unsubscribe();
                    dji.thirdparty.rx.internal.operators.OperatorOnErrorResumeNextViaFunction.4.1 operatorOnErrorResumeNextViaFunction$4$10 = new Subscriber() {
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
                    };
                    this.val$ssub.set(operatorOnErrorResumeNextViaFunction$4$10);
                    long v = this.produced;
                    if(v != 0L) {
                        this.val$pa.produced(v);
                    }
                    ((Observable)OperatorOnErrorResumeNextViaFunction.this.resumeFunction.call(throwable0)).unsafeSubscribe(operatorOnErrorResumeNextViaFunction$4$10);
                }
                catch(Throwable throwable1) {
                    Exceptions.throwOrReport(throwable1, this.val$child);
                }
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
            }

            @Override  // dji.thirdparty.rx.Subscriber
            public void setProducer(Producer producer0) {
                this.val$pa.setProducer(producer0);
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }

    public static OperatorOnErrorResumeNextViaFunction withException(Observable observable0) {

        final class dji.thirdparty.rx.internal.operators.OperatorOnErrorResumeNextViaFunction.3 implements Func1 {
            final Observable val$other;

            dji.thirdparty.rx.internal.operators.OperatorOnErrorResumeNextViaFunction.3(Observable observable0) {
            }

            public Observable call(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    public static OperatorOnErrorResumeNextViaFunction withOther(Observable observable0) {

        final class dji.thirdparty.rx.internal.operators.OperatorOnErrorResumeNextViaFunction.2 implements Func1 {
            final Observable val$other;

            dji.thirdparty.rx.internal.operators.OperatorOnErrorResumeNextViaFunction.2(Observable observable0) {
            }

            public Observable call(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    public static OperatorOnErrorResumeNextViaFunction withSingle(Func1 func10) {

        final class dji.thirdparty.rx.internal.operators.OperatorOnErrorResumeNextViaFunction.1 implements Func1 {
            final Func1 val$resumeFunction;

            dji.thirdparty.rx.internal.operators.OperatorOnErrorResumeNextViaFunction.1(Func1 func10) {
            }

            public Observable call(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }
}

