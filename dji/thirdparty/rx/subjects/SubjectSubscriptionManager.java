package dji.thirdparty.rx.subjects;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Actions;
import dji.thirdparty.rx.internal.operators.NotificationLite;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

final class SubjectSubscriptionManager extends AtomicReference implements OnSubscribe {
    public static final class State {
        static final State EMPTY;
        static final SubjectObserver[] NO_OBSERVERS;
        static final State TERMINATED;
        final SubjectObserver[] observers;
        final boolean terminated;

        static {
            State.NO_OBSERVERS = new SubjectObserver[0];
            State.TERMINATED = new State(true, State.NO_OBSERVERS);
            State.EMPTY = new State(false, State.NO_OBSERVERS);
        }

        public State(boolean z, SubjectObserver[] arr_subjectSubscriptionManager$SubjectObserver) {
        }

        public State add(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
        }

        public State remove(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
            SubjectObserver[] arr_subjectSubscriptionManager$SubjectObserver = this.observers;
            if(arr_subjectSubscriptionManager$SubjectObserver.length == 1 && arr_subjectSubscriptionManager$SubjectObserver[0] == subjectSubscriptionManager$SubjectObserver0) {
                return State.EMPTY;
            }
            if(arr_subjectSubscriptionManager$SubjectObserver.length == 0) {
                return this;
            }
            SubjectObserver[] arr_subjectSubscriptionManager$SubjectObserver1 = new SubjectObserver[arr_subjectSubscriptionManager$SubjectObserver.length - 1];
            int v1 = 0;
            for(int v = 0; v < arr_subjectSubscriptionManager$SubjectObserver.length; ++v) {
                SubjectObserver subjectSubscriptionManager$SubjectObserver1 = arr_subjectSubscriptionManager$SubjectObserver[v];
                if(subjectSubscriptionManager$SubjectObserver1 != subjectSubscriptionManager$SubjectObserver0) {
                    if(v1 == arr_subjectSubscriptionManager$SubjectObserver.length - 1) {
                        return this;
                    }
                    arr_subjectSubscriptionManager$SubjectObserver1[v1] = subjectSubscriptionManager$SubjectObserver1;
                    ++v1;
                }
            }
            if(v1 == 0) {
                return State.EMPTY;
            }
            if(v1 < arr_subjectSubscriptionManager$SubjectObserver.length - 1) {
                SubjectObserver[] arr_subjectSubscriptionManager$SubjectObserver2 = new SubjectObserver[v1];
                System.arraycopy(arr_subjectSubscriptionManager$SubjectObserver1, 0, arr_subjectSubscriptionManager$SubjectObserver2, 0, v1);
                return new State(this.terminated, arr_subjectSubscriptionManager$SubjectObserver2);
            }
            return new State(this.terminated, arr_subjectSubscriptionManager$SubjectObserver1);
        }
    }

    public static final class SubjectObserver implements Observer {
        final Subscriber actual;
        protected volatile boolean caughtUp;
        boolean emitting;
        boolean fastPath;
        boolean first;
        private volatile Object index;
        List queue;

        public SubjectObserver(Subscriber subscriber0) {
        }

        protected void accept(Object object0, NotificationLite notificationLite0) {
        }

        protected void emitFirst(Object object0, NotificationLite notificationLite0) {
        }

        protected void emitLoop(List list0, Object object0, NotificationLite notificationLite0) {
        }

        protected void emitNext(Object object0, NotificationLite notificationLite0) {
        }

        protected Observer getActual() {
        }

        public Object index() {
        }

        public void index(Object object0) {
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

    boolean active;
    volatile Object latest;
    public final NotificationLite nl;
    Action1 onAdded;
    Action1 onStart;
    Action1 onTerminated;

    public SubjectSubscriptionManager() {
        super(State.EMPTY);
        this.active = true;
        this.onStart = Actions.empty();
        this.onAdded = Actions.empty();
        this.onTerminated = Actions.empty();
        this.nl = NotificationLite.instance();
    }

    boolean add(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
    }

    void addUnsubscriber(Subscriber subscriber0, SubjectObserver subjectSubscriptionManager$SubjectObserver0) {

        class dji.thirdparty.rx.subjects.SubjectSubscriptionManager.1 implements Action0 {
            final SubjectObserver val$bo;

            dji.thirdparty.rx.subjects.SubjectSubscriptionManager.1(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
                SubjectSubscriptionManager.this = subjectSubscriptionManager0;
                this.val$bo = subjectSubscriptionManager$SubjectObserver0;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
                SubjectSubscriptionManager.this.remove(this.val$bo);
            }
        }

    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }

    Object getLatest() {
    }

    SubjectObserver[] next(Object object0) {
    }

    SubjectObserver[] observers() {
    }

    void remove(SubjectObserver subjectSubscriptionManager$SubjectObserver0) {
        do {
            State subjectSubscriptionManager$State0 = (State)this.get();
            if(subjectSubscriptionManager$State0.terminated) {
                return;
            }
            State subjectSubscriptionManager$State1 = subjectSubscriptionManager$State0.remove(subjectSubscriptionManager$SubjectObserver0);
        }
        while(subjectSubscriptionManager$State1 != subjectSubscriptionManager$State0 && !this.compareAndSet(subjectSubscriptionManager$State0, subjectSubscriptionManager$State1));
    }

    void setLatest(Object object0) {
    }

    SubjectObserver[] terminate(Object object0) {
    }
}

