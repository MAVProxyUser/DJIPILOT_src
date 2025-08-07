package dji.thirdparty.rx.observables;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Producer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Action2;
import dji.thirdparty.rx.functions.Action3;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.functions.Func3;
import dji.thirdparty.rx.internal.operators.BufferUntilSubscriber;
import dji.thirdparty.rx.observers.SerializedObserver;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public abstract class AsyncOnSubscribe implements OnSubscribe {
    static final class AsyncOnSubscribeImpl extends AsyncOnSubscribe {
        private final Func0 generator;
        private final Func3 next;
        private final Action1 onUnsubscribe;

        public AsyncOnSubscribeImpl(Func0 func00, Func3 func30) {
            this(func00, func30, null);
        }

        AsyncOnSubscribeImpl(Func0 func00, Func3 func30, Action1 action10) {
        }

        public AsyncOnSubscribeImpl(Func3 func30) {
        }

        public AsyncOnSubscribeImpl(Func3 func30, Action1 action10) {
        }

        @Override  // dji.thirdparty.rx.observables.AsyncOnSubscribe
        public void call(Object object0) {
        }

        @Override  // dji.thirdparty.rx.observables.AsyncOnSubscribe
        protected Object generateState() {
        }

        @Override  // dji.thirdparty.rx.observables.AsyncOnSubscribe
        protected Object next(Object object0, long v, Observer observer0) {
        }

        @Override  // dji.thirdparty.rx.observables.AsyncOnSubscribe
        protected void onUnsubscribe(Object object0) {
            Action1 action10 = this.onUnsubscribe;
            if(action10 != null) {
                action10.call(object0);
            }
        }
    }

    static final class AsyncOuterManager implements Observer, Producer, Subscription {
        private static final AtomicIntegerFieldUpdater IS_UNSUBSCRIBED;
        Producer concatProducer;
        boolean emitting;
        long expectedDelivery;
        private boolean hasTerminated;
        private volatile int isUnsubscribed;
        private final UnicastSubject merger;
        private boolean onNextCalled;
        private final AsyncOnSubscribe parent;
        List requests;
        private final SerializedObserver serializedSubscriber;
        private Object state;
        final CompositeSubscription subscriptions;

        static {
        }

        public AsyncOuterManager(AsyncOnSubscribe asyncOnSubscribe0, Object object0, UnicastSubject asyncOnSubscribe$UnicastSubject0) {
        }

        void cleanup() {
        }

        private void handleThrownError(Throwable throwable0) {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        public void nextIteration(long v) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onCompleted() {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onError(Throwable throwable0) {
        }

        public void onNext(Observable observable0) {
        }

        @Override  // dji.thirdparty.rx.Observer
        public void onNext(Object object0) {
        }

        @Override  // dji.thirdparty.rx.Producer
        public void request(long v) {
            List list1;
            int v1 = Long.compare(v, 0L);
            if(v1 == 0) {
                return;
            }
            if(v1 >= 0) {
                synchronized(this) {
                    int v2 = 1;
                    if(this.emitting) {
                        List list0 = this.requests;
                        if(list0 == null) {
                            list0 = new ArrayList();
                            this.requests = list0;
                        }
                        list0.add(Long.valueOf(v));
                    }
                    else {
                        this.emitting = true;
                        v2 = 0;
                    }
                }
                this.concatProducer.request(v);
                if(v2 != 0) {
                    return;
                }
                if(this.tryEmit(v)) {
                    return;
                }
            label_25:
                synchronized(this) {
                    list1 = this.requests;
                    if(list1 == null) {
                        this.emitting = false;
                        return;
                    }
                    this.requests = null;
                }
                Iterator iterator0 = list1.iterator();
                while(true) {
                label_38:
                    if(!iterator0.hasNext()) {
                        goto label_25;
                    }
                    Object object0 = iterator0.next();
                    if(!this.tryEmit(((Long)object0).longValue())) {
                        goto label_38;
                    }
                    return;
                }
                return;
            }
            throw new IllegalStateException("Request can\'t be negative! " + v);
        }

        public void requestRemaining(long v) {
        }

        void setConcatProducer(Producer producer0) {
        }

        private void subscribeBufferToObservable(Observable observable0) {

            class dji.thirdparty.rx.observables.AsyncOnSubscribe.AsyncOuterManager.1 extends Subscriber {
                long remaining;
                final BufferUntilSubscriber val$buffer;
                final long val$expected;

                dji.thirdparty.rx.observables.AsyncOnSubscribe.AsyncOuterManager.1(AsyncOuterManager asyncOnSubscribe$AsyncOuterManager0, long v, BufferUntilSubscriber bufferUntilSubscriber0) {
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


            class dji.thirdparty.rx.observables.AsyncOnSubscribe.AsyncOuterManager.2 implements Action0 {
                final Subscriber val$s;

                dji.thirdparty.rx.observables.AsyncOnSubscribe.AsyncOuterManager.2(AsyncOuterManager asyncOnSubscribe$AsyncOuterManager0, Subscriber subscriber0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action0
                public void call() {
                }
            }

        }

        boolean tryEmit(long v) {
            if(this.isUnsubscribed()) {
                this.cleanup();
                return true;
            }
            try {
                this.onNextCalled = false;
                this.expectedDelivery = v;
                this.nextIteration(v);
                if(!this.hasTerminated && !this.isUnsubscribed()) {
                    if(!this.onNextCalled) {
                        this.handleThrownError(new IllegalStateException("No events emitted!"));
                        return true;
                    }
                    return false;
                }
                this.cleanup();
            }
            catch(Throwable throwable0) {
                this.handleThrownError(throwable0);
            }
            return true;
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    static final class UnicastSubject extends Observable implements Observer {
        static final class State implements OnSubscribe {
            Subscriber subscriber;

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Subscriber)object0));
            }
        }

        private State state;

        protected UnicastSubject(State asyncOnSubscribe$UnicastSubject$State0) {
        }

        public static UnicastSubject create() {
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

    public final void call(Subscriber subscriber0) {

        class dji.thirdparty.rx.observables.AsyncOnSubscribe.6 extends Subscriber {
            final Subscriber val$actualSubscriber;
            final AsyncOuterManager val$outerProducer;

            dji.thirdparty.rx.observables.AsyncOnSubscribe.6(AsyncOnSubscribe asyncOnSubscribe0, Subscriber subscriber0, AsyncOuterManager asyncOnSubscribe$AsyncOuterManager0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                this.val$actualSubscriber.onNext(object0);
            }

            @Override  // dji.thirdparty.rx.Subscriber
            public void setProducer(Producer producer0) {
            }
        }


        class dji.thirdparty.rx.observables.AsyncOnSubscribe.7 implements Func1 {
            dji.thirdparty.rx.observables.AsyncOnSubscribe.7(AsyncOnSubscribe asyncOnSubscribe0) {
            }

            public Observable call(Observable observable0) {
                return observable0.onBackpressureBuffer();
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
        this.call(((Subscriber)object0));
    }

    public static AsyncOnSubscribe createSingleState(Func0 func00, Action3 action30) {

        final class dji.thirdparty.rx.observables.AsyncOnSubscribe.1 implements Func3 {
            final Action3 val$next;

            dji.thirdparty.rx.observables.AsyncOnSubscribe.1(Action3 action30) {
                this.val$next = action30;
                super();
            }

            public Object call(Object object0, Long long0, Observer observer0) {
                this.val$next.call(object0, long0, observer0);
                return object0;
            }

            @Override  // dji.thirdparty.rx.functions.Func3
            public Object call(Object object0, Object object1, Object object2) {
            }
        }

    }

    public static AsyncOnSubscribe createSingleState(Func0 func00, Action3 action30, Action1 action10) {

        final class dji.thirdparty.rx.observables.AsyncOnSubscribe.2 implements Func3 {
            final Action3 val$next;

            dji.thirdparty.rx.observables.AsyncOnSubscribe.2(Action3 action30) {
            }

            public Object call(Object object0, Long long0, Observer observer0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func3
            public Object call(Object object0, Object object1, Object object2) {
            }
        }

    }

    public static AsyncOnSubscribe createStateful(Func0 func00, Func3 func30) {
    }

    public static AsyncOnSubscribe createStateful(Func0 func00, Func3 func30, Action1 action10) {
    }

    public static AsyncOnSubscribe createStateless(Action2 action20) {

        final class dji.thirdparty.rx.observables.AsyncOnSubscribe.3 implements Func3 {
            final Action2 val$next;

            dji.thirdparty.rx.observables.AsyncOnSubscribe.3(Action2 action20) {
                this.val$next = action20;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Func3
            public Object call(Object object0, Object object1, Object object2) {
            }

            public Void call(Void void0, Long long0, Observer observer0) {
            }
        }

    }

    public static AsyncOnSubscribe createStateless(Action2 action20, Action0 action00) {
        return new AsyncOnSubscribeImpl(new Func3(action20) {
            final Action2 val$next;

            @Override  // dji.thirdparty.rx.functions.Func3
            public Object call(Object object0, Object object1, Object object2) {
            }

            public Void call(Void void0, Long long0, Observer observer0) {
            }
        }, new Action1(action00) {
            final Action0 val$onUnsubscribe;

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }

            public void call(Void void0) {
            }
        });
    }

    protected abstract Object generateState();

    protected abstract Object next(Object arg1, long arg2, Observer arg3);

    protected void onUnsubscribe(Object object0) {
    }
}

