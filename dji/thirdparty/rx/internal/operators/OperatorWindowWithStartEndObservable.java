package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.observers.SerializedObserver;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.ArrayList;
import java.util.List;

public final class OperatorWindowWithStartEndObservable implements Operator {
    static final class SerializedSubject {
        final Observer consumer;
        final Observable producer;

        public SerializedSubject(Observer observer0, Observable observable0) {
            this.consumer = new SerializedObserver(observer0);
            this.producer = observable0;
        }
    }

    final class SourceSubscriber extends Subscriber {
        final Subscriber child;
        final List chunks;
        final CompositeSubscription csub;
        boolean done;
        final Object guard;

        public SourceSubscriber(OperatorWindowWithStartEndObservable operatorWindowWithStartEndObservable0, Subscriber subscriber0, CompositeSubscription compositeSubscription0) {
        }

        void beginWindow(Object object0) {

            class dji.thirdparty.rx.internal.operators.OperatorWindowWithStartEndObservable.SourceSubscriber.1 extends Subscriber {
                boolean once;
                final SerializedSubject val$s;

                dji.thirdparty.rx.internal.operators.OperatorWindowWithStartEndObservable.SourceSubscriber.1(SourceSubscriber operatorWindowWithStartEndObservable$SourceSubscriber0, SerializedSubject operatorWindowWithStartEndObservable$SerializedSubject0) {
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onCompleted() {
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onError(Throwable throwable0) {
                }

                @Override  // dji.thirdparty.rx.Observer
                public void onNext(Object object0) {
                    this.onCompleted();
                }
            }

        }

        SerializedSubject createSerializedSubject() {
            UnicastSubject unicastSubject0 = UnicastSubject.create();
            return new SerializedSubject(unicastSubject0, unicastSubject0);
        }

        void endWindow(SerializedSubject operatorWindowWithStartEndObservable$SerializedSubject0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
            Object object0;
            try {
                object0 = this.guard;
                __monitor_enter(object0);
            }
            catch(Throwable throwable0) {
                this.csub.unsubscribe();
                throw throwable0;
            }
            try {
                if(this.done) {
                    __monitor_exit(object0);
                    goto label_4;
                }
                goto label_6;
            }
            catch(Throwable throwable1) {
                goto label_12;
            }
        label_4:
            this.csub.unsubscribe();
            return;
            try {
            label_6:
                this.done = true;
                ArrayList arrayList0 = new ArrayList(this.chunks);
                this.chunks.clear();
                __monitor_exit(object0);
                goto label_14;
            label_12:
                __monitor_exit(object0);
            }
            catch(Throwable throwable1) {
                goto label_12;
            }
            try {
                throw throwable1;
            label_14:
                for(Object object1: arrayList0) {
                    ((SerializedSubject)object1).consumer.onCompleted();
                }
                this.child.onCompleted();
            }
            catch(Throwable throwable0) {
                this.csub.unsubscribe();
                throw throwable0;
            }
            this.csub.unsubscribe();
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
            Object object0;
            try {
                object0 = this.guard;
                __monitor_enter(object0);
            }
            catch(Throwable throwable1) {
                this.csub.unsubscribe();
                throw throwable1;
            }
            try {
                if(this.done) {
                    __monitor_exit(object0);
                    goto label_4;
                }
                goto label_6;
            }
            catch(Throwable throwable2) {
                goto label_12;
            }
        label_4:
            this.csub.unsubscribe();
            return;
            try {
            label_6:
                this.done = true;
                ArrayList arrayList0 = new ArrayList(this.chunks);
                this.chunks.clear();
                __monitor_exit(object0);
                goto label_14;
            label_12:
                __monitor_exit(object0);
            }
            catch(Throwable throwable2) {
                goto label_12;
            }
            try {
                throw throwable2;
            label_14:
                for(Object object1: arrayList0) {
                    ((SerializedSubject)object1).consumer.onError(throwable0);
                }
                this.child.onError(throwable0);
            }
            catch(Throwable throwable1) {
                this.csub.unsubscribe();
                throw throwable1;
            }
            this.csub.unsubscribe();
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.rx.Subscriber
        public void onStart() {
        }
    }

    final Func1 windowClosingSelector;
    final Observable windowOpenings;

    public OperatorWindowWithStartEndObservable(Observable observable0, Func1 func10) {
        this.windowOpenings = observable0;
        this.windowClosingSelector = func10;
    }

    public Subscriber call(Subscriber subscriber0) {

        class dji.thirdparty.rx.internal.operators.OperatorWindowWithStartEndObservable.1 extends Subscriber {
            final SourceSubscriber val$sub;

            dji.thirdparty.rx.internal.operators.OperatorWindowWithStartEndObservable.1(OperatorWindowWithStartEndObservable operatorWindowWithStartEndObservable0, SourceSubscriber operatorWindowWithStartEndObservable$SourceSubscriber0) {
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
        }

    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

