package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.Operator;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscriber;
import java.util.List;

public final class OperatorWindowWithObservable implements Operator {
    static final class BoundarySubscriber extends Subscriber {
        final SourceSubscriber sub;

        public BoundarySubscriber(Subscriber subscriber0, SourceSubscriber operatorWindowWithObservable$SourceSubscriber0) {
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
        Observable producer;
        List queue;

        public SourceSubscriber(Subscriber subscriber0) {
        }

        void complete() {
        }

        void createNewWindow() {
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
            Observer observer0 = this.consumer;
            this.consumer = null;
            this.producer = null;
            if(observer0 != null) {
                observer0.onError(throwable0);
            }
            this.child.onError(throwable0);
            this.unsubscribe();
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
        }

        void replaceWindow() {
        }
    }

    static final Object NEXT_SUBJECT;
    static final NotificationLite nl;
    final Observable other;

    static {
    }

    public OperatorWindowWithObservable(Observable observable0) {
    }

    public Subscriber call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Func1
    public Object call(Object object0) {
    }
}

