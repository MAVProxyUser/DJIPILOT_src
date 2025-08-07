package dji.thirdparty.rx;

import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.exceptions.OnErrorNotImplementedException;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func0;
import dji.thirdparty.rx.functions.Func1;
import dji.thirdparty.rx.functions.Func2;
import dji.thirdparty.rx.functions.Func3;
import dji.thirdparty.rx.functions.Func4;
import dji.thirdparty.rx.functions.Func5;
import dji.thirdparty.rx.functions.Func6;
import dji.thirdparty.rx.functions.Func7;
import dji.thirdparty.rx.functions.Func8;
import dji.thirdparty.rx.functions.Func9;
import dji.thirdparty.rx.functions.FuncN;
import dji.thirdparty.rx.internal.operators.OnSubscribeToObservableFuture;
import dji.thirdparty.rx.internal.operators.OperatorMap;
import dji.thirdparty.rx.internal.operators.OperatorTimeout;
import dji.thirdparty.rx.internal.operators.SingleOperatorOnErrorResumeNext;
import dji.thirdparty.rx.internal.operators.SingleOperatorZip;
import dji.thirdparty.rx.internal.producers.SingleDelayedProducer;
import dji.thirdparty.rx.observers.SerializedSubscriber;
import dji.thirdparty.rx.plugins.RxJavaSingleExecutionHook;
import dji.thirdparty.rx.singles.BlockingSingle;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Single {
    public interface OnSubscribe extends Action1 {
    }

    public interface Transformer extends Func1 {
    }

    static RxJavaSingleExecutionHook hook;
    final dji.thirdparty.rx.Observable.OnSubscribe onSubscribe;

    static {
    }

    private Single(dji.thirdparty.rx.Observable.OnSubscribe observable$OnSubscribe0) {
    }

    protected Single(OnSubscribe single$OnSubscribe0) {

        class dji.thirdparty.rx.Single.1 implements dji.thirdparty.rx.Observable.OnSubscribe {
            final OnSubscribe val$f;

            dji.thirdparty.rx.Single.1(Single single0, OnSubscribe single$OnSubscribe0) {
            }

            public void call(Subscriber subscriber0) {

                class dji.thirdparty.rx.Single.1.1 extends SingleSubscriber {
                    final Subscriber val$child;
                    final SingleDelayedProducer val$producer;

                    dji.thirdparty.rx.Single.1.1(dji.thirdparty.rx.Single.1 single$10, SingleDelayedProducer singleDelayedProducer0, Subscriber subscriber0) {
                    }

                    @Override  // dji.thirdparty.rx.SingleSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.SingleSubscriber
                    public void onSuccess(Object object0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private static Observable asObservable(Single single0) {
    }

    public Single compose(Transformer single$Transformer0) {
        return (Single)single$Transformer0.call(this);
    }

    public static Observable concat(Single single0, Single single1) {
        return Observable.concat(Single.asObservable(single0), Single.asObservable(single1));
    }

    public static Observable concat(Single single0, Single single1, Single single2) {
        return Observable.concat(Single.asObservable(single0), Single.asObservable(single1), Single.asObservable(single2));
    }

    public static Observable concat(Single single0, Single single1, Single single2, Single single3) {
    }

    public static Observable concat(Single single0, Single single1, Single single2, Single single3, Single single4) {
        return Observable.concat(Single.asObservable(single0), Single.asObservable(single1), Single.asObservable(single2), Single.asObservable(single3), Single.asObservable(single4));
    }

    public static Observable concat(Single single0, Single single1, Single single2, Single single3, Single single4, Single single5) {
    }

    public static Observable concat(Single single0, Single single1, Single single2, Single single3, Single single4, Single single5, Single single6) {
    }

    public static Observable concat(Single single0, Single single1, Single single2, Single single3, Single single4, Single single5, Single single6, Single single7) {
    }

    public static Observable concat(Single single0, Single single1, Single single2, Single single3, Single single4, Single single5, Single single6, Single single7, Single single8) {
    }

    public final Observable concatWith(Single single0) {
    }

    public static Single create(OnSubscribe single$OnSubscribe0) {
    }

    public static Single defer(Callable callable0) {

        final class dji.thirdparty.rx.Single.25 implements OnSubscribe {
            final Callable val$singleFactory;

            dji.thirdparty.rx.Single.25(Callable callable0) {
            }

            public void call(SingleSubscriber singleSubscriber0) {
                Single single0;
                try {
                    single0 = (Single)this.val$singleFactory.call();
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    singleSubscriber0.onError(throwable0);
                    return;
                }
                single0.subscribe(singleSubscriber0);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((SingleSubscriber)object0));
            }
        }

    }

    public final Single delay(long v, TimeUnit timeUnit0) {
    }

    public final Single delay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Single delaySubscription(Observable observable0) {
    }

    public final Single doAfterTerminate(Action0 action00) {
    }

    public final Single doOnError(Action1 action10) {

        class dji.thirdparty.rx.Single.23 implements Observer {
            final Action1 val$onError;

            dji.thirdparty.rx.Single.23(Single single0, Action1 action10) {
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

    public final Single doOnSubscribe(Action0 action00) {
    }

    public final Single doOnSuccess(Action1 action10) {

        class dji.thirdparty.rx.Single.24 implements Observer {
            final Action1 val$onSuccess;

            dji.thirdparty.rx.Single.24(Action1 action10) {
                Single.this = single0;
                this.val$onSuccess = action10;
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

    public final Single doOnUnsubscribe(Action0 action00) {
    }

    public static Single error(Throwable throwable0) {

        final class dji.thirdparty.rx.Single.3 implements OnSubscribe {
            final Throwable val$exception;

            dji.thirdparty.rx.Single.3(Throwable throwable0) {
                this.val$exception = throwable0;
                super();
            }

            public void call(SingleSubscriber singleSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((SingleSubscriber)object0));
            }
        }

    }

    public final Single flatMap(Func1 func10) {
    }

    public final Observable flatMapObservable(Func1 func10) {
    }

    public static Single from(Future future0) {
        return new Single(OnSubscribeToObservableFuture.toObservableFuture(future0));
    }

    public static Single from(Future future0, long v, TimeUnit timeUnit0) {
        return new Single(OnSubscribeToObservableFuture.toObservableFuture(future0, v, timeUnit0));
    }

    public static Single from(Future future0, Scheduler scheduler0) {
        return new Single(OnSubscribeToObservableFuture.toObservableFuture(future0)).subscribeOn(scheduler0);
    }

    public static Single fromCallable(Callable callable0) {

        final class dji.thirdparty.rx.Single.4 implements OnSubscribe {
            final Callable val$func;

            dji.thirdparty.rx.Single.4(Callable callable0) {
            }

            public void call(SingleSubscriber singleSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    static Single[] iterableToArray(Iterable iterable0) {
    }

    public static Single just(Object object0) {
    }

    public final Single lift(Operator observable$Operator0) {

        class dji.thirdparty.rx.Single.2 implements dji.thirdparty.rx.Observable.OnSubscribe {
            final Operator val$lift;

            dji.thirdparty.rx.Single.2(Operator observable$Operator0) {
                Single.this = single0;
                this.val$lift = observable$Operator0;
                super();
            }

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public final Single map(Func1 func10) {
        return this.lift(new OperatorMap(func10));
    }

    public static Observable merge(Single single0, Single single1) {
        return Observable.merge(Single.asObservable(single0), Single.asObservable(single1));
    }

    public static Observable merge(Single single0, Single single1, Single single2) {
        return Observable.merge(Single.asObservable(single0), Single.asObservable(single1), Single.asObservable(single2));
    }

    public static Observable merge(Single single0, Single single1, Single single2, Single single3) {
    }

    public static Observable merge(Single single0, Single single1, Single single2, Single single3, Single single4) {
    }

    public static Observable merge(Single single0, Single single1, Single single2, Single single3, Single single4, Single single5) {
    }

    public static Observable merge(Single single0, Single single1, Single single2, Single single3, Single single4, Single single5, Single single6) {
    }

    public static Observable merge(Single single0, Single single1, Single single2, Single single3, Single single4, Single single5, Single single6, Single single7) {
        return Observable.merge(Single.asObservable(single0), Single.asObservable(single1), Single.asObservable(single2), Single.asObservable(single3), Single.asObservable(single4), Single.asObservable(single5), Single.asObservable(single6), Single.asObservable(single7));
    }

    public static Observable merge(Single single0, Single single1, Single single2, Single single3, Single single4, Single single5, Single single6, Single single7, Single single8) {
    }

    public static Single merge(Single single0) {

        final class dji.thirdparty.rx.Single.5 implements OnSubscribe {
            final Single val$source;

            dji.thirdparty.rx.Single.5(Single single0) {
            }

            public void call(SingleSubscriber singleSubscriber0) {
                dji.thirdparty.rx.Single.5.1 single$5$10 = new SingleSubscriber(singleSubscriber0) {
                    final SingleSubscriber val$child;

                    @Override  // dji.thirdparty.rx.SingleSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    public void onSuccess(Single single0) {
                    }

                    @Override  // dji.thirdparty.rx.SingleSubscriber
                    public void onSuccess(Object object0) {
                    }
                };
                this.val$source.subscribe(single$5$10);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public final Observable mergeWith(Single single0) {
        return Single.merge(this, single0);
    }

    private Single nest() {
    }

    public final Single observeOn(Scheduler scheduler0) {
    }

    public final Single onErrorResumeNext(Single single0) {
        return new Single(SingleOperatorOnErrorResumeNext.withOther(this, single0));
    }

    public final Single onErrorResumeNext(Func1 func10) {
    }

    public final Single onErrorReturn(Func1 func10) {
    }

    public final Single retry() {
        return this.toObservable().retry().toSingle();
    }

    public final Single retry(long v) {
    }

    public final Single retry(Func2 func20) {
        return this.toObservable().retry(func20).toSingle();
    }

    public final Single retryWhen(Func1 func10) {
        return this.toObservable().retryWhen(func10).toSingle();
    }

    public final Subscription subscribe() {

        class dji.thirdparty.rx.Single.14 extends Subscriber {
            dji.thirdparty.rx.Single.14(Single single0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onError(Throwable throwable0) {
                throw new OnErrorNotImplementedException(throwable0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onNext(Object object0) {
            }
        }

    }

    public final Subscription subscribe(Observer observer0) {

        class dji.thirdparty.rx.Single.17 extends SingleSubscriber {
            final Observer val$observer;

            dji.thirdparty.rx.Single.17(Single single0, Observer observer0) {
            }

            @Override  // dji.thirdparty.rx.SingleSubscriber
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.SingleSubscriber
            public void onSuccess(Object object0) {
            }
        }

    }

    public final Subscription subscribe(SingleSubscriber singleSubscriber0) {

        class dji.thirdparty.rx.Single.18 extends Subscriber {
            final SingleSubscriber val$te;

            dji.thirdparty.rx.Single.18(Single single0, SingleSubscriber singleSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                this.val$te.onSuccess(object0);
            }
        }

    }

    public final Subscription subscribe(Subscriber subscriber0) {
    }

    public final Subscription subscribe(Action1 action10) {

        class dji.thirdparty.rx.Single.15 extends Subscriber {
            final Action1 val$onSuccess;

            dji.thirdparty.rx.Single.15(Single single0, Action1 action10) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onError(Throwable throwable0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onNext(Object object0) {
            }
        }

    }

    public final Subscription subscribe(Action1 action10, Action1 action11) {
        if(action10 != null) {
            if(action11 != null) {
                return this.subscribe(new Subscriber(action11, action10) {
                    final Action1 val$onError;
                    final Action1 val$onSuccess;

                    @Override  // dji.thirdparty.rx.Observer
                    public final void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public final void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public final void onNext(Object object0) {
                    }
                });
            }
            throw new IllegalArgumentException("onError can not be null");
        }
        throw new IllegalArgumentException("onSuccess can not be null");
    }

    public final Single subscribeOn(Scheduler scheduler0) {

        class dji.thirdparty.rx.Single.19 implements OnSubscribe {
            final Scheduler val$scheduler;

            dji.thirdparty.rx.Single.19(Single single0, Scheduler scheduler0) {
            }

            public void call(SingleSubscriber singleSubscriber0) {
                Worker scheduler$Worker0 = this.val$scheduler.createWorker();
                singleSubscriber0.add(scheduler$Worker0);
                scheduler$Worker0.schedule(new Action0(singleSubscriber0, scheduler$Worker0) {
                    final SingleSubscriber val$t;
                    final Worker val$w;

                    @Override  // dji.thirdparty.rx.functions.Action0
                    public void call() {

                        class dji.thirdparty.rx.Single.19.1.1 extends SingleSubscriber {
                            dji.thirdparty.rx.Single.19.1.1(dji.thirdparty.rx.Single.19.1 single$19$10) {
                            }

                            @Override  // dji.thirdparty.rx.SingleSubscriber
                            public void onError(Throwable throwable0) {
                            }

                            @Override  // dji.thirdparty.rx.SingleSubscriber
                            public void onSuccess(Object object0) {
                            }
                        }

                    }
                });
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((SingleSubscriber)object0));
            }
        }

    }

    public final Single takeUntil(Completable completable0) {

        class dji.thirdparty.rx.Single.20 implements Operator {
            final Completable val$other;

            dji.thirdparty.rx.Single.20(Completable completable0) {
                Single.this = single0;
                this.val$other = completable0;
                super();
            }

            public Subscriber call(Subscriber subscriber0) {
                SerializedSubscriber serializedSubscriber0 = new SerializedSubscriber(subscriber0, false);
                Subscriber subscriber1 = new Subscriber(serializedSubscriber0, false, serializedSubscriber0) {
                    final Subscriber val$serial;

                    {
                        dji.thirdparty.rx.Single.20.this = single$200;
                        this.val$serial = subscriber1;
                        super(subscriber0, z);
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onNext(Object object0) {
                        this.val$serial.onNext(object0);
                    }
                };
                dji.thirdparty.rx.Single.20.2 single$20$20 = new CompletableSubscriber(subscriber1, serializedSubscriber0) {
                    final Subscriber val$main;
                    final Subscriber val$serial;

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.Completable$CompletableSubscriber
                    public void onSubscribe(Subscription subscription0) {
                    }
                };
                serializedSubscriber0.add(subscriber1);
                subscriber0.add(serializedSubscriber0);
                this.val$other.subscribe(single$20$20);
                return subscriber1;
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
                return this.call(((Subscriber)object0));
            }
        }

    }

    public final Single takeUntil(Observable observable0) {

        class dji.thirdparty.rx.Single.21 implements Operator {
            final Observable val$other;

            dji.thirdparty.rx.Single.21(Single single0, Observable observable0) {
            }

            public Subscriber call(Subscriber subscriber0) {

                class dji.thirdparty.rx.Single.21.1 extends Subscriber {
                    final Subscriber val$serial;

                    dji.thirdparty.rx.Single.21.1(dji.thirdparty.rx.Single.21 single$210, Subscriber subscriber0, boolean z, Subscriber subscriber1) {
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


                class dji.thirdparty.rx.Single.21.2 extends Subscriber {
                    final Subscriber val$main;

                    dji.thirdparty.rx.Single.21.2(Subscriber subscriber0) {
                        dji.thirdparty.rx.Single.21.this = single$210;
                        this.val$main = subscriber0;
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

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
                return this.call(((Subscriber)object0));
            }
        }

    }

    public final Single takeUntil(Single single0) {

        class dji.thirdparty.rx.Single.22 implements Operator {
            final Single val$other;

            dji.thirdparty.rx.Single.22(Single single0, Single single1) {
            }

            public Subscriber call(Subscriber subscriber0) {

                class dji.thirdparty.rx.Single.22.1 extends Subscriber {
                    final Subscriber val$serial;

                    dji.thirdparty.rx.Single.22.1(dji.thirdparty.rx.Single.22 single$220, Subscriber subscriber0, boolean z, Subscriber subscriber1) {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onCompleted() {
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onError(Throwable throwable0) {
                        try {
                            this.val$serial.onError(throwable0);
                        }
                        catch(Throwable throwable1) {
                            this.val$serial.unsubscribe();
                            throw throwable1;
                        }
                        this.val$serial.unsubscribe();
                    }

                    @Override  // dji.thirdparty.rx.Observer
                    public void onNext(Object object0) {
                    }
                }


                class dji.thirdparty.rx.Single.22.2 extends SingleSubscriber {
                    final Subscriber val$main;

                    dji.thirdparty.rx.Single.22.2(dji.thirdparty.rx.Single.22 single$220, Subscriber subscriber0) {
                    }

                    @Override  // dji.thirdparty.rx.SingleSubscriber
                    public void onError(Throwable throwable0) {
                    }

                    @Override  // dji.thirdparty.rx.SingleSubscriber
                    public void onSuccess(Object object0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
                return this.call(((Subscriber)object0));
            }
        }

    }

    public final Single timeout(long v, TimeUnit timeUnit0) {
    }

    public final Single timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Single timeout(long v, TimeUnit timeUnit0, Single single0) {
    }

    public final Single timeout(long v, TimeUnit timeUnit0, Single single0, Scheduler scheduler0) {
        if(single0 == null) {
            single0 = Single.error(new TimeoutException());
        }
        return this.lift(new OperatorTimeout(v, timeUnit0, Single.asObservable(single0), scheduler0));
    }

    public final BlockingSingle toBlocking() {
    }

    public final Observable toObservable() {
        return Single.asObservable(this);
    }

    public final Subscription unsafeSubscribe(Subscriber subscriber0) {
    }

    public static Single using(Func0 func00, Func1 func10, Action1 action10) {
        return Single.using(func00, func10, action10, false);
    }

    public static Single using(Func0 func00, Func1 func10, Action1 action10, boolean z) {
    }

    public static Single zip(Single single0, Single single1, Single single2, Single single3, Single single4, Single single5, Single single6, Single single7, Single single8, Func9 func90) {
        return SingleOperatorZip.zip(new Single[]{single0, single1, single2, single3, single4, single5, single6, single7, single8}, new FuncN(func90) {
            final Func9 val$zipFunction;

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        });
    }

    public static Single zip(Single single0, Single single1, Single single2, Single single3, Single single4, Single single5, Single single6, Single single7, Func8 func80) {

        final class dji.thirdparty.rx.Single.12 implements FuncN {
            final Func8 val$zipFunction;

            dji.thirdparty.rx.Single.12(Func8 func80) {
                this.val$zipFunction = func80;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        }

    }

    public static Single zip(Single single0, Single single1, Single single2, Single single3, Single single4, Single single5, Single single6, Func7 func70) {

        final class dji.thirdparty.rx.Single.11 implements FuncN {
            final Func7 val$zipFunction;

            dji.thirdparty.rx.Single.11(Func7 func70) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
                return this.val$zipFunction.call(arr_object[0], arr_object[1], arr_object[2], arr_object[3], arr_object[4], arr_object[5], arr_object[6]);
            }
        }

    }

    public static Single zip(Single single0, Single single1, Single single2, Single single3, Single single4, Single single5, Func6 func60) {

        final class dji.thirdparty.rx.Single.10 implements FuncN {
            final Func6 val$zipFunction;

            dji.thirdparty.rx.Single.10(Func6 func60) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        }

    }

    public static Single zip(Single single0, Single single1, Single single2, Single single3, Single single4, Func5 func50) {

        final class dji.thirdparty.rx.Single.9 implements FuncN {
            final Func5 val$zipFunction;

            dji.thirdparty.rx.Single.9(Func5 func50) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        }

    }

    public static Single zip(Single single0, Single single1, Single single2, Single single3, Func4 func40) {
        return SingleOperatorZip.zip(new Single[]{single0, single1, single2, single3}, new FuncN(func40) {
            final Func4 val$zipFunction;

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        });
    }

    public static Single zip(Single single0, Single single1, Single single2, Func3 func30) {

        final class dji.thirdparty.rx.Single.7 implements FuncN {
            final Func3 val$zipFunction;

            dji.thirdparty.rx.Single.7(Func3 func30) {
                this.val$zipFunction = func30;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        }

    }

    public static Single zip(Single single0, Single single1, Func2 func20) {

        final class dji.thirdparty.rx.Single.6 implements FuncN {
            final Func2 val$zipFunction;

            dji.thirdparty.rx.Single.6(Func2 func20) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        }

    }

    public static Single zip(Iterable iterable0, FuncN funcN0) {
    }

    public final Single zipWith(Single single0, Func2 func20) {
        return Single.zip(this, single0, func20);
    }
}

