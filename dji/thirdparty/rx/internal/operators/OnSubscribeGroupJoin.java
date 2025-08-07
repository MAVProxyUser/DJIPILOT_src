package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.functions.Func2;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.thirdparty.rx.subscriptions.RefCountSubscription;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class OnSubscribeGroupJoin implements OnSubscribe {
    final class ResultManager implements Subscription {
        final class LeftDurationObserver extends Subscriber {
            final int id;
            boolean once;

            public LeftDurationObserver(ResultManager onSubscribeGroupJoin$ResultManager0, int v) {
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

        final class LeftObserver extends Subscriber {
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

        final class RightDurationObserver extends Subscriber {
            final int id;
            boolean once;

            public RightDurationObserver(int v) {
                this.once = true;
                this.id = v;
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

        final class RightObserver extends Subscriber {
            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                ArrayList arrayList0;
                Object object2;
                int v;
                Object object1;
                try {
                    object1 = ResultManager.this.guard;
                    __monitor_enter(object1);
                }
                catch(Throwable throwable0) {
                    goto label_28;
                }
                try {
                    v = ResultManager.this.rightIds;
                    ResultManager.this.rightIds = v + 1;
                    ResultManager.this.rightMap.put(Integer.valueOf(v), object0);
                    __monitor_exit(object1);
                    goto label_10;
                label_8:
                    __monitor_exit(object1);
                }
                catch(Throwable throwable1) {
                    goto label_8;
                }
                try {
                    throw throwable1;
                label_10:
                    Observable observable0 = (Observable)OnSubscribeGroupJoin.this.rightDuration.call(object0);
                    RightDurationObserver onSubscribeGroupJoin$ResultManager$RightDurationObserver0 = new RightDurationObserver(ResultManager.this, v);
                    ResultManager.this.group.add(onSubscribeGroupJoin$ResultManager$RightDurationObserver0);
                    observable0.unsafeSubscribe(onSubscribeGroupJoin$ResultManager$RightDurationObserver0);
                    object2 = ResultManager.this.guard;
                    __monitor_enter(object2);
                }
                catch(Throwable throwable0) {
                    goto label_28;
                }
                try {
                    arrayList0 = new ArrayList(ResultManager.this.leftMap.values());
                    __monitor_exit(object2);
                    goto label_22;
                label_20:
                    __monitor_exit(object2);
                }
                catch(Throwable throwable2) {
                    goto label_20;
                }
                try {
                    throw throwable2;
                label_22:
                    Iterator iterator0 = arrayList0.iterator();
                    while(true) {
                        if(!iterator0.hasNext()) {
                            return;
                        }
                        Object object3 = iterator0.next();
                        ((Observer)object3).onNext(object0);
                    }
                }
                catch(Throwable throwable0) {
                }
            label_28:
                Exceptions.throwOrReport(throwable0, this);
            }
        }

        final RefCountSubscription cancel;
        final CompositeSubscription group;
        final Object guard;
        boolean leftDone;
        int leftIds;
        final Map leftMap;
        boolean rightDone;
        int rightIds;
        final Map rightMap;
        final Subscriber subscriber;

        public ResultManager(Subscriber subscriber0) {
            this.guard = new Object();
            this.leftMap = new HashMap();
            this.rightMap = new HashMap();
            this.subscriber = subscriber0;
            this.group = new CompositeSubscription();
            this.cancel = new RefCountSubscription(this.group);
        }

        void complete(List list0) {
        }

        void errorAll(Throwable throwable0) {
        }

        void errorMain(Throwable throwable0) {
        }

        public void init() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public boolean isUnsubscribed() {
        }

        @Override  // dji.thirdparty.rx.Subscription
        public void unsubscribe() {
        }
    }

    static final class WindowObservableFunc implements OnSubscribe {
        final class WindowSubscriber extends Subscriber {
            private final Subscription ref;
            final Subscriber subscriber;

            public WindowSubscriber(Subscriber subscriber0, Subscription subscription0) {
                super(subscriber0);
                this.subscriber = subscriber0;
                this.ref = subscription0;
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                this.subscriber.onNext(object0);
            }
        }

        final RefCountSubscription refCount;
        final Observable underlying;

        public WindowObservableFunc(Observable observable0, RefCountSubscription refCountSubscription0) {
        }

        public void call(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
        }
    }

    protected final Observable left;
    protected final Func1 leftDuration;
    protected final Func2 resultSelector;
    protected final Observable right;
    protected final Func1 rightDuration;

    public OnSubscribeGroupJoin(Observable observable0, Observable observable1, Func1 func10, Func1 func11, Func2 func20) {
        this.left = observable0;
        this.right = observable1;
        this.leftDuration = func10;
        this.rightDuration = func11;
        this.resultSelector = func20;
    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
    }
}

