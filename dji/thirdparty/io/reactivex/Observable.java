package dji.thirdparty.io.reactivex;

import dji.thirdparty.io.reactivex.annotations.SchedulerSupport;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.BiConsumer;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.BiPredicate;
import dji.thirdparty.io.reactivex.functions.BooleanSupplier;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function3;
import dji.thirdparty.io.reactivex.functions.Function4;
import dji.thirdparty.io.reactivex.functions.Function5;
import dji.thirdparty.io.reactivex.functions.Function6;
import dji.thirdparty.io.reactivex.functions.Function7;
import dji.thirdparty.io.reactivex.functions.Function8;
import dji.thirdparty.io.reactivex.functions.Function9;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.io.reactivex.internal.functions.Functions;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.operators.observable.BlockingObservableNext;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableBlockingSubscribe;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableBufferExactBoundary;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableBufferTimed;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableConcatMap;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableDefer;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableElementAtSingle;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableEmpty;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableError;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableFilter;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableFlattenIterable;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableInternalHelper;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableJust;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableLastSingle;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableMapNotification;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservablePublish;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableRangeLong;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableRepeatUntil;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableReplay;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableRetryBiPredicate;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableSerialized;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableSkipLastTimed;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableSkipWhile;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableSwitchMap;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableTimeout;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableToList;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableUsing;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableWindowBoundarySelector;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableWindowBoundarySupplier;
import dji.thirdparty.io.reactivex.internal.operators.observable.ObservableWithLatestFromMany;
import dji.thirdparty.io.reactivex.internal.util.ArrayListSupplier;
import dji.thirdparty.io.reactivex.internal.util.ErrorMode;
import dji.thirdparty.io.reactivex.internal.util.HashMapSupplier;
import dji.thirdparty.io.reactivex.observables.ConnectableObservable;
import dji.thirdparty.io.reactivex.observers.SafeObserver;
import dji.thirdparty.io.reactivex.observers.TestObserver;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.io.reactivex.schedulers.Schedulers;
import dji.thirdparty.org.reactivestreams.Publisher;
import java.util.Comparator;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public abstract class Observable implements ObservableSource {
    public final Single all(Predicate predicate0) {
    }

    public static Observable amb(Iterable iterable0) {
    }

    public static Observable ambArray(ObservableSource[] arr_observableSource) {
    }

    public final Observable ambWith(ObservableSource observableSource0) {
    }

    public final Single any(Predicate predicate0) {
    }

    public final Object blockingFirst() {
    }

    public final Object blockingFirst(Object object0) {
    }

    public final void blockingForEach(Consumer consumer0) {
    }

    public final Iterable blockingIterable() {
    }

    public final Iterable blockingIterable(int v) {
    }

    public final Object blockingLast() {
    }

    public final Object blockingLast(Object object0) {
    }

    public final Iterable blockingLatest() {
    }

    public final Iterable blockingMostRecent(Object object0) {
    }

    @SchedulerSupport("none")
    public final Iterable blockingNext() {
        return new BlockingObservableNext(this);
    }

    public final Object blockingSingle() {
    }

    public final Object blockingSingle(Object object0) {
    }

    @SchedulerSupport("none")
    public final void blockingSubscribe() {
        ObservableBlockingSubscribe.subscribe(this);
    }

    public final void blockingSubscribe(Observer observer0) {
    }

    public final void blockingSubscribe(Consumer consumer0) {
    }

    public final void blockingSubscribe(Consumer consumer0, Consumer consumer1) {
    }

    @SchedulerSupport("none")
    public final void blockingSubscribe(Consumer consumer0, Consumer consumer1, Action action0) {
        ObservableBlockingSubscribe.subscribe(this, consumer0, consumer1, action0);
    }

    @SchedulerSupport("none")
    public final Observable buffer(int v) {
        return this.buffer(v, v);
    }

    public final Observable buffer(int v, int v1) {
    }

    public final Observable buffer(int v, int v1, Callable callable0) {
    }

    public final Observable buffer(int v, Callable callable0) {
    }

    public final Observable buffer(long v, long v1, TimeUnit timeUnit0) {
    }

    public final Observable buffer(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @SchedulerSupport("custom")
    public final Observable buffer(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, Callable callable0) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        ObjectHelper.requireNonNull(callable0, "bufferSupplier is null");
        return RxJavaPlugins.onAssembly(new ObservableBufferTimed(this, v, v1, timeUnit0, scheduler0, callable0, 0x7FFFFFFF, false));
    }

    public final Observable buffer(long v, TimeUnit timeUnit0) {
    }

    public final Observable buffer(long v, TimeUnit timeUnit0, int v1) {
    }

    public final Observable buffer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @SchedulerSupport("custom")
    public final Observable buffer(long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
        return this.buffer(v, timeUnit0, scheduler0, v1, ArrayListSupplier.asCallable(), false);
    }

    public final Observable buffer(long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1, Callable callable0, boolean z) {
    }

    public final Observable buffer(ObservableSource observableSource0) {
    }

    public final Observable buffer(ObservableSource observableSource0, int v) {
    }

    public final Observable buffer(ObservableSource observableSource0, Function function0) {
    }

    public final Observable buffer(ObservableSource observableSource0, Function function0, Callable callable0) {
    }

    @SchedulerSupport("none")
    public final Observable buffer(ObservableSource observableSource0, Callable callable0) {
        ObjectHelper.requireNonNull(observableSource0, "boundary is null");
        ObjectHelper.requireNonNull(callable0, "bufferSupplier is null");
        return RxJavaPlugins.onAssembly(new ObservableBufferExactBoundary(this, observableSource0, callable0));
    }

    public final Observable buffer(Callable callable0) {
    }

    public final Observable buffer(Callable callable0, Callable callable1) {
    }

    // String Decryptor: 6 succeeded, 0 failed
    public static int bufferSize() {
        return Flowable.bufferSize();
    }

    public final Observable cache() {
    }

    public final Observable cacheWithInitialCapacity(int v) {
    }

    public final Observable cast(Class class0) {
    }

    public final Single collect(Callable callable0, BiConsumer biConsumer0) {
    }

    public final Single collectInto(Object object0, BiConsumer biConsumer0) {
    }

    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, ObservableSource observableSource6, ObservableSource observableSource7, ObservableSource observableSource8, Function9 function90) {
    }

    @SchedulerSupport("none")
    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, ObservableSource observableSource6, ObservableSource observableSource7, Function8 function80) {
        return Observable.combineLatest(Functions.toFunction(function80), Observable.bufferSize(), new ObservableSource[]{observableSource0, observableSource1, observableSource2, observableSource3, observableSource4, observableSource5, observableSource6, observableSource7});
    }

    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, ObservableSource observableSource6, Function7 function70) {
    }

    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, Function6 function60) {
    }

    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, Function5 function50) {
    }

    @SchedulerSupport("none")
    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, Function4 function40) {
        return Observable.combineLatest(Functions.toFunction(function40), Observable.bufferSize(), new ObservableSource[]{observableSource0, observableSource1, observableSource2, observableSource3});
    }

    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, Function3 function30) {
    }

    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, BiFunction biFunction0) {
    }

    @SchedulerSupport("none")
    public static Observable combineLatest(Function function0, int v, ObservableSource[] arr_observableSource) {
        return Observable.combineLatest(arr_observableSource, function0, v);
    }

    public static Observable combineLatest(Iterable iterable0, Function function0) {
    }

    public static Observable combineLatest(Iterable iterable0, Function function0, int v) {
    }

    public static Observable combineLatest(ObservableSource[] arr_observableSource, Function function0) {
    }

    public static Observable combineLatest(ObservableSource[] arr_observableSource, Function function0, int v) {
    }

    public static Observable combineLatestDelayError(Function function0, int v, ObservableSource[] arr_observableSource) {
    }

    public static Observable combineLatestDelayError(Iterable iterable0, Function function0) {
    }

    public static Observable combineLatestDelayError(Iterable iterable0, Function function0, int v) {
    }

    public static Observable combineLatestDelayError(ObservableSource[] arr_observableSource, Function function0) {
    }

    public static Observable combineLatestDelayError(ObservableSource[] arr_observableSource, Function function0, int v) {
    }

    public final Observable compose(ObservableTransformer observableTransformer0) {
    }

    public static Observable concat(ObservableSource observableSource0) {
    }

    public static Observable concat(ObservableSource observableSource0, int v) {
    }

    @SchedulerSupport("none")
    public static Observable concat(ObservableSource observableSource0, ObservableSource observableSource1) {
        return Observable.concatArray(new ObservableSource[]{observableSource0, observableSource1});
    }

    @SchedulerSupport("none")
    public static Observable concat(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2) {
        return Observable.concatArray(new ObservableSource[]{observableSource0, observableSource1, observableSource2});
    }

    public static Observable concat(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3) {
    }

    public static Observable concat(Iterable iterable0) {
    }

    public static Observable concatArray(ObservableSource[] arr_observableSource) {
    }

    public static Observable concatArrayDelayError(ObservableSource[] arr_observableSource) {
    }

    public static Observable concatArrayEager(int v, int v1, ObservableSource[] arr_observableSource) {
    }

    public static Observable concatArrayEager(ObservableSource[] arr_observableSource) {
    }

    public static Observable concatDelayError(ObservableSource observableSource0) {
    }

    @SchedulerSupport("none")
    public static Observable concatDelayError(ObservableSource observableSource0, int v, boolean z) {
        Function function0 = Functions.identity();
        return z ? RxJavaPlugins.onAssembly(new ObservableConcatMap(observableSource0, function0, v, ErrorMode.END)) : RxJavaPlugins.onAssembly(new ObservableConcatMap(observableSource0, function0, v, ErrorMode.BOUNDARY));
    }

    public static Observable concatDelayError(Iterable iterable0) {
    }

    @SchedulerSupport("none")
    public static Observable concatEager(ObservableSource observableSource0) {
        return Observable.concatEager(observableSource0, 0x80, 0x80);
    }

    @SchedulerSupport("none")
    public static Observable concatEager(ObservableSource observableSource0, int v, int v1) {
        return Observable.wrap(observableSource0).concatMapEager(Functions.identity(), v, v1);
    }

    public static Observable concatEager(Iterable iterable0) {
    }

    public static Observable concatEager(Iterable iterable0, int v, int v1) {
    }

    @SchedulerSupport("none")
    public final Observable concatMap(Function function0) {
        return this.concatMap(function0, 2);
    }

    public final Observable concatMap(Function function0, int v) {
    }

    public final Observable concatMapDelayError(Function function0) {
    }

    public final Observable concatMapDelayError(Function function0, int v, boolean z) {
    }

    public final Observable concatMapEager(Function function0) {
    }

    public final Observable concatMapEager(Function function0, int v, int v1) {
    }

    public final Observable concatMapEagerDelayError(Function function0, int v, int v1, boolean z) {
    }

    public final Observable concatMapEagerDelayError(Function function0, boolean z) {
    }

    @SchedulerSupport("none")
    public final Observable concatMapIterable(Function function0) {
        ObjectHelper.requireNonNull(function0, "mapper is null");
        return RxJavaPlugins.onAssembly(new ObservableFlattenIterable(this, function0));
    }

    @SchedulerSupport("none")
    public final Observable concatMapIterable(Function function0, int v) {
        return this.concatMap(ObservableInternalHelper.flatMapIntoIterable(function0), v);
    }

    public final Observable concatWith(ObservableSource observableSource0) {
    }

    @SchedulerSupport("none")
    public final Single contains(Object object0) {
        ObjectHelper.requireNonNull(object0, "element is null");
        return this.any(Functions.equalsWith(object0));
    }

    public final Single count() {
    }

    public static Observable create(ObservableOnSubscribe observableOnSubscribe0) {
    }

    public final Observable debounce(long v, TimeUnit timeUnit0) {
    }

    public final Observable debounce(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable debounce(Function function0) {
    }

    public final Observable defaultIfEmpty(Object object0) {
    }

    @SchedulerSupport("none")
    public static Observable defer(Callable callable0) {
        ObjectHelper.requireNonNull(callable0, "supplier is null");
        return RxJavaPlugins.onAssembly(new ObservableDefer(callable0));
    }

    public final Observable delay(long v, TimeUnit timeUnit0) {
    }

    public final Observable delay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable delay(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    public final Observable delay(long v, TimeUnit timeUnit0, boolean z) {
    }

    public final Observable delay(ObservableSource observableSource0, Function function0) {
    }

    public final Observable delay(Function function0) {
    }

    public final Observable delaySubscription(long v, TimeUnit timeUnit0) {
    }

    public final Observable delaySubscription(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable delaySubscription(ObservableSource observableSource0) {
    }

    public final Observable dematerialize() {
    }

    public final Observable distinct() {
    }

    public final Observable distinct(Function function0) {
    }

    public final Observable distinct(Function function0, Callable callable0) {
    }

    public final Observable distinctUntilChanged() {
    }

    public final Observable distinctUntilChanged(BiPredicate biPredicate0) {
    }

    public final Observable distinctUntilChanged(Function function0) {
    }

    public final Observable doAfterTerminate(Action action0) {
    }

    public final Observable doOnComplete(Action action0) {
    }

    @SchedulerSupport("none")
    public final Observable doOnDispose(Action action0) {
        return this.doOnLifecycle(Functions.emptyConsumer(), action0);
    }

    private Observable doOnEach(Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
    }

    public final Observable doOnEach(Observer observer0) {
    }

    @SchedulerSupport("none")
    public final Observable doOnEach(Consumer consumer0) {
        ObjectHelper.requireNonNull(consumer0, "consumer is null");
        return this.doOnEach(Functions.notificationOnNext(consumer0), Functions.notificationOnError(consumer0), Functions.notificationOnComplete(consumer0), Functions.EMPTY_ACTION);
    }

    @SchedulerSupport("none")
    public final Observable doOnError(Consumer consumer0) {
        return this.doOnEach(Functions.emptyConsumer(), consumer0, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION);
    }

    public final Observable doOnLifecycle(Consumer consumer0, Action action0) {
    }

    @SchedulerSupport("none")
    public final Observable doOnNext(Consumer consumer0) {
        return this.doOnEach(consumer0, Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION);
    }

    public final Observable doOnSubscribe(Consumer consumer0) {
    }

    @SchedulerSupport("none")
    public final Observable doOnTerminate(Action action0) {
        ObjectHelper.requireNonNull(action0, "onTerminate is null");
        return this.doOnEach(Functions.emptyConsumer(), Functions.actionConsumer(action0), action0, Functions.EMPTY_ACTION);
    }

    public final Maybe elementAt(long v) {
    }

    public final Single elementAt(long v, Object object0) {
    }

    @SchedulerSupport("none")
    public final Single elementAtOrError(long v) {
        if(v >= 0L) {
            return RxJavaPlugins.onAssembly(new ObservableElementAtSingle(this, v, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + v);
    }

    @SchedulerSupport("none")
    public static Observable empty() {
        return RxJavaPlugins.onAssembly(ObservableEmpty.INSTANCE);
    }

    public static Observable error(Throwable throwable0) {
    }

    @SchedulerSupport("none")
    public static Observable error(Callable callable0) {
        ObjectHelper.requireNonNull(callable0, "errorSupplier is null");
        return RxJavaPlugins.onAssembly(new ObservableError(callable0));
    }

    @SchedulerSupport("none")
    public final Observable filter(Predicate predicate0) {
        ObjectHelper.requireNonNull(predicate0, "predicate is null");
        return RxJavaPlugins.onAssembly(new ObservableFilter(this, predicate0));
    }

    @SchedulerSupport("none")
    public final Single first(Object object0) {
        return this.elementAt(0L, object0);
    }

    public final Maybe firstElement() {
    }

    @SchedulerSupport("none")
    public final Single firstOrError() {
        return this.elementAtOrError(0L);
    }

    public final Observable flatMap(Function function0) {
    }

    public final Observable flatMap(Function function0, int v) {
    }

    public final Observable flatMap(Function function0, BiFunction biFunction0) {
    }

    public final Observable flatMap(Function function0, BiFunction biFunction0, int v) {
    }

    @SchedulerSupport("none")
    public final Observable flatMap(Function function0, BiFunction biFunction0, boolean z) {
        return this.flatMap(function0, biFunction0, z, Observable.bufferSize(), Observable.bufferSize());
    }

    public final Observable flatMap(Function function0, BiFunction biFunction0, boolean z, int v) {
    }

    public final Observable flatMap(Function function0, BiFunction biFunction0, boolean z, int v, int v1) {
    }

    public final Observable flatMap(Function function0, Function function1, Callable callable0) {
    }

    @SchedulerSupport("none")
    public final Observable flatMap(Function function0, Function function1, Callable callable0, int v) {
        ObjectHelper.requireNonNull(function0, "onNextMapper is null");
        ObjectHelper.requireNonNull(function1, "onErrorMapper is null");
        ObjectHelper.requireNonNull(callable0, "onCompleteSupplier is null");
        return Observable.merge(new ObservableMapNotification(this, function0, function1, callable0), v);
    }

    @SchedulerSupport("none")
    public final Observable flatMap(Function function0, boolean z) {
        return this.flatMap(function0, z, 0x7FFFFFFF);
    }

    public final Observable flatMap(Function function0, boolean z, int v) {
    }

    public final Observable flatMap(Function function0, boolean z, int v, int v1) {
    }

    @SchedulerSupport("none")
    public final Completable flatMapCompletable(Function function0) {
        return this.flatMapCompletable(function0, false);
    }

    public final Completable flatMapCompletable(Function function0, boolean z) {
    }

    public final Observable flatMapIterable(Function function0) {
    }

    public final Observable flatMapIterable(Function function0, BiFunction biFunction0) {
    }

    @SchedulerSupport("none")
    public final Observable flatMapMaybe(Function function0) {
        return this.flatMapMaybe(function0, false);
    }

    public final Observable flatMapMaybe(Function function0, boolean z) {
    }

    public final Observable flatMapSingle(Function function0) {
    }

    public final Observable flatMapSingle(Function function0, boolean z) {
    }

    public final Disposable forEach(Consumer consumer0) {
    }

    public final Disposable forEachWhile(Predicate predicate0) {
    }

    public final Disposable forEachWhile(Predicate predicate0, Consumer consumer0) {
    }

    public final Disposable forEachWhile(Predicate predicate0, Consumer consumer0, Action action0) {
    }

    public static Observable fromArray(Object[] arr_object) {
    }

    public static Observable fromCallable(Callable callable0) {
    }

    public static Observable fromFuture(Future future0) {
    }

    public static Observable fromFuture(Future future0, long v, TimeUnit timeUnit0) {
    }

    @SchedulerSupport("custom")
    public static Observable fromFuture(Future future0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return Observable.fromFuture(future0, v, timeUnit0).subscribeOn(scheduler0);
    }

    public static Observable fromFuture(Future future0, Scheduler scheduler0) {
    }

    public static Observable fromIterable(Iterable iterable0) {
    }

    public static Observable fromPublisher(Publisher publisher0) {
    }

    public static Observable generate(Consumer consumer0) {
    }

    public static Observable generate(Callable callable0, BiConsumer biConsumer0) {
    }

    public static Observable generate(Callable callable0, BiConsumer biConsumer0, Consumer consumer0) {
    }

    @SchedulerSupport("none")
    public static Observable generate(Callable callable0, BiFunction biFunction0) {
        return Observable.generate(callable0, biFunction0, Functions.emptyConsumer());
    }

    public static Observable generate(Callable callable0, BiFunction biFunction0, Consumer consumer0) {
    }

    public final Observable groupBy(Function function0) {
    }

    public final Observable groupBy(Function function0, Function function1) {
    }

    public final Observable groupBy(Function function0, Function function1, boolean z) {
    }

    public final Observable groupBy(Function function0, Function function1, boolean z, int v) {
    }

    public final Observable groupBy(Function function0, boolean z) {
    }

    public final Observable groupJoin(ObservableSource observableSource0, Function function0, Function function1, BiFunction biFunction0) {
    }

    public final Observable hide() {
    }

    public final Completable ignoreElements() {
    }

    public static Observable interval(long v, long v1, TimeUnit timeUnit0) {
    }

    public static Observable interval(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Observable interval(long v, TimeUnit timeUnit0) {
    }

    public static Observable interval(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Observable intervalRange(long v, long v1, long v2, long v3, TimeUnit timeUnit0) {
    }

    public static Observable intervalRange(long v, long v1, long v2, long v3, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Single isEmpty() {
    }

    public final Observable join(ObservableSource observableSource0, Function function0, Function function1, BiFunction biFunction0) {
    }

    @SchedulerSupport("none")
    public static Observable just(Object object0) {
        ObjectHelper.requireNonNull(object0, "The item is null");
        return RxJavaPlugins.onAssembly(new ObservableJust(object0));
    }

    public static Observable just(Object object0, Object object1) {
    }

    public static Observable just(Object object0, Object object1, Object object2) {
    }

    @SchedulerSupport("none")
    public static Observable just(Object object0, Object object1, Object object2, Object object3) {
        ObjectHelper.requireNonNull(object0, "The first item is null");
        ObjectHelper.requireNonNull(object1, "The second item is null");
        ObjectHelper.requireNonNull(object2, "The third item is null");
        ObjectHelper.requireNonNull(object3, "The fourth item is null");
        return Observable.fromArray(new Object[]{object0, object1, object2, object3});
    }

    public static Observable just(Object object0, Object object1, Object object2, Object object3, Object object4) {
    }

    @SchedulerSupport("none")
    public static Observable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        ObjectHelper.requireNonNull(object0, "The first item is null");
        ObjectHelper.requireNonNull(object1, "The second item is null");
        ObjectHelper.requireNonNull(object2, "The third item is null");
        ObjectHelper.requireNonNull(object3, "The fourth item is null");
        ObjectHelper.requireNonNull(object4, "The fifth item is null");
        ObjectHelper.requireNonNull(object5, "The sixth item is null");
        return Observable.fromArray(new Object[]{object0, object1, object2, object3, object4, object5});
    }

    public static Observable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6) {
    }

    public static Observable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
    }

    @SchedulerSupport("none")
    public static Observable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8) {
        ObjectHelper.requireNonNull(object0, "The first item is null");
        ObjectHelper.requireNonNull(object1, "The second item is null");
        ObjectHelper.requireNonNull(object2, "The third item is null");
        ObjectHelper.requireNonNull(object3, "The fourth item is null");
        ObjectHelper.requireNonNull(object4, "The fifth item is null");
        ObjectHelper.requireNonNull(object5, "The sixth item is null");
        ObjectHelper.requireNonNull(object6, "The seventh item is null");
        ObjectHelper.requireNonNull(object7, "The eighth item is null");
        ObjectHelper.requireNonNull(object8, "The ninth item is null");
        return Observable.fromArray(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8});
    }

    public static Observable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9) {
    }

    public final Single last(Object object0) {
    }

    public final Maybe lastElement() {
    }

    @SchedulerSupport("none")
    public final Single lastOrError() {
        return RxJavaPlugins.onAssembly(new ObservableLastSingle(this, null));
    }

    public final Observable lift(ObservableOperator observableOperator0) {
    }

    public final Observable map(Function function0) {
    }

    public final Observable materialize() {
    }

    public static Observable merge(ObservableSource observableSource0) {
    }

    public static Observable merge(ObservableSource observableSource0, int v) {
    }

    public static Observable merge(ObservableSource observableSource0, ObservableSource observableSource1) {
    }

    public static Observable merge(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2) {
    }

    public static Observable merge(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3) {
    }

    public static Observable merge(Iterable iterable0) {
    }

    public static Observable merge(Iterable iterable0, int v) {
    }

    public static Observable merge(Iterable iterable0, int v, int v1) {
    }

    @SchedulerSupport("none")
    public static Observable mergeArray(int v, int v1, ObservableSource[] arr_observableSource) {
        return Observable.fromArray(arr_observableSource).flatMap(Functions.identity(), false, v, v1);
    }

    public static Observable mergeArray(ObservableSource[] arr_observableSource) {
    }

    public static Observable mergeArrayDelayError(int v, int v1, ObservableSource[] arr_observableSource) {
    }

    public static Observable mergeArrayDelayError(ObservableSource[] arr_observableSource) {
    }

    public static Observable mergeDelayError(ObservableSource observableSource0) {
    }

    public static Observable mergeDelayError(ObservableSource observableSource0, int v) {
    }

    public static Observable mergeDelayError(ObservableSource observableSource0, ObservableSource observableSource1) {
    }

    public static Observable mergeDelayError(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2) {
    }

    public static Observable mergeDelayError(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3) {
    }

    public static Observable mergeDelayError(Iterable iterable0) {
    }

    @SchedulerSupport("none")
    public static Observable mergeDelayError(Iterable iterable0, int v) {
        return Observable.fromIterable(iterable0).flatMap(Functions.identity(), true, v);
    }

    public static Observable mergeDelayError(Iterable iterable0, int v, int v1) {
    }

    public final Observable mergeWith(ObservableSource observableSource0) {
    }

    public static Observable never() {
    }

    public final Observable observeOn(Scheduler scheduler0) {
    }

    @SchedulerSupport("custom")
    public final Observable observeOn(Scheduler scheduler0, boolean z) {
        return this.observeOn(scheduler0, z, 0x80);
    }

    public final Observable observeOn(Scheduler scheduler0, boolean z, int v) {
    }

    public final Observable ofType(Class class0) {
    }

    @SchedulerSupport("none")
    public final Observable onErrorResumeNext(ObservableSource observableSource0) {
        ObjectHelper.requireNonNull(observableSource0, "next is null");
        return this.onErrorResumeNext(Functions.justFunction(observableSource0));
    }

    public final Observable onErrorResumeNext(Function function0) {
    }

    public final Observable onErrorReturn(Function function0) {
    }

    public final Observable onErrorReturnItem(Object object0) {
    }

    public final Observable onExceptionResumeNext(ObservableSource observableSource0) {
    }

    public final Observable onTerminateDetach() {
    }

    public final Observable publish(Function function0) {
    }

    @SchedulerSupport("none")
    public final ConnectableObservable publish() {
        return ObservablePublish.create(this);
    }

    public static Observable range(int v, int v1) {
    }

    @SchedulerSupport("none")
    public static Observable rangeLong(long v, long v1) {
        int v2 = Long.compare(v1, 0L);
        if(v2 >= 0) {
            if(v2 == 0) {
                return Observable.empty();
            }
            if(v1 == 1L) {
                return Observable.just(Long.valueOf(v));
            }
            if(v > 0L && v1 - 1L + v < 0L) {
                throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
            }
            return RxJavaPlugins.onAssembly(new ObservableRangeLong(v, v1));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + v1);
    }

    @SchedulerSupport("none")
    public final Maybe reduce(BiFunction biFunction0) {
        return this.scan(biFunction0).takeLast(1).singleElement();
    }

    public final Single reduce(Object object0, BiFunction biFunction0) {
    }

    public final Single reduceWith(Callable callable0, BiFunction biFunction0) {
    }

    public final Observable repeat() {
    }

    public final Observable repeat(long v) {
    }

    @SchedulerSupport("none")
    public final Observable repeatUntil(BooleanSupplier booleanSupplier0) {
        ObjectHelper.requireNonNull(booleanSupplier0, "stop is null");
        return RxJavaPlugins.onAssembly(new ObservableRepeatUntil(this, booleanSupplier0));
    }

    public final Observable repeatWhen(Function function0) {
    }

    public final Observable replay(Function function0) {
    }

    public final Observable replay(Function function0, int v) {
    }

    public final Observable replay(Function function0, int v, long v1, TimeUnit timeUnit0) {
    }

    @SchedulerSupport("custom")
    public final Observable replay(Function function0, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        ObjectHelper.verifyPositive(v, "bufferSize");
        ObjectHelper.requireNonNull(function0, "selector is null");
        return ObservableReplay.multicastSelector(ObservableInternalHelper.replayCallable(this, v, v1, timeUnit0, scheduler0), function0);
    }

    @SchedulerSupport("custom")
    public final Observable replay(Function function0, int v, Scheduler scheduler0) {
        return ObservableReplay.multicastSelector(ObservableInternalHelper.replayCallable(this, v), ObservableInternalHelper.replayFunction(function0, scheduler0));
    }

    public final Observable replay(Function function0, long v, TimeUnit timeUnit0) {
    }

    public final Observable replay(Function function0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @SchedulerSupport("custom")
    public final Observable replay(Function function0, Scheduler scheduler0) {
        ObjectHelper.requireNonNull(function0, "selector is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return ObservableReplay.multicastSelector(ObservableInternalHelper.replayCallable(this), ObservableInternalHelper.replayFunction(function0, scheduler0));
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
    }

    public final Observable retry(long v) {
    }

    public final Observable retry(long v, Predicate predicate0) {
    }

    @SchedulerSupport("none")
    public final Observable retry(BiPredicate biPredicate0) {
        ObjectHelper.requireNonNull(biPredicate0, "predicate is null");
        return RxJavaPlugins.onAssembly(new ObservableRetryBiPredicate(this, biPredicate0));
    }

    public final Observable retry(Predicate predicate0) {
    }

    public final Observable retryUntil(BooleanSupplier booleanSupplier0) {
    }

    public final Observable retryWhen(Function function0) {
    }

    @SchedulerSupport("none")
    public final void safeSubscribe(Observer observer0) {
        ObjectHelper.requireNonNull(observer0, "s is null");
        if((observer0 instanceof SafeObserver)) {
            this.subscribe(observer0);
            return;
        }
        this.subscribe(new SafeObserver(observer0));
    }

    @SchedulerSupport("io.reactivex:computation")
    public final Observable sample(long v, TimeUnit timeUnit0) {
        return this.sample(v, timeUnit0, Schedulers.computation());
    }

    public final Observable sample(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable sample(ObservableSource observableSource0) {
    }

    public final Observable scan(BiFunction biFunction0) {
    }

    @SchedulerSupport("none")
    public final Observable scan(Object object0, BiFunction biFunction0) {
        ObjectHelper.requireNonNull(object0, "seed is null");
        return this.scanWith(Functions.justCallable(object0), biFunction0);
    }

    public final Observable scanWith(Callable callable0, BiFunction biFunction0) {
    }

    public static Single sequenceEqual(ObservableSource observableSource0, ObservableSource observableSource1) {
    }

    public static Single sequenceEqual(ObservableSource observableSource0, ObservableSource observableSource1, int v) {
    }

    public static Single sequenceEqual(ObservableSource observableSource0, ObservableSource observableSource1, BiPredicate biPredicate0) {
    }

    @SchedulerSupport("none")
    public static Single sequenceEqual(ObservableSource observableSource0, ObservableSource observableSource1, BiPredicate biPredicate0, int v) {
        ObjectHelper.requireNonNull(observableSource0, "source1 is null");
        ObjectHelper.requireNonNull(observableSource1, "source2 is null");
        ObjectHelper.requireNonNull(biPredicate0, "isEqual is null");
        ObjectHelper.verifyPositive(v, "bufferSize");
        return RxJavaPlugins.onAssembly(new ObservableSequenceEqualSingle(observableSource0, observableSource1, biPredicate0, v));
    }

    @SchedulerSupport("none")
    public final Observable serialize() {
        return RxJavaPlugins.onAssembly(new ObservableSerialized(this));
    }

    @SchedulerSupport("none")
    public final Observable share() {
        return this.publish().refCount();
    }

    public final Single single(Object object0) {
    }

    public final Maybe singleElement() {
    }

    public final Single singleOrError() {
    }

    public final Observable skip(long v) {
    }

    public final Observable skip(long v, TimeUnit timeUnit0) {
    }

    public final Observable skip(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable skipLast(int v) {
    }

    @SchedulerSupport("io.reactivex:trampoline")
    public final Observable skipLast(long v, TimeUnit timeUnit0) {
        return this.skipLast(v, timeUnit0, Schedulers.trampoline(), false, 0x80);
    }

    public final Observable skipLast(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable skipLast(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    @SchedulerSupport("custom")
    public final Observable skipLast(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z, int v1) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        ObjectHelper.verifyPositive(v1, "bufferSize");
        return RxJavaPlugins.onAssembly(new ObservableSkipLastTimed(this, v, timeUnit0, scheduler0, v1 << 1, z));
    }

    public final Observable skipLast(long v, TimeUnit timeUnit0, boolean z) {
    }

    public final Observable skipUntil(ObservableSource observableSource0) {
    }

    @SchedulerSupport("none")
    public final Observable skipWhile(Predicate predicate0) {
        ObjectHelper.requireNonNull(predicate0, "predicate is null");
        return RxJavaPlugins.onAssembly(new ObservableSkipWhile(this, predicate0));
    }

    @SchedulerSupport("none")
    public final Observable sorted() {
        return this.toList().toObservable().map(Functions.listSorter(Functions.naturalComparator())).flatMapIterable(Functions.identity());
    }

    public final Observable sorted(Comparator comparator0) {
    }

    public final Observable startWith(ObservableSource observableSource0) {
    }

    public final Observable startWith(Iterable iterable0) {
    }

    public final Observable startWith(Object object0) {
    }

    @SchedulerSupport("none")
    public final Observable startWithArray(Object[] arr_object) {
        Observable observable0 = Observable.fromArray(arr_object);
        return observable0 == Observable.empty() ? RxJavaPlugins.onAssembly(this) : Observable.concatArray(new ObservableSource[]{observable0, this});
    }

    public final Disposable subscribe() {
    }

    public final Disposable subscribe(Consumer consumer0) {
    }

    @SchedulerSupport("none")
    public final Disposable subscribe(Consumer consumer0, Consumer consumer1) {
        return this.subscribe(consumer0, consumer1, Functions.EMPTY_ACTION, Functions.emptyConsumer());
    }

    @SchedulerSupport("none")
    public final Disposable subscribe(Consumer consumer0, Consumer consumer1, Action action0) {
        return this.subscribe(consumer0, consumer1, action0, Functions.emptyConsumer());
    }

    public final Disposable subscribe(Consumer consumer0, Consumer consumer1, Action action0, Consumer consumer2) {
    }

    @Override  // dji.thirdparty.io.reactivex.ObservableSource
    @SchedulerSupport("none")
    public final void subscribe(Observer observer0) {
        ObjectHelper.requireNonNull(observer0, "observer is null");
        try {
            Observer observer1 = RxJavaPlugins.onSubscribe(this, observer0);
            ObjectHelper.requireNonNull(observer1, "Plugin returned null Observer");
            this.subscribeActual(observer1);
            return;
        }
        catch(NullPointerException nullPointerException0) {
            throw nullPointerException0;
        }
        catch(Throwable throwable0) {
            Exceptions.throwIfFatal(throwable0);
            RxJavaPlugins.onError(throwable0);
            NullPointerException nullPointerException1 = new NullPointerException("Actually not, but can\'t throw other exceptions due to RS");
            nullPointerException1.initCause(throwable0);
            throw nullPointerException1;
        }
    }

    protected abstract void subscribeActual(Observer arg1);

    public final Observable subscribeOn(Scheduler scheduler0) {
    }

    public final Observer subscribeWith(Observer observer0) {
    }

    public final Observable switchIfEmpty(ObservableSource observableSource0) {
    }

    public final Observable switchMap(Function function0) {
    }

    public final Observable switchMap(Function function0, int v) {
    }

    @SchedulerSupport("none")
    public final Observable switchMapDelayError(Function function0) {
        return this.switchMapDelayError(function0, Observable.bufferSize());
    }

    public final Observable switchMapDelayError(Function function0, int v) {
    }

    public static Observable switchOnNext(ObservableSource observableSource0) {
    }

    public static Observable switchOnNext(ObservableSource observableSource0, int v) {
    }

    public static Observable switchOnNextDelayError(ObservableSource observableSource0) {
    }

    @SchedulerSupport("none")
    public static Observable switchOnNextDelayError(ObservableSource observableSource0, int v) {
        ObjectHelper.requireNonNull(observableSource0, "sources is null");
        ObjectHelper.verifyPositive(v, "prefetch");
        return RxJavaPlugins.onAssembly(new ObservableSwitchMap(observableSource0, Functions.identity(), v, true));
    }

    public final Observable take(long v) {
    }

    public final Observable take(long v, TimeUnit timeUnit0) {
    }

    public final Observable take(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable takeLast(int v) {
    }

    @SchedulerSupport("io.reactivex:trampoline")
    public final Observable takeLast(long v, long v1, TimeUnit timeUnit0) {
        return this.takeLast(v, v1, timeUnit0, Schedulers.trampoline(), false, Observable.bufferSize());
    }

    public final Observable takeLast(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable takeLast(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, boolean z, int v2) {
    }

    public final Observable takeLast(long v, TimeUnit timeUnit0) {
    }

    public final Observable takeLast(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable takeLast(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    public final Observable takeLast(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z, int v1) {
    }

    public final Observable takeLast(long v, TimeUnit timeUnit0, boolean z) {
    }

    public final Observable takeUntil(ObservableSource observableSource0) {
    }

    public final Observable takeUntil(Predicate predicate0) {
    }

    public final Observable takeWhile(Predicate predicate0) {
    }

    @SchedulerSupport("none")
    public final TestObserver test() {
        TestObserver testObserver0 = new TestObserver();
        this.subscribe(testObserver0);
        return testObserver0;
    }

    @SchedulerSupport("none")
    public final TestObserver test(boolean z) {
        TestObserver testObserver0 = new TestObserver();
        if(z) {
            testObserver0.dispose();
        }
        this.subscribe(testObserver0);
        return testObserver0;
    }

    public final Observable throttleFirst(long v, TimeUnit timeUnit0) {
    }

    public final Observable throttleFirst(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable throttleLast(long v, TimeUnit timeUnit0) {
    }

    @SchedulerSupport("custom")
    public final Observable throttleLast(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        return this.sample(v, timeUnit0, scheduler0);
    }

    public final Observable throttleWithTimeout(long v, TimeUnit timeUnit0) {
    }

    public final Observable throttleWithTimeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable timeInterval() {
    }

    public final Observable timeInterval(Scheduler scheduler0) {
    }

    public final Observable timeInterval(TimeUnit timeUnit0) {
    }

    public final Observable timeInterval(TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @SchedulerSupport("io.reactivex:computation")
    public final Observable timeout(long v, TimeUnit timeUnit0) {
        return this.timeout0(v, timeUnit0, null, Schedulers.computation());
    }

    public final Observable timeout(long v, TimeUnit timeUnit0, ObservableSource observableSource0) {
    }

    public final Observable timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @SchedulerSupport("custom")
    public final Observable timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0, ObservableSource observableSource0) {
        ObjectHelper.requireNonNull(observableSource0, "other is null");
        return this.timeout0(v, timeUnit0, observableSource0, scheduler0);
    }

    public final Observable timeout(ObservableSource observableSource0, Function function0) {
    }

    @SchedulerSupport("none")
    public final Observable timeout(ObservableSource observableSource0, Function function0, ObservableSource observableSource1) {
        ObjectHelper.requireNonNull(observableSource0, "firstTimeoutIndicator is null");
        ObjectHelper.requireNonNull(observableSource1, "other is null");
        return this.timeout0(observableSource0, function0, observableSource1);
    }

    public final Observable timeout(Function function0) {
    }

    public final Observable timeout(Function function0, ObservableSource observableSource0) {
    }

    private Observable timeout0(long v, TimeUnit timeUnit0, ObservableSource observableSource0, Scheduler scheduler0) {
    }

    private Observable timeout0(ObservableSource observableSource0, Function function0, ObservableSource observableSource1) {
        ObjectHelper.requireNonNull(function0, "itemTimeoutIndicator is null");
        return RxJavaPlugins.onAssembly(new ObservableTimeout(this, observableSource0, function0, observableSource1));
    }

    public static Observable timer(long v, TimeUnit timeUnit0) {
    }

    public static Observable timer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @SchedulerSupport("none")
    public final Observable timestamp() {
        return this.timestamp(TimeUnit.MILLISECONDS, Schedulers.computation());
    }

    public final Observable timestamp(Scheduler scheduler0) {
    }

    public final Observable timestamp(TimeUnit timeUnit0) {
    }

    @SchedulerSupport("none")
    public final Observable timestamp(TimeUnit timeUnit0, Scheduler scheduler0) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return this.map(Functions.timestampWith(timeUnit0, scheduler0));
    }

    public final Object to(Function function0) {
    }

    public final Flowable toFlowable(BackpressureStrategy backpressureStrategy0) {
    }

    public final Future toFuture() {
    }

    public final Single toList() {
    }

    public final Single toList(int v) {
    }

    public final Single toList(Callable callable0) {
    }

    @SchedulerSupport("none")
    public final Single toMap(Function function0) {
        return this.collect(HashMapSupplier.asCallable(), Functions.toMapKeySelector(function0));
    }

    @SchedulerSupport("none")
    public final Single toMap(Function function0, Function function1) {
        ObjectHelper.requireNonNull(function0, "keySelector is null");
        ObjectHelper.requireNonNull(function1, "valueSelector is null");
        return this.collect(HashMapSupplier.asCallable(), Functions.toMapKeyValueSelector(function0, function1));
    }

    public final Single toMap(Function function0, Function function1, Callable callable0) {
    }

    @SchedulerSupport("none")
    public final Single toMultimap(Function function0) {
        return this.toMultimap(function0, Functions.identity(), HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    public final Single toMultimap(Function function0, Function function1) {
    }

    @SchedulerSupport("none")
    public final Single toMultimap(Function function0, Function function1, Callable callable0) {
        return this.toMultimap(function0, function1, callable0, ArrayListSupplier.asFunction());
    }

    @SchedulerSupport("none")
    public final Single toMultimap(Function function0, Function function1, Callable callable0, Function function2) {
        ObjectHelper.requireNonNull(function0, "keySelector is null");
        ObjectHelper.requireNonNull(function1, "valueSelector is null");
        ObjectHelper.requireNonNull(callable0, "mapSupplier is null");
        ObjectHelper.requireNonNull(function2, "collectionFactory is null");
        return this.collect(callable0, Functions.toMultimapKeyValueSelector(function0, function1, function2));
    }

    public final Single toSortedList() {
    }

    public final Single toSortedList(int v) {
    }

    public final Single toSortedList(Comparator comparator0) {
    }

    @SchedulerSupport("none")
    public final Single toSortedList(Comparator comparator0, int v) {
        ObjectHelper.requireNonNull(comparator0, "comparator is null");
        return this.toList(v).map(Functions.listSorter(comparator0));
    }

    public static Observable unsafeCreate(ObservableSource observableSource0) {
    }

    public final Observable unsubscribeOn(Scheduler scheduler0) {
    }

    @SchedulerSupport("none")
    public static Observable using(Callable callable0, Function function0, Consumer consumer0) {
        return Observable.using(callable0, function0, consumer0, true);
    }

    @SchedulerSupport("none")
    public static Observable using(Callable callable0, Function function0, Consumer consumer0, boolean z) {
        ObjectHelper.requireNonNull(callable0, "resourceSupplier is null");
        ObjectHelper.requireNonNull(function0, "sourceSupplier is null");
        ObjectHelper.requireNonNull(consumer0, "disposer is null");
        return RxJavaPlugins.onAssembly(new ObservableUsing(callable0, function0, consumer0, z));
    }

    @SchedulerSupport("none")
    public final Observable window(long v) {
        return this.window(v, v, 0x80);
    }

    public final Observable window(long v, long v1) {
    }

    public final Observable window(long v, long v1, int v2) {
    }

    public final Observable window(long v, long v1, TimeUnit timeUnit0) {
    }

    public final Observable window(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable window(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, int v2) {
    }

    @SchedulerSupport("io.reactivex:computation")
    public final Observable window(long v, TimeUnit timeUnit0) {
        return this.window(v, timeUnit0, Schedulers.computation(), 0x7FFFFFFFFFFFFFFFL, false);
    }

    public final Observable window(long v, TimeUnit timeUnit0, long v1) {
    }

    public final Observable window(long v, TimeUnit timeUnit0, long v1, boolean z) {
    }

    public final Observable window(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable window(long v, TimeUnit timeUnit0, Scheduler scheduler0, long v1) {
    }

    public final Observable window(long v, TimeUnit timeUnit0, Scheduler scheduler0, long v1, boolean z) {
    }

    public final Observable window(long v, TimeUnit timeUnit0, Scheduler scheduler0, long v1, boolean z, int v2) {
    }

    public final Observable window(ObservableSource observableSource0) {
    }

    public final Observable window(ObservableSource observableSource0, int v) {
    }

    public final Observable window(ObservableSource observableSource0, Function function0) {
    }

    @SchedulerSupport("none")
    public final Observable window(ObservableSource observableSource0, Function function0, int v) {
        ObjectHelper.requireNonNull(observableSource0, "openingIndicator is null");
        ObjectHelper.requireNonNull(function0, "closingIndicator is null");
        return RxJavaPlugins.onAssembly(new ObservableWindowBoundarySelector(this, observableSource0, function0, v));
    }

    public final Observable window(Callable callable0) {
    }

    @SchedulerSupport("none")
    public final Observable window(Callable callable0, int v) {
        ObjectHelper.requireNonNull(callable0, "boundary is null");
        return RxJavaPlugins.onAssembly(new ObservableWindowBoundarySupplier(this, callable0, v));
    }

    public final Observable withLatestFrom(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, Function5 function50) {
    }

    public final Observable withLatestFrom(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, Function4 function40) {
    }

    public final Observable withLatestFrom(ObservableSource observableSource0, ObservableSource observableSource1, Function3 function30) {
    }

    public final Observable withLatestFrom(ObservableSource observableSource0, BiFunction biFunction0) {
    }

    @SchedulerSupport("none")
    public final Observable withLatestFrom(Iterable iterable0, Function function0) {
        ObjectHelper.requireNonNull(iterable0, "others is null");
        ObjectHelper.requireNonNull(function0, "combiner is null");
        return RxJavaPlugins.onAssembly(new ObservableWithLatestFromMany(this, iterable0, function0));
    }

    public final Observable withLatestFrom(ObservableSource[] arr_observableSource, Function function0) {
    }

    public static Observable wrap(ObservableSource observableSource0) {
    }

    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, ObservableSource observableSource6, ObservableSource observableSource7, ObservableSource observableSource8, Function9 function90) {
    }

    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, ObservableSource observableSource6, ObservableSource observableSource7, Function8 function80) {
    }

    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, ObservableSource observableSource6, Function7 function70) {
    }

    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, Function6 function60) {
    }

    @SchedulerSupport("none")
    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, Function5 function50) {
        return Observable.zipArray(Functions.toFunction(function50), false, Observable.bufferSize(), new ObservableSource[]{observableSource0, observableSource1, observableSource2, observableSource3, observableSource4});
    }

    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, Function4 function40) {
    }

    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, Function3 function30) {
    }

    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, BiFunction biFunction0) {
    }

    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, BiFunction biFunction0, boolean z) {
    }

    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, BiFunction biFunction0, boolean z, int v) {
    }

    @SchedulerSupport("none")
    public static Observable zip(ObservableSource observableSource0, Function function0) {
        ObjectHelper.requireNonNull(function0, "zipper is null");
        ObjectHelper.requireNonNull(observableSource0, "sources is null");
        return RxJavaPlugins.onAssembly(new ObservableToList(observableSource0, 16).flatMap(ObservableInternalHelper.zipIterable(function0)));
    }

    public static Observable zip(Iterable iterable0, Function function0) {
    }

    public static Observable zipArray(Function function0, boolean z, int v, ObservableSource[] arr_observableSource) {
    }

    public static Observable zipIterable(Iterable iterable0, Function function0, boolean z, int v) {
    }

    @SchedulerSupport("none")
    public final Observable zipWith(ObservableSource observableSource0, BiFunction biFunction0) {
        ObjectHelper.requireNonNull(observableSource0, "other is null");
        return Observable.zip(this, observableSource0, biFunction0);
    }

    public final Observable zipWith(ObservableSource observableSource0, BiFunction biFunction0, boolean z) {
    }

    public final Observable zipWith(ObservableSource observableSource0, BiFunction biFunction0, boolean z, int v) {
    }

    public final Observable zipWith(Iterable iterable0, BiFunction biFunction0) {
    }

    class dji.thirdparty.io.reactivex.Observable.1 {
        static final int[] $SwitchMap$io$reactivex$BackpressureStrategy;

        static {
            dji.thirdparty.io.reactivex.Observable.1.$SwitchMap$io$reactivex$BackpressureStrategy = new int[BackpressureStrategy.values().length];
            try {
                dji.thirdparty.io.reactivex.Observable.1.$SwitchMap$io$reactivex$BackpressureStrategy[BackpressureStrategy.DROP.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.thirdparty.io.reactivex.Observable.1.$SwitchMap$io$reactivex$BackpressureStrategy[BackpressureStrategy.LATEST.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.thirdparty.io.reactivex.Observable.1.$SwitchMap$io$reactivex$BackpressureStrategy[BackpressureStrategy.MISSING.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.thirdparty.io.reactivex.Observable.1.$SwitchMap$io$reactivex$BackpressureStrategy[BackpressureStrategy.ERROR.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

