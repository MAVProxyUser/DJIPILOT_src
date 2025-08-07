package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.subjects.Subject;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class UnicastSubject extends Subject {
    static final class State extends AtomicLong implements OnSubscribe, Observer, Producer, Action0 {
        volatile boolean caughtUp;
        volatile boolean done;
        boolean emitting;
        Throwable error;
        boolean missed;
        final NotificationLite nl;
        final Queue queue;
        private static final long serialVersionUID;
        final AtomicReference subscriber;
        final AtomicReference terminateOnce;

        public State(int v, Action0 action00) {
        }

        @Override  // dji.thirdparty.rx.functions.Action0
        public void call() {
        }

        public void call(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
        }

        boolean checkTerminated(boolean z, boolean z1, Subscriber subscriber0) {
        }

        void doTerminate() {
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

        void replay() {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
        }
    }

    final State state;

    private UnicastSubject(State unicastSubject$State0) {
    }

    public static UnicastSubject create() {
    }

    public static UnicastSubject create(int v) {
    }

    public static UnicastSubject create(int v, Action0 action00) {
        return new UnicastSubject(new State(v, action00));
    }

    @Override  // dji.thirdparty.rx.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onCompleted() {
        this.state.onCompleted();
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onError(Throwable throwable0) {
        this.state.onError(throwable0);
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onNext(Object object0) {
    }
}

