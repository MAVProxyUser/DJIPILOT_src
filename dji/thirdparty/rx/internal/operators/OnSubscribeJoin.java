package dji.thirdparty.rx.internal.operators;

import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.functions.Func2;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.thirdparty.rx.subscriptions.SerialSubscription;
import java.util.ArrayList;
import java.util.Map.Entry;
import java.util.Map;

public final class OnSubscribeJoin implements OnSubscribe {
    final class ResultSink {
        final class LeftSubscriber extends Subscriber {
            final class LeftDurationSubscriber extends Subscriber {
                final int id;
                boolean once;

                public LeftDurationSubscriber(LeftSubscriber onSubscribeJoin$ResultSink$LeftSubscriber0, int v) {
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

            protected void expire(int v, Subscription subscription0) {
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

        final class RightSubscriber extends Subscriber {
            final class RightDurationSubscriber extends Subscriber {
                final int id;
                boolean once;

                public RightDurationSubscriber(RightSubscriber onSubscribeJoin$ResultSink$RightSubscriber0, int v) {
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

            RightSubscriber(ResultSink onSubscribeJoin$ResultSink0) {
            }

            void expire(int v, Subscription subscription0) {
                Object object0 = ResultSink.this.guard;
                synchronized(object0) {
                    int v1 = ResultSink.this.rightMap.remove(Integer.valueOf(v)) == null || !ResultSink.this.rightMap.isEmpty() || !ResultSink.this.rightDone ? 0 : 1;
                }
                if(v1 != 0) {
                    ResultSink.this.subscriber.onCompleted();
                    ResultSink.this.subscriber.unsubscribe();
                    return;
                }
                ResultSink.this.group.remove(subscription0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                Object object2;
                ArrayList arrayList0;
                int v;
                Object object1 = ResultSink.this.guard;
                synchronized(object1) {
                    v = ResultSink.this.rightId;
                    ResultSink.this.rightId = v + 1;
                    ResultSink.this.rightMap.put(Integer.valueOf(v), object0);
                    int v1 = ResultSink.this.leftId;
                }
                SerialSubscription serialSubscription0 = new SerialSubscription();
                ResultSink.this.group.add(serialSubscription0);
                try {
                    Observable observable0 = (Observable)OnSubscribeJoin.this.rightDurationSelector.call(object0);
                    RightDurationSubscriber onSubscribeJoin$ResultSink$RightSubscriber$RightDurationSubscriber0 = new RightDurationSubscriber(this, v);
                    ResultSink.this.group.add(onSubscribeJoin$ResultSink$RightSubscriber$RightDurationSubscriber0);
                    observable0.unsafeSubscribe(onSubscribeJoin$ResultSink$RightSubscriber$RightDurationSubscriber0);
                    arrayList0 = new ArrayList();
                    object2 = ResultSink.this.guard;
                    __monitor_enter(object2);
                }
                catch(Throwable throwable1) {
                    goto label_39;
                }
                try {
                    for(Object object3: ResultSink.this.leftMap.entrySet()) {
                        Map.Entry map$Entry0 = (Map.Entry)object3;
                        if(((int)(((Integer)map$Entry0.getKey()))) >= v1) {
                            continue;
                        }
                        arrayList0.add(map$Entry0.getValue());
                    }
                    __monitor_exit(object2);
                    goto label_32;
                label_30:
                    __monitor_exit(object2);
                }
                catch(Throwable throwable2) {
                    goto label_30;
                }
                try {
                    throw throwable2;
                label_32:
                    for(Object object4: arrayList0) {
                        Object object5 = OnSubscribeJoin.this.resultSelector.call(object4, object0);
                        ResultSink.this.subscriber.onNext(object5);
                    }
                }
                catch(Throwable throwable1) {
                label_39:
                    Exceptions.throwOrReport(throwable1, this);
                }
            }
        }

        final CompositeSubscription group;
        final Object guard;
        boolean leftDone;
        int leftId;
        final Map leftMap;
        boolean rightDone;
        int rightId;
        final Map rightMap;
        final Subscriber subscriber;

        public ResultSink(OnSubscribeJoin onSubscribeJoin0, Subscriber subscriber0) {
        }

        public void run() {
            this.subscriber.add(this.group);
            LeftSubscriber onSubscribeJoin$ResultSink$LeftSubscriber0 = new LeftSubscriber(this);
            RightSubscriber onSubscribeJoin$ResultSink$RightSubscriber0 = new RightSubscriber(this);
            this.group.add(onSubscribeJoin$ResultSink$LeftSubscriber0);
            this.group.add(onSubscribeJoin$ResultSink$RightSubscriber0);
            OnSubscribeJoin.this.left.unsafeSubscribe(onSubscribeJoin$ResultSink$LeftSubscriber0);
            OnSubscribeJoin.this.right.unsafeSubscribe(onSubscribeJoin$ResultSink$RightSubscriber0);
        }
    }

    final Observable left;
    final Func1 leftDurationSelector;
    final Func2 resultSelector;
    final Observable right;
    final Func1 rightDurationSelector;

    public OnSubscribeJoin(Observable observable0, Observable observable1, Func1 func10, Func1 func11, Func2 func20) {
        this.left = observable0;
        this.right = observable1;
        this.leftDurationSelector = func10;
        this.rightDurationSelector = func11;
        this.resultSelector = func20;
    }

    public void call(Subscriber subscriber0) {
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public void call(Object object0) {
        this.call(((Subscriber)object0));
    }
}

