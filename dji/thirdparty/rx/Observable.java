package dji.thirdparty.rx;

import dji.thirdparty.rx.exceptions.Exceptions;
import dji.thirdparty.rx.functions.Action0;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Action2;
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
import dji.thirdparty.rx.functions.Functions;
import dji.thirdparty.rx.internal.operators.OnSubscribeAmb;
import dji.thirdparty.rx.internal.operators.OnSubscribeCombineLatest;
import dji.thirdparty.rx.internal.operators.OnSubscribeDelaySubscription;
import dji.thirdparty.rx.internal.operators.OnSubscribeDelaySubscriptionOther;
import dji.thirdparty.rx.internal.operators.OnSubscribeDelaySubscriptionWithSelector;
import dji.thirdparty.rx.internal.operators.OnSubscribeFromIterable;
import dji.thirdparty.rx.internal.operators.OnSubscribeRange;
import dji.thirdparty.rx.internal.operators.OnSubscribeRedo;
import dji.thirdparty.rx.internal.operators.OnSubscribeTimerOnce;
import dji.thirdparty.rx.internal.operators.OnSubscribeToObservableFuture;
import dji.thirdparty.rx.internal.operators.OperatorAny;
import dji.thirdparty.rx.internal.operators.OperatorBufferWithStartEndObservable;
import dji.thirdparty.rx.internal.operators.OperatorDebounceWithSelector;
import dji.thirdparty.rx.internal.operators.OperatorDebounceWithTime;
import dji.thirdparty.rx.internal.operators.OperatorDematerialize;
import dji.thirdparty.rx.internal.operators.OperatorDoOnRequest;
import dji.thirdparty.rx.internal.operators.OperatorDoOnSubscribe;
import dji.thirdparty.rx.internal.operators.OperatorEagerConcatMap;
import dji.thirdparty.rx.internal.operators.OperatorGroupBy;
import dji.thirdparty.rx.internal.operators.OperatorMapPair;
import dji.thirdparty.rx.internal.operators.OperatorMerge;
import dji.thirdparty.rx.internal.operators.OperatorOnErrorResumeNextViaFunction;
import dji.thirdparty.rx.internal.operators.OperatorPublish;
import dji.thirdparty.rx.internal.operators.OperatorReplay;
import dji.thirdparty.rx.internal.operators.OperatorSkip;
import dji.thirdparty.rx.internal.operators.OperatorSkipUntil;
import dji.thirdparty.rx.internal.operators.OperatorSwitch;
import dji.thirdparty.rx.internal.operators.OperatorTake;
import dji.thirdparty.rx.internal.operators.OperatorTakeUntilPredicate;
import dji.thirdparty.rx.internal.operators.OperatorTimestamp;
import dji.thirdparty.rx.internal.operators.OperatorToObservableSortedList;
import dji.thirdparty.rx.internal.operators.OperatorZip;
import dji.thirdparty.rx.internal.util.RxRingBuffer;
import dji.thirdparty.rx.internal.util.UtilityFunctions;
import dji.thirdparty.rx.observables.AsyncOnSubscribe;
import dji.thirdparty.rx.observables.BlockingObservable;
import dji.thirdparty.rx.observables.ConnectableObservable;
import dji.thirdparty.rx.observables.SyncOnSubscribe;
import dji.thirdparty.rx.observers.SafeSubscriber;
import dji.thirdparty.rx.plugins.RxJavaObservableExecutionHook;
import dji.thirdparty.rx.plugins.RxJavaPlugins;
import dji.thirdparty.rx.schedulers.Schedulers;
import dji.thirdparty.rx.subscriptions.Subscriptions;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class Observable {
    static final class CountHolder {
        static final Func2 INSTANCE;

        static {
        }

        final class dji.thirdparty.rx.Observable.CountHolder.1 implements Func2 {
            public final Integer call(Integer integer0, Object object0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func2
            public Object call(Object object0, Object object1) {
                return this.call(((Integer)object0), object1);
            }
        }

    }

    static final class CountLongHolder {
        static final Func2 INSTANCE;

        static {
            CountLongHolder.INSTANCE = new Func2() {
                public final Long call(Long long0, Object object0) {
                }

                @Override  // dji.thirdparty.rx.functions.Func2
                public Object call(Object object0, Object object1) {
                }
            };
        }
    }

    static final class EmptyHolder {
        static final Observable INSTANCE;

        static {
        }

        final class dji.thirdparty.rx.Observable.EmptyHolder.1 implements OnSubscribe {
            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    static class HolderAnyForEmpty {
        static final OperatorAny INSTANCE;

        static {
        }
    }

    static class NeverObservable extends Observable {
        static class Holder {
            static final NeverObservable INSTANCE;

            static {
            }
        }

        static NeverObservable instance() {
            return Holder.INSTANCE;
        }
    }

    public interface OnSubscribe extends Action1 {
    }

    public interface Operator extends Func1 {
    }

    static class ThrowObservable extends Observable {
        public ThrowObservable(Throwable throwable0) {

            class dji.thirdparty.rx.Observable.ThrowObservable.1 implements OnSubscribe {
                final Throwable val$exception;

                dji.thirdparty.rx.Observable.ThrowObservable.1(Throwable throwable0) {
                }

                public void call(Subscriber subscriber0) {
                }

                @Override  // dji.thirdparty.rx.functions.Action1
                public void call(Object object0) {
                }
            }

        }
    }

    public interface Transformer extends Func1 {
    }

    static final RxJavaObservableExecutionHook hook;
    final OnSubscribe onSubscribe;

    static {
        Observable.hook = RxJavaPlugins.getInstance().getObservableExecutionHook();
    }

    protected Observable(OnSubscribe observable$OnSubscribe0) {
        this.onSubscribe = observable$OnSubscribe0;
    }

    static Subscription access$000(Subscriber subscriber0, Observable observable0) {
    }

    public final Observable all(Func1 func10) {
    }

    public static Observable amb(Observable observable0, Observable observable1) {
        return Observable.create(OnSubscribeAmb.amb(observable0, observable1));
    }

    public static Observable amb(Observable observable0, Observable observable1, Observable observable2) {
    }

    public static Observable amb(Observable observable0, Observable observable1, Observable observable2, Observable observable3) {
        return Observable.create(OnSubscribeAmb.amb(observable0, observable1, observable2, observable3));
    }

    public static Observable amb(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4) {
        return Observable.create(OnSubscribeAmb.amb(observable0, observable1, observable2, observable3, observable4));
    }

    public static Observable amb(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5) {
    }

    public static Observable amb(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6) {
        return Observable.create(OnSubscribeAmb.amb(observable0, observable1, observable2, observable3, observable4, observable5, observable6));
    }

    public static Observable amb(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7) {
    }

    public static Observable amb(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7, Observable observable8) {
    }

    public static Observable amb(Iterable iterable0) {
    }

    public final Observable ambWith(Observable observable0) {
    }

    public final Observable asObservable() {
    }

    public final Observable buffer(int v) {
        return this.buffer(v, v);
    }

    public final Observable buffer(int v, int v1) {
    }

    public final Observable buffer(long v, long v1, TimeUnit timeUnit0) {
    }

    public final Observable buffer(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable buffer(long v, TimeUnit timeUnit0) {
    }

    public final Observable buffer(long v, TimeUnit timeUnit0, int v1) {
    }

    public final Observable buffer(long v, TimeUnit timeUnit0, int v1, Scheduler scheduler0) {
    }

    public final Observable buffer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable buffer(Observable observable0) {
    }

    public final Observable buffer(Observable observable0, int v) {
    }

    public final Observable buffer(Observable observable0, Func1 func10) {
        return this.lift(new OperatorBufferWithStartEndObservable(observable0, func10));
    }

    public final Observable buffer(Func0 func00) {
    }

    public final Observable cache() {
    }

    @Deprecated
    public final Observable cache(int v) {
        return this.cacheWithInitialCapacity(v);
    }

    public final Observable cacheWithInitialCapacity(int v) {
    }

    public final Observable cast(Class class0) {
    }

    public final Observable collect(Func0 func00, Action2 action20) {

        class dji.thirdparty.rx.Observable.5 implements Func2 {
            final Action2 val$collector;

            dji.thirdparty.rx.Observable.5(Observable observable0, Action2 action20) {
            }

            @Override  // dji.thirdparty.rx.functions.Func2
            public final Object call(Object object0, Object object1) {
                this.val$collector.call(object0, object1);
                return object0;
            }
        }

    }

    public static Observable combineLatest(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7, Observable observable8, Func9 func90) {
    }

    public static Observable combineLatest(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7, Func8 func80) {
        return Observable.combineLatest(Arrays.asList(new Observable[]{observable0, observable1, observable2, observable3, observable4, observable5, observable6, observable7}), Functions.fromFunc(func80));
    }

    public static Observable combineLatest(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Func7 func70) {
    }

    public static Observable combineLatest(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Func6 func60) {
        return Observable.combineLatest(Arrays.asList(new Observable[]{observable0, observable1, observable2, observable3, observable4, observable5}), Functions.fromFunc(func60));
    }

    public static Observable combineLatest(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Func5 func50) {
        return Observable.combineLatest(Arrays.asList(new Observable[]{observable0, observable1, observable2, observable3, observable4}), Functions.fromFunc(func50));
    }

    public static Observable combineLatest(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Func4 func40) {
    }

    public static Observable combineLatest(Observable observable0, Observable observable1, Observable observable2, Func3 func30) {
    }

    public static Observable combineLatest(Observable observable0, Observable observable1, Func2 func20) {
        return Observable.combineLatest(Arrays.asList(new Observable[]{observable0, observable1}), Functions.fromFunc(func20));
    }

    public static Observable combineLatest(Iterable iterable0, FuncN funcN0) {
    }

    public static Observable combineLatest(List list0, FuncN funcN0) {
    }

    public static Observable combineLatestDelayError(Iterable iterable0, FuncN funcN0) {
        return Observable.create(new OnSubscribeCombineLatest(null, iterable0, funcN0, RxRingBuffer.SIZE, true));
    }

    public Observable compose(Transformer observable$Transformer0) {
    }

    public static Observable concat(Observable observable0) {
        return observable0.concatMap(UtilityFunctions.identity());
    }

    public static Observable concat(Observable observable0, Observable observable1) {
    }

    public static Observable concat(Observable observable0, Observable observable1, Observable observable2) {
        return Observable.concat(Observable.just(observable0, observable1, observable2));
    }

    public static Observable concat(Observable observable0, Observable observable1, Observable observable2, Observable observable3) {
    }

    public static Observable concat(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4) {
    }

    public static Observable concat(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5) {
    }

    public static Observable concat(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6) {
        return Observable.concat(Observable.just(observable0, observable1, observable2, observable3, observable4, observable5, observable6));
    }

    public static Observable concat(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7) {
    }

    public static Observable concat(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7, Observable observable8) {
    }

    public static Observable concatDelayError(Observable observable0) {
    }

    public static Observable concatDelayError(Iterable iterable0) {
    }

    public static Observable concatEager(Observable observable0) {
    }

    public static Observable concatEager(Observable observable0, int v) {
    }

    public static Observable concatEager(Observable observable0, Observable observable1) {
    }

    public static Observable concatEager(Observable observable0, Observable observable1, Observable observable2) {
        return Observable.concatEager(Arrays.asList(new Observable[]{observable0, observable1, observable2}));
    }

    public static Observable concatEager(Observable observable0, Observable observable1, Observable observable2, Observable observable3) {
    }

    public static Observable concatEager(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4) {
    }

    public static Observable concatEager(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5) {
    }

    public static Observable concatEager(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6) {
    }

    public static Observable concatEager(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7) {
    }

    public static Observable concatEager(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7, Observable observable8) {
    }

    public static Observable concatEager(Iterable iterable0) {
    }

    public static Observable concatEager(Iterable iterable0, int v) {
    }

    public final Observable concatMap(Func1 func10) {
    }

    public final Observable concatMapDelayError(Func1 func10) {
    }

    public final Observable concatMapEager(Func1 func10) {
        return this.concatMapEager(func10, RxRingBuffer.SIZE);
    }

    public final Observable concatMapEager(Func1 func10, int v) {
        if(v >= 1) {
            return this.lift(new OperatorEagerConcatMap(func10, v, 0x7FFFFFFF));
        }
        throw new IllegalArgumentException("capacityHint > 0 required but it was " + v);
    }

    public final Observable concatMapEager(Func1 func10, int v, int v1) {
    }

    public final Observable concatMapIterable(Func1 func10) {
    }

    public final Observable concatWith(Observable observable0) {
        return Observable.concat(this, observable0);
    }

    public final Observable contains(Object object0) {

        class dji.thirdparty.rx.Observable.6 implements Func1 {
            final Object val$element;

            dji.thirdparty.rx.Observable.6(Observable observable0, Object object0) {
            }

            public final Boolean call(Object object0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    public final Observable count() {
        return this.reduce(Integer.valueOf(0), CountHolder.INSTANCE);
    }

    public final Observable countLong() {
    }

    public static Observable create(OnSubscribe observable$OnSubscribe0) {
        return new Observable(Observable.hook.onCreate(observable$OnSubscribe0));
    }

    public static Observable create(AsyncOnSubscribe asyncOnSubscribe0) {
    }

    public static Observable create(SyncOnSubscribe syncOnSubscribe0) {
    }

    public final Observable debounce(long v, TimeUnit timeUnit0) {
    }

    public final Observable debounce(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        return this.lift(new OperatorDebounceWithTime(v, timeUnit0, scheduler0));
    }

    public final Observable debounce(Func1 func10) {
        return this.lift(new OperatorDebounceWithSelector(func10));
    }

    public final Observable defaultIfEmpty(Object object0) {

        class dji.thirdparty.rx.Observable.7 implements OnSubscribe {
            final Object val$defaultValue;

            dji.thirdparty.rx.Observable.7(Observable observable0, Object object0) {
            }

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public static Observable defer(Func0 func00) {
    }

    public final Observable delay(long v, TimeUnit timeUnit0) {
    }

    public final Observable delay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable delay(Func0 func00, Func1 func10) {
    }

    public final Observable delay(Func1 func10) {
    }

    public final Observable delaySubscription(long v, TimeUnit timeUnit0) {
    }

    public final Observable delaySubscription(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        return Observable.create(new OnSubscribeDelaySubscription(this, v, timeUnit0, scheduler0));
    }

    public final Observable delaySubscription(Observable observable0) {
        if(observable0 != null) {
            return Observable.create(new OnSubscribeDelaySubscriptionOther(this, observable0));
        }
        throw new NullPointerException();
    }

    public final Observable delaySubscription(Func0 func00) {
        return Observable.create(new OnSubscribeDelaySubscriptionWithSelector(this, func00));
    }

    public final Observable dematerialize() {
        return this.lift(OperatorDematerialize.instance());
    }

    public final Observable distinct() {
    }

    public final Observable distinct(Func1 func10) {
    }

    public final Observable distinctUntilChanged() {
    }

    public final Observable distinctUntilChanged(Func1 func10) {
    }

    public final Observable doAfterTerminate(Action0 action00) {
    }

    public final Observable doOnCompleted(Action0 action00) {

        class dji.thirdparty.rx.Observable.8 implements Observer {
            final Action0 val$onCompleted;

            dji.thirdparty.rx.Observable.8(Action0 action00) {
                Observable.this = observable0;
                this.val$onCompleted = action00;
                super();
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

    public final Observable doOnEach(Observer observer0) {
    }

    public final Observable doOnEach(Action1 action10) {

        class dji.thirdparty.rx.Observable.9 implements Observer {
            final Action1 val$onNotification;

            dji.thirdparty.rx.Observable.9(Observable observable0, Action1 action10) {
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

    public final Observable doOnError(Action1 action10) {

        class dji.thirdparty.rx.Observable.10 implements Observer {
            final Action1 val$onError;

            dji.thirdparty.rx.Observable.10(Observable observable0, Action1 action10) {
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

    public final Observable doOnNext(Action1 action10) {

        class dji.thirdparty.rx.Observable.11 implements Observer {
            final Action1 val$onNext;

            dji.thirdparty.rx.Observable.11(Observable observable0, Action1 action10) {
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

    public final Observable doOnRequest(Action1 action10) {
        return this.lift(new OperatorDoOnRequest(action10));
    }

    public final Observable doOnSubscribe(Action0 action00) {
        return this.lift(new OperatorDoOnSubscribe(action00));
    }

    public final Observable doOnTerminate(Action0 action00) {

        class dji.thirdparty.rx.Observable.12 implements Observer {
            final Action0 val$onTerminate;

            dji.thirdparty.rx.Observable.12(Observable observable0, Action0 action00) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onCompleted() {
                this.val$onTerminate.call();
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onError(Throwable throwable0) {
                this.val$onTerminate.call();
            }

            @Override  // dji.thirdparty.rx.Observer
            public final void onNext(Object object0) {
            }
        }

    }

    public final Observable doOnUnsubscribe(Action0 action00) {
    }

    public final Observable elementAt(int v) {
    }

    public final Observable elementAtOrDefault(int v, Object object0) {
    }

    public static Observable empty() {
    }

    public static Observable error(Throwable throwable0) {
    }

    public final Observable exists(Func1 func10) {
    }

    public Object extend(Func1 func10) {

        class dji.thirdparty.rx.Observable.1 implements OnSubscribe {
            dji.thirdparty.rx.Observable.1() {
                Observable.this = observable0;
                super();
            }

            public void call(Subscriber subscriber0) {
                subscriber0.add(Observable.access$000(subscriber0, Observable.this));
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Subscriber)object0));
            }
        }

    }

    public final Observable filter(Func1 func10) {
    }

    public final Observable finallyDo(Action0 action00) {
    }

    public final Observable first() {
        return this.take(1).single();
    }

    public final Observable first(Func1 func10) {
    }

    public final Observable firstOrDefault(Object object0) {
    }

    public final Observable firstOrDefault(Object object0, Func1 func10) {
    }

    public final Observable flatMap(Func1 func10) {
    }

    public final Observable flatMap(Func1 func10, int v) {
    }

    public final Observable flatMap(Func1 func10, Func1 func11, Func0 func00) {
    }

    public final Observable flatMap(Func1 func10, Func1 func11, Func0 func00, int v) {
    }

    public final Observable flatMap(Func1 func10, Func2 func20) {
    }

    public final Observable flatMap(Func1 func10, Func2 func20, int v) {
    }

    public final Observable flatMapIterable(Func1 func10) {
    }

    public final Observable flatMapIterable(Func1 func10, int v) {
    }

    public final Observable flatMapIterable(Func1 func10, Func2 func20) {
        return this.flatMap(OperatorMapPair.convertSelector(func10), func20);
    }

    public final Observable flatMapIterable(Func1 func10, Func2 func20, int v) {
    }

    public final void forEach(Action1 action10) {
    }

    public final void forEach(Action1 action10, Action1 action11) {
        this.subscribe(action10, action11);
    }

    public final void forEach(Action1 action10, Action1 action11, Action0 action00) {
    }

    public static Observable from(Iterable iterable0) {
        return Observable.create(new OnSubscribeFromIterable(iterable0));
    }

    public static Observable from(Future future0) {
        return Observable.create(OnSubscribeToObservableFuture.toObservableFuture(future0));
    }

    public static Observable from(Future future0, long v, TimeUnit timeUnit0) {
    }

    public static Observable from(Future future0, Scheduler scheduler0) {
    }

    public static Observable from(Object[] arr_object) {
    }

    public static Observable fromCallable(Callable callable0) {
    }

    public final Observable groupBy(Func1 func10) {
    }

    public final Observable groupBy(Func1 func10, Func1 func11) {
        return this.lift(new OperatorGroupBy(func10, func11));
    }

    public final Observable groupJoin(Observable observable0, Func1 func10, Func1 func11, Func2 func20) {
    }

    public final Observable ignoreElements() {
    }

    public static Observable interval(long v, long v1, TimeUnit timeUnit0) {
    }

    public static Observable interval(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Observable interval(long v, TimeUnit timeUnit0) {
    }

    public static Observable interval(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable isEmpty() {
    }

    public final Observable join(Observable observable0, Func1 func10, Func1 func11, Func2 func20) {
    }

    public static Observable just(Object object0) {
    }

    public static Observable just(Object object0, Object object1) {
    }

    public static Observable just(Object object0, Object object1, Object object2) {
    }

    public static Observable just(Object object0, Object object1, Object object2, Object object3) {
    }

    public static Observable just(Object object0, Object object1, Object object2, Object object3, Object object4) {
        return Observable.from(new Object[]{object0, object1, object2, object3, object4});
    }

    public static Observable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
    }

    public static Observable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6) {
    }

    public static Observable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
    }

    public static Observable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8) {
    }

    public static Observable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9) {
    }

    public final Observable last() {
    }

    public final Observable last(Func1 func10) {
    }

    public final Observable lastOrDefault(Object object0) {
    }

    public final Observable lastOrDefault(Object object0, Func1 func10) {
        return this.filter(func10).takeLast(1).singleOrDefault(object0);
    }

    public final Observable lift(Operator observable$Operator0) {

        class dji.thirdparty.rx.Observable.2 implements OnSubscribe {
            final Operator val$operator;

            dji.thirdparty.rx.Observable.2(Operator observable$Operator0) {
                Observable.this = observable0;
                this.val$operator = observable$Operator0;
                super();
            }

            public void call(Subscriber subscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public final Observable limit(int v) {
        return this.take(v);
    }

    public final Observable map(Func1 func10) {
    }

    private Observable mapNotification(Func1 func10, Func1 func11, Func0 func00) {
    }

    public final Observable materialize() {
    }

    public static Observable merge(Observable observable0) {
    }

    public static Observable merge(Observable observable0, int v) {
    }

    public static Observable merge(Observable observable0, Observable observable1) {
    }

    public static Observable merge(Observable observable0, Observable observable1, Observable observable2) {
    }

    public static Observable merge(Observable observable0, Observable observable1, Observable observable2, Observable observable3) {
    }

    public static Observable merge(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4) {
    }

    public static Observable merge(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5) {
    }

    public static Observable merge(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6) {
        return Observable.merge(new Observable[]{observable0, observable1, observable2, observable3, observable4, observable5, observable6});
    }

    public static Observable merge(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7) {
        return Observable.merge(new Observable[]{observable0, observable1, observable2, observable3, observable4, observable5, observable6, observable7});
    }

    public static Observable merge(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7, Observable observable8) {
    }

    public static Observable merge(Iterable iterable0) {
        return Observable.merge(Observable.from(iterable0));
    }

    public static Observable merge(Iterable iterable0, int v) {
    }

    public static Observable merge(Observable[] arr_observable) {
    }

    public static Observable merge(Observable[] arr_observable, int v) {
        return Observable.merge(Observable.from(arr_observable), v);
    }

    public static Observable mergeDelayError(Observable observable0) {
        return observable0.lift(OperatorMerge.instance(true));
    }

    public static Observable mergeDelayError(Observable observable0, int v) {
        return observable0.lift(OperatorMerge.instance(true, v));
    }

    public static Observable mergeDelayError(Observable observable0, Observable observable1) {
    }

    public static Observable mergeDelayError(Observable observable0, Observable observable1, Observable observable2) {
    }

    public static Observable mergeDelayError(Observable observable0, Observable observable1, Observable observable2, Observable observable3) {
    }

    public static Observable mergeDelayError(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4) {
    }

    public static Observable mergeDelayError(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5) {
    }

    public static Observable mergeDelayError(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6) {
        return Observable.mergeDelayError(Observable.just(observable0, observable1, observable2, observable3, observable4, observable5, observable6));
    }

    public static Observable mergeDelayError(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7) {
        return Observable.mergeDelayError(Observable.just(observable0, observable1, observable2, observable3, observable4, observable5, observable6, observable7));
    }

    public static Observable mergeDelayError(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7, Observable observable8) {
    }

    public static Observable mergeDelayError(Iterable iterable0) {
    }

    public static Observable mergeDelayError(Iterable iterable0, int v) {
        return Observable.mergeDelayError(Observable.from(iterable0), v);
    }

    public final Observable mergeWith(Observable observable0) {
    }

    public final Observable nest() {
        return Observable.just(this);
    }

    public static Observable never() {
    }

    public final Observable observeOn(Scheduler scheduler0) {
    }

    public final Observable observeOn(Scheduler scheduler0, int v) {
    }

    public final Observable observeOn(Scheduler scheduler0, boolean z) {
    }

    public final Observable observeOn(Scheduler scheduler0, boolean z, int v) {
    }

    public final Observable ofType(Class class0) {

        class dji.thirdparty.rx.Observable.13 implements Func1 {
            final Class val$klass;

            dji.thirdparty.rx.Observable.13(Observable observable0, Class class0) {
            }

            public final Boolean call(Object object0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
                return this.call(object0);
            }
        }

    }

    public final Observable onBackpressureBuffer() {
    }

    public final Observable onBackpressureBuffer(long v) {
    }

    public final Observable onBackpressureBuffer(long v, Action0 action00) {
    }

    public final Observable onBackpressureBuffer(long v, Action0 action00, Strategy backpressureOverflow$Strategy0) {
    }

    public final Observable onBackpressureDrop() {
    }

    public final Observable onBackpressureDrop(Action1 action10) {
    }

    public final Observable onBackpressureLatest() {
    }

    public final Observable onErrorResumeNext(Observable observable0) {
    }

    public final Observable onErrorResumeNext(Func1 func10) {
    }

    public final Observable onErrorReturn(Func1 func10) {
        return this.lift(OperatorOnErrorResumeNextViaFunction.withSingle(func10));
    }

    public final Observable onExceptionResumeNext(Observable observable0) {
    }

    public final Observable publish(Func1 func10) {
        return OperatorPublish.create(this, func10);
    }

    public final ConnectableObservable publish() {
        return OperatorPublish.create(this);
    }

    public static Observable range(int v, int v1) {
        if(v1 >= 0) {
            if(v1 == 0) {
                return Observable.empty();
            }
            if(v <= 0x80000000 - v1) {
                return v1 == 1 ? Observable.just(Integer.valueOf(v)) : Observable.create(new OnSubscribeRange(v, v1 - 1 + v));
            }
            throw new IllegalArgumentException("start + count can not exceed Integer.MAX_VALUE");
        }
        throw new IllegalArgumentException("Count can not be negative");
    }

    public static Observable range(int v, int v1, Scheduler scheduler0) {
    }

    public final Observable reduce(Func2 func20) {
    }

    public final Observable reduce(Object object0, Func2 func20) {
    }

    public final Observable repeat() {
    }

    public final Observable repeat(long v) {
    }

    public final Observable repeat(long v, Scheduler scheduler0) {
    }

    public final Observable repeat(Scheduler scheduler0) {
    }

    public final Observable repeatWhen(Func1 func10) {
        return OnSubscribeRedo.repeat(this, new Func1(func10) {
            final Func1 val$notificationHandler;

            public Observable call(Observable observable0) {
                Observable observable1 = observable0.map(new Func1() {
                    @Override  // dji.thirdparty.rx.functions.Func1
                    public Object call(Object object0) {
                    }

                    public Void call(Notification notification0) {
                        return null;
                    }
                });
                return (Observable)this.val$notificationHandler.call(observable1);
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
                return this.call(((Observable)object0));
            }
        });
    }

    public final Observable repeatWhen(Func1 func10, Scheduler scheduler0) {

        class dji.thirdparty.rx.Observable.14 implements Func1 {
            final Func1 val$notificationHandler;

            dji.thirdparty.rx.Observable.14(Observable observable0, Func1 func10) {
            }

            public Observable call(Observable observable0) {

                class dji.thirdparty.rx.Observable.14.1 implements Func1 {
                    dji.thirdparty.rx.Observable.14.1() {
                        dji.thirdparty.rx.Observable.14.this = observable$140;
                        super();
                    }

                    @Override  // dji.thirdparty.rx.functions.Func1
                    public Object call(Object object0) {
                    }

                    public Void call(Notification notification0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    public final Observable replay(Func1 func10) {

        class dji.thirdparty.rx.Observable.16 implements Func0 {
            dji.thirdparty.rx.Observable.16() {
                Observable.this = observable0;
                super();
            }

            public ConnectableObservable call() {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        }

    }

    public final Observable replay(Func1 func10, int v) {

        class dji.thirdparty.rx.Observable.17 implements Func0 {
            final int val$bufferSize;

            dji.thirdparty.rx.Observable.17(Observable observable0, int v) {
            }

            public ConnectableObservable call() {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        }

    }

    public final Observable replay(Func1 func10, int v, long v1, TimeUnit timeUnit0) {
    }

    public final Observable replay(Func1 func10, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {

        class dji.thirdparty.rx.Observable.18 implements Func0 {
            final int val$bufferSize;
            final Scheduler val$scheduler;
            final long val$time;
            final TimeUnit val$unit;

            dji.thirdparty.rx.Observable.18(Observable observable0, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
            }

            public ConnectableObservable call() {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
                return this.call();
            }
        }

    }

    public final Observable replay(Func1 func10, int v, Scheduler scheduler0) {

        class dji.thirdparty.rx.Observable.19 implements Func0 {
            final int val$bufferSize;

            dji.thirdparty.rx.Observable.19(Observable observable0, int v) {
            }

            public ConnectableObservable call() {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        }


        class dji.thirdparty.rx.Observable.20 implements Func1 {
            final Scheduler val$scheduler;
            final Func1 val$selector;

            dji.thirdparty.rx.Observable.20(Observable observable0, Func1 func10, Scheduler scheduler0) {
            }

            public Observable call(Observable observable0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }

    }

    public final Observable replay(Func1 func10, long v, TimeUnit timeUnit0) {
    }

    public final Observable replay(Func1 func10, long v, TimeUnit timeUnit0, Scheduler scheduler0) {

        class dji.thirdparty.rx.Observable.21 implements Func0 {
            final Scheduler val$scheduler;
            final long val$time;
            final TimeUnit val$unit;

            dji.thirdparty.rx.Observable.21(Observable observable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
            }

            public ConnectableObservable call() {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
                return this.call();
            }
        }

    }

    public final Observable replay(Func1 func10, Scheduler scheduler0) {
        return OperatorReplay.multicastSelector(new Func0() {
            public ConnectableObservable call() {
                return Observable.this.replay();
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        }, new Func1(func10, scheduler0) {
            final Scheduler val$scheduler;
            final Func1 val$selector;

            public Observable call(Observable observable0) {
                return ((Observable)this.val$selector.call(observable0)).observeOn(this.val$scheduler);
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        });
    }

    public final ConnectableObservable replay() {
    }

    public final ConnectableObservable replay(int v) {
    }

    public final ConnectableObservable replay(int v, long v1, TimeUnit timeUnit0) {
    }

    public final ConnectableObservable replay(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final ConnectableObservable replay(int v, Scheduler scheduler0) {
    }

    public final ConnectableObservable replay(long v, TimeUnit timeUnit0) {
    }

    public final ConnectableObservable replay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final ConnectableObservable replay(Scheduler scheduler0) {
    }

    public final Observable retry() {
        return OnSubscribeRedo.retry(this);
    }

    public final Observable retry(long v) {
    }

    public final Observable retry(Func2 func20) {
    }

    public final Observable retryWhen(Func1 func10) {
        return OnSubscribeRedo.retry(this, new Func1(func10) {
            final Func1 val$notificationHandler;

            public Observable call(Observable observable0) {
                Observable observable1 = observable0.map(new Func1() {
                    @Override  // dji.thirdparty.rx.functions.Func1
                    public Object call(Object object0) {
                        return this.call(((Notification)object0));
                    }

                    public Throwable call(Notification notification0) {
                    }
                });
                return (Observable)this.val$notificationHandler.call(observable1);
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        });
    }

    public final Observable retryWhen(Func1 func10, Scheduler scheduler0) {

        class dji.thirdparty.rx.Observable.25 implements Func1 {
            final Func1 val$notificationHandler;

            dji.thirdparty.rx.Observable.25(Observable observable0, Func1 func10) {
            }

            public Observable call(Observable observable0) {

                class dji.thirdparty.rx.Observable.25.1 implements Func1 {
                    dji.thirdparty.rx.Observable.25.1() {
                        dji.thirdparty.rx.Observable.25.this = observable$250;
                        super();
                    }

                    @Override  // dji.thirdparty.rx.functions.Func1
                    public Object call(Object object0) {
                    }

                    public Throwable call(Notification notification0) {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
                return this.call(((Observable)object0));
            }
        }

    }

    public final Observable sample(long v, TimeUnit timeUnit0) {
    }

    public final Observable sample(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable sample(Observable observable0) {
    }

    public final Observable scan(Func2 func20) {
    }

    public final Observable scan(Object object0, Func2 func20) {
    }

    public static Observable sequenceEqual(Observable observable0, Observable observable1) {

        final class dji.thirdparty.rx.Observable.3 implements Func2 {
            dji.thirdparty.rx.Observable.3() {
                super();
            }

            public final Boolean call(Object object0, Object object1) {
            }

            @Override  // dji.thirdparty.rx.functions.Func2
            public Object call(Object object0, Object object1) {
            }
        }

    }

    public static Observable sequenceEqual(Observable observable0, Observable observable1, Func2 func20) {
    }

    public final Observable serialize() {
    }

    public final Observable share() {
        return this.publish().refCount();
    }

    public final Observable single() {
    }

    public final Observable single(Func1 func10) {
    }

    public final Observable singleOrDefault(Object object0) {
    }

    public final Observable singleOrDefault(Object object0, Func1 func10) {
    }

    public final Observable skip(int v) {
        return this.lift(new OperatorSkip(v));
    }

    public final Observable skip(long v, TimeUnit timeUnit0) {
    }

    public final Observable skip(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable skipLast(int v) {
    }

    public final Observable skipLast(long v, TimeUnit timeUnit0) {
    }

    public final Observable skipLast(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable skipUntil(Observable observable0) {
        return this.lift(new OperatorSkipUntil(observable0));
    }

    public final Observable skipWhile(Func1 func10) {
    }

    public final Observable startWith(Observable observable0) {
    }

    public final Observable startWith(Iterable iterable0) {
        return Observable.concat(Observable.from(iterable0), this);
    }

    public final Observable startWith(Object object0) {
    }

    public final Observable startWith(Object object0, Object object1) {
    }

    public final Observable startWith(Object object0, Object object1, Object object2) {
    }

    public final Observable startWith(Object object0, Object object1, Object object2, Object object3) {
    }

    public final Observable startWith(Object object0, Object object1, Object object2, Object object3, Object object4) {
    }

    public final Observable startWith(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        return Observable.concat(Observable.just(object0, object1, object2, object3, object4, object5), this);
    }

    public final Observable startWith(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6) {
    }

    public final Observable startWith(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
    }

    public final Observable startWith(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8) {
    }

    private static Subscription subscribe(Subscriber subscriber0, Observable observable0) {
        if(subscriber0 != null) {
            if(observable0.onSubscribe != null) {
                subscriber0.onStart();
                if(!(subscriber0 instanceof SafeSubscriber)) {
                    subscriber0 = new SafeSubscriber(subscriber0);
                }
                try {
                    Observable.hook.onSubscribeStart(observable0, observable0.onSubscribe).call(subscriber0);
                    return Observable.hook.onSubscribeReturn(subscriber0);
                }
                catch(Throwable throwable0) {
                    Exceptions.throwIfFatal(throwable0);
                    try {
                        subscriber0.onError(Observable.hook.onSubscribeError(throwable0));
                        return Subscriptions.unsubscribed();
                    }
                    catch(Throwable throwable1) {
                        Exceptions.throwIfFatal(throwable1);
                        throw new RuntimeException("Error occurred attempting to subscribe [" + throwable0.getMessage() + "] and then again while trying to pass to onError.", throwable1);
                    }
                }
            }
            throw new IllegalStateException("onSubscribe function can not be null.");
        }
        throw new IllegalArgumentException("observer can not be null");
    }

    public final Subscription subscribe() {
        return this.subscribe(new Subscriber() {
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

    public final Subscription subscribe(Observer observer0) {

        class dji.thirdparty.rx.Observable.30 extends Subscriber {
            final Observer val$observer;

            dji.thirdparty.rx.Observable.30(Observable observable0, Observer observer0) {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onCompleted() {
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onError(Throwable throwable0) {
                this.val$observer.onError(throwable0);
            }

            @Override  // dji.thirdparty.rx.Observer
            public void onNext(Object object0) {
                this.val$observer.onNext(object0);
            }
        }

    }

    public final Subscription subscribe(Subscriber subscriber0) {
    }

    public final Subscription subscribe(Action1 action10) {
        if(action10 != null) {
            return this.subscribe(new Subscriber(action10) {
                final Action1 val$onNext;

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
        throw new IllegalArgumentException("onNext can not be null");
    }

    public final Subscription subscribe(Action1 action10, Action1 action11) {
        if(action10 != null) {
            if(action11 != null) {
                return this.subscribe(new Subscriber(action11, action10) {
                    final Action1 val$onError;
                    final Action1 val$onNext;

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
        throw new IllegalArgumentException("onNext can not be null");
    }

    public final Subscription subscribe(Action1 action10, Action1 action11, Action0 action00) {
        if(action10 != null) {
            if(action11 != null) {
                if(action00 != null) {
                    return this.subscribe(new Subscriber(action00, action11, action10) {
                        final Action0 val$onComplete;
                        final Action1 val$onError;
                        final Action1 val$onNext;

                        @Override  // dji.thirdparty.rx.Observer
                        public final void onCompleted() {
                        }

                        @Override  // dji.thirdparty.rx.Observer
                        public final void onError(Throwable throwable0) {
                            this.val$onError.call(throwable0);
                        }

                        @Override  // dji.thirdparty.rx.Observer
                        public final void onNext(Object object0) {
                            this.val$onNext.call(object0);
                        }
                    });
                }
                throw new IllegalArgumentException("onComplete can not be null");
            }
            throw new IllegalArgumentException("onError can not be null");
        }
        throw new IllegalArgumentException("onNext can not be null");
    }

    public final Observable subscribeOn(Scheduler scheduler0) {
    }

    public final Observable switchIfEmpty(Observable observable0) {
    }

    public final Observable switchMap(Func1 func10) {
        return Observable.switchOnNext(this.map(func10));
    }

    public final Observable switchMapDelayError(Func1 func10) {
        return Observable.switchOnNextDelayError(this.map(func10));
    }

    public static Observable switchOnNext(Observable observable0) {
        return observable0.lift(OperatorSwitch.instance(false));
    }

    public static Observable switchOnNextDelayError(Observable observable0) {
    }

    public final Observable take(int v) {
        return this.lift(new OperatorTake(v));
    }

    public final Observable take(long v, TimeUnit timeUnit0) {
    }

    public final Observable take(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable takeFirst(Func1 func10) {
    }

    public final Observable takeLast(int v) {
    }

    public final Observable takeLast(int v, long v1, TimeUnit timeUnit0) {
    }

    public final Observable takeLast(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable takeLast(long v, TimeUnit timeUnit0) {
        return this.takeLast(v, timeUnit0, Schedulers.computation());
    }

    public final Observable takeLast(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable takeLastBuffer(int v) {
        return this.takeLast(v).toList();
    }

    public final Observable takeLastBuffer(int v, long v1, TimeUnit timeUnit0) {
    }

    public final Observable takeLastBuffer(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable takeLastBuffer(long v, TimeUnit timeUnit0) {
        return this.takeLast(v, timeUnit0).toList();
    }

    public final Observable takeLastBuffer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable takeUntil(Observable observable0) {
    }

    public final Observable takeUntil(Func1 func10) {
        return this.lift(new OperatorTakeUntilPredicate(func10));
    }

    public final Observable takeWhile(Func1 func10) {
    }

    public final Observable throttleFirst(long v, TimeUnit timeUnit0) {
    }

    public final Observable throttleFirst(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable throttleLast(long v, TimeUnit timeUnit0) {
    }

    public final Observable throttleLast(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable throttleWithTimeout(long v, TimeUnit timeUnit0) {
    }

    public final Observable throttleWithTimeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        return this.debounce(v, timeUnit0, scheduler0);
    }

    public final Observable timeInterval() {
        return this.timeInterval(Schedulers.immediate());
    }

    public final Observable timeInterval(Scheduler scheduler0) {
    }

    public final Observable timeout(long v, TimeUnit timeUnit0) {
    }

    public final Observable timeout(long v, TimeUnit timeUnit0, Observable observable0) {
    }

    public final Observable timeout(long v, TimeUnit timeUnit0, Observable observable0, Scheduler scheduler0) {
    }

    public final Observable timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable timeout(Func0 func00, Func1 func10) {
        return this.timeout(func00, func10, null);
    }

    public final Observable timeout(Func0 func00, Func1 func10, Observable observable0) {
    }

    public final Observable timeout(Func1 func10) {
        return this.timeout(null, func10, null);
    }

    public final Observable timeout(Func1 func10, Observable observable0) {
    }

    public static Observable timer(long v, long v1, TimeUnit timeUnit0) {
    }

    public static Observable timer(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Observable timer(long v, TimeUnit timeUnit0) {
    }

    public static Observable timer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        return Observable.create(new OnSubscribeTimerOnce(v, timeUnit0, scheduler0));
    }

    public final Observable timestamp() {
    }

    public final Observable timestamp(Scheduler scheduler0) {
        return this.lift(new OperatorTimestamp(scheduler0));
    }

    public final BlockingObservable toBlocking() {
    }

    public Completable toCompletable() {
    }

    public final Observable toList() {
    }

    public final Observable toMap(Func1 func10) {
    }

    public final Observable toMap(Func1 func10, Func1 func11) {
    }

    public final Observable toMap(Func1 func10, Func1 func11, Func0 func00) {
    }

    public final Observable toMultimap(Func1 func10) {
    }

    public final Observable toMultimap(Func1 func10, Func1 func11) {
    }

    public final Observable toMultimap(Func1 func10, Func1 func11, Func0 func00) {
    }

    public final Observable toMultimap(Func1 func10, Func1 func11, Func0 func00, Func1 func12) {
    }

    public Single toSingle() {
    }

    public final Observable toSortedList() {
    }

    public final Observable toSortedList(int v) {
    }

    public final Observable toSortedList(Func2 func20) {
    }

    public final Observable toSortedList(Func2 func20, int v) {
        return this.lift(new OperatorToObservableSortedList(func20, v));
    }

    public final Subscription unsafeSubscribe(Subscriber subscriber0) {
    }

    public final Observable unsubscribeOn(Scheduler scheduler0) {
    }

    public static Observable using(Func0 func00, Func1 func10, Action1 action10) {
    }

    public static Observable using(Func0 func00, Func1 func10, Action1 action10, boolean z) {
    }

    public final Observable window(int v) {
        return this.window(v, v);
    }

    public final Observable window(int v, int v1) {
    }

    public final Observable window(long v, long v1, TimeUnit timeUnit0) {
    }

    public final Observable window(long v, long v1, TimeUnit timeUnit0, int v2, Scheduler scheduler0) {
    }

    public final Observable window(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable window(long v, TimeUnit timeUnit0) {
        return this.window(v, v, timeUnit0, Schedulers.computation());
    }

    public final Observable window(long v, TimeUnit timeUnit0, int v1) {
    }

    public final Observable window(long v, TimeUnit timeUnit0, int v1, Scheduler scheduler0) {
        return this.window(v, v, timeUnit0, v1, scheduler0);
    }

    public final Observable window(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable window(Observable observable0) {
    }

    public final Observable window(Observable observable0, Func1 func10) {
    }

    public final Observable window(Func0 func00) {
    }

    public final Observable withLatestFrom(Observable observable0, Func2 func20) {
    }

    public static Observable zip(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7, Observable observable8, Func9 func90) {
        return Observable.just(new Observable[]{observable0, observable1, observable2, observable3, observable4, observable5, observable6, observable7, observable8}).lift(new OperatorZip(func90));
    }

    public static Observable zip(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Observable observable7, Func8 func80) {
        return Observable.just(new Observable[]{observable0, observable1, observable2, observable3, observable4, observable5, observable6, observable7}).lift(new OperatorZip(func80));
    }

    public static Observable zip(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Observable observable6, Func7 func70) {
    }

    public static Observable zip(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Observable observable5, Func6 func60) {
    }

    public static Observable zip(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Observable observable4, Func5 func50) {
    }

    public static Observable zip(Observable observable0, Observable observable1, Observable observable2, Observable observable3, Func4 func40) {
    }

    public static Observable zip(Observable observable0, Observable observable1, Observable observable2, Func3 func30) {
    }

    public static Observable zip(Observable observable0, Observable observable1, Func2 func20) {
    }

    public static Observable zip(Observable observable0, FuncN funcN0) {

        final class dji.thirdparty.rx.Observable.4 implements Func1 {
            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }

            public Observable[] call(List list0) {
            }
        }

    }

    public static Observable zip(Iterable iterable0, FuncN funcN0) {
    }

    public final Observable zipWith(Observable observable0, Func2 func20) {
        return Observable.zip(this, observable0, func20);
    }

    public final Observable zipWith(Iterable iterable0, Func2 func20) {
    }
}

