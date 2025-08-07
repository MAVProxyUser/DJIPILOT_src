package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.subscriptions.SerialSubscription;
import java.util.List;

public final class OperatorWindowWithObservableFactory implements Operator {
    static final class BoundarySubscriber extends Subscriber {
        boolean done;
        final SourceSubscriber sub;

        public BoundarySubscriber(Subscriber subscriber0, SourceSubscriber operatorWindowWithObservableFactory$SourceSubscriber0) {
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
            this.request(0x7FFFFFFFFFFFFFFFL);
        }
    }

    static final class SourceSubscriber extends Subscriber {
        final Subscriber child;
        Observer consumer;
        boolean emitting;
        final Object guard;
        final Func0 otherFactory;
        Observable producer;
        List queue;
        final SerialSubscription ssub;

        public SourceSubscriber(Subscriber subscriber0, Func0 func00) {
        }

        void complete() {
            Observer observer0 = this.consumer;
            this.consumer = null;
            this.producer = null;
            if(observer0 != null) {
                observer0.onCompleted();
            }
            this.child.onCompleted();
            this.unsubscribe();
        }

        void createNewWindow() {
            Observable observable0;
            UnicastSubject unicastSubject0 = UnicastSubject.create();
            this.consumer = unicastSubject0;
            this.producer = unicastSubject0;
            try {
                observable0 = (Observable)this.otherFactory.call();
            }
            catch(Throwable throwable0) {
                this.child.onError(throwable0);
                this.unsubscribe();
                return;
            }
            BoundarySubscriber operatorWindowWithObservableFactory$BoundarySubscriber0 = new BoundarySubscriber(this.child, this);
            this.ssub.set(operatorWindowWithObservableFactory$BoundarySubscriber0);
            observable0.unsafeSubscribe(operatorWindowWithObservableFactory$BoundarySubscriber0);
        }

        void drain(List list0) {
        }

        void emitValue(Object object0) {
            Observer observer0 = this.consumer;
            if(observer0 != null) {
                observer0.onNext(object0);
            }
        }

        void error(Throwable throwable0) {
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

        void replaceSubject() {
            Observer observer0 = this.consumer;
            if(observer0 != null) {
                observer0.onCompleted();
            }
            this.createNewWindow();
            this.child.onNext(this.producer);
        }

        void replaceWindow() {
        }
    }

    static final Object NEXT_SUBJECT;
    static final NotificationLite nl;
    final Func0 otherFactory;

    static {
    }

    public OperatorWindowWithObservableFactory(Func0 func00) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
        return this.call(((Subscriber)object0));
    }
}

