package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.subjects.Subject;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;

public final class BufferUntilSubscriber extends Subject {
    static final class OnSubscribeAction implements OnSubscribe {
        final State state;

        public OnSubscribeAction(State bufferUntilSubscriber$State0) {
        }

        public void call(Subscriber subscriber0) {

            class dji.thirdparty.rx.internal.operators.BufferUntilSubscriber.OnSubscribeAction.1 implements Action0 {
                dji.thirdparty.rx.internal.operators.BufferUntilSubscriber.OnSubscribeAction.1(OnSubscribeAction bufferUntilSubscriber$OnSubscribeAction0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                    OnSubscribeAction.this.state.set(BufferUntilSubscriber.EMPTY_OBSERVER);
                }
            }

        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
            this.call(((Subscriber)object0));
        }
    }

    static final class State extends AtomicReference {
        final ConcurrentLinkedQueue buffer;
        boolean emitting;
        final Object guard;
        final NotificationLite nl;

        boolean casObserverRef(Observer observer0, Observer observer1) {
        }
    }

    static final Observer EMPTY_OBSERVER;
    private boolean forward;
    final State state;

    static {
    }

    private BufferUntilSubscriber(State bufferUntilSubscriber$State0) {
        super(new OnSubscribeAction(bufferUntilSubscriber$State0));
        this.forward = false;
        this.state = bufferUntilSubscriber$State0;
    }

    public static BufferUntilSubscriber create() {
    }

    private void emit(Object object0) {
    }

    @Override  // dji.thirdparty.rx.subjects.Subject
    public boolean hasObservers() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onCompleted() {
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onError(Throwable throwable0) {
        if(this.forward) {
            ((Observer)this.state.get()).onError(throwable0);
            return;
        }
        this.emit(this.state.nl.error(throwable0));
    }

    @Override  // dji.thirdparty.rx.Observer
    public void onNext(Object object0) {
    }

    final class dji.thirdparty.rx.internal.operators.BufferUntilSubscriber.1 implements Observer {
        dji.thirdparty.rx.internal.operators.BufferUntilSubscriber.1() {
            super();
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

}

