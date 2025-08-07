package io.reactivex;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function3;
import io.reactivex.functions.Function4;
import io.reactivex.functions.Function5;
import io.reactivex.functions.Function6;
import io.reactivex.functions.Function7;
import io.reactivex.functions.Function8;
import io.reactivex.functions.Function9;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BlockingLastObserver;
import io.reactivex.internal.observers.FutureObserver;
import io.reactivex.internal.operators.mixed.ObservableConcatMapMaybe;
import io.reactivex.internal.operators.observable.ObservableBufferBoundary;
import io.reactivex.internal.operators.observable.ObservableBufferTimed;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.observable.ObservableConcatMapEager;
import io.reactivex.internal.operators.observable.ObservableConcatWithSingle;
import io.reactivex.internal.operators.observable.ObservableDelay;
import io.reactivex.internal.operators.observable.ObservableDetach;
import io.reactivex.internal.operators.observable.ObservableDistinct;
import io.reactivex.internal.operators.observable.ObservableElementAtMaybe;
import io.reactivex.internal.operators.observable.ObservableElementAtSingle;
import io.reactivex.internal.operators.observable.ObservableFromCallable;
import io.reactivex.internal.operators.observable.ObservableInternalHelper;
import io.reactivex.internal.operators.observable.ObservableIntervalRange;
import io.reactivex.internal.operators.observable.ObservableReduceSeedSingle;
import io.reactivex.internal.operators.observable.ObservableReplay;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.internal.operators.observable.ObservableSampleTimed;
import io.reactivex.internal.operators.observable.ObservableSingleSingle;
import io.reactivex.internal.operators.observable.ObservableSwitchMap;
import io.reactivex.internal.operators.observable.ObservableTakeLastTimed;
import io.reactivex.internal.operators.observable.ObservableTakeUntil;
import io.reactivex.internal.operators.observable.ObservableToList;
import io.reactivex.internal.operators.observable.ObservableToListSingle;
import io.reactivex.internal.operators.observable.ObservableWindowTimed;
import io.reactivex.internal.operators.observable.ObservableWithLatestFromMany;
import io.reactivex.internal.operators.observable.ObservableZipIterable;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.HashMapSupplier;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.observers.TestObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;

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

    public final Object as(ObservableConverter observableConverter0) {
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

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Object blockingLast() {
        BlockingLastObserver blockingLastObserver0 = new BlockingLastObserver();
        this.subscribe(blockingLastObserver0);
        Object object0 = blockingLastObserver0.blockingGet();
        if(object0 != null) {
            return object0;
        }
        throw new NoSuchElementException();
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Object blockingLast(Object object0) {
        BlockingLastObserver blockingLastObserver0 = new BlockingLastObserver();
        this.subscribe(blockingLastObserver0);
        Object object1 = blockingLastObserver0.blockingGet();
        return object1 == null ? object0 : object1;
    }

    public final Iterable blockingLatest() {
    }

    public final Iterable blockingMostRecent(Object object0) {
    }

    public final Iterable blockingNext() {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Object blockingSingle() {
        Object object0 = this.singleElement().blockingGet();
        if(object0 != null) {
            return object0;
        }
        throw new NoSuchElementException();
    }

    public final Object blockingSingle(Object object0) {
    }

    public final void blockingSubscribe() {
    }

    public final void blockingSubscribe(Observer observer0) {
    }

    public final void blockingSubscribe(Consumer consumer0) {
    }

    public final void blockingSubscribe(Consumer consumer0, Consumer consumer1) {
    }

    public final void blockingSubscribe(Consumer consumer0, Consumer consumer1, Action action0) {
    }

    public final Observable buffer(int v) {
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

    public final Observable buffer(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, Callable callable0) {
    }

    public final Observable buffer(long v, TimeUnit timeUnit0) {
    }

    public final Observable buffer(long v, TimeUnit timeUnit0, int v1) {
    }

    public final Observable buffer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable buffer(long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final Observable buffer(long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1, Callable callable0, boolean z) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        ObjectHelper.requireNonNull(callable0, "bufferSupplier is null");
        ObjectHelper.verifyPositive(v1, "count");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableBufferTimed(this, v, v, timeUnit0, scheduler0, callable0, v1, z));
    }

    public final Observable buffer(ObservableSource observableSource0) {
    }

    public final Observable buffer(ObservableSource observableSource0, int v) {
    }

    public final Observable buffer(ObservableSource observableSource0, Function function0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable buffer(ObservableSource observableSource0, Function function0, Callable callable0) {
        ObjectHelper.requireNonNull(observableSource0, "openingIndicator is null");
        ObjectHelper.requireNonNull(function0, "closingIndicator is null");
        ObjectHelper.requireNonNull(callable0, "bufferSupplier is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableBufferBoundary(this, observableSource0, function0, callable0));
    }

    public final Observable buffer(ObservableSource observableSource0, Callable callable0) {
    }

    public final Observable buffer(Callable callable0) {
    }

    public final Observable buffer(Callable callable0, Callable callable1) {
    }

    // String Decryptor: 9 succeeded, 0 failed
    public static int bufferSize() {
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

    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, ObservableSource observableSource6, ObservableSource observableSource7, Function8 function80) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, ObservableSource observableSource6, Function7 function70) {
        ObjectHelper.requireNonNull(observableSource0, "source1 is null");
        ObjectHelper.requireNonNull(observableSource1, "source2 is null");
        ObjectHelper.requireNonNull(observableSource2, "source3 is null");
        ObjectHelper.requireNonNull(observableSource3, "source4 is null");
        ObjectHelper.requireNonNull(observableSource4, "source5 is null");
        ObjectHelper.requireNonNull(observableSource5, "source6 is null");
        ObjectHelper.requireNonNull(observableSource6, "source7 is null");
        return Observable.combineLatest(Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function70), 0x80, new ObservableSource[]{observableSource0, observableSource1, observableSource2, observableSource3, observableSource4, observableSource5, observableSource6});
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, Function6 function60) {
        ObjectHelper.requireNonNull(observableSource0, "source1 is null");
        ObjectHelper.requireNonNull(observableSource1, "source2 is null");
        ObjectHelper.requireNonNull(observableSource2, "source3 is null");
        ObjectHelper.requireNonNull(observableSource3, "source4 is null");
        ObjectHelper.requireNonNull(observableSource4, "source5 is null");
        ObjectHelper.requireNonNull(observableSource5, "source6 is null");
        return Observable.combineLatest(Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function60), 0x80, new ObservableSource[]{observableSource0, observableSource1, observableSource2, observableSource3, observableSource4, observableSource5});
    }

    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, Function5 function50) {
    }

    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, Function4 function40) {
    }

    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, Function3 function30) {
    }

    public static Observable combineLatest(ObservableSource observableSource0, ObservableSource observableSource1, BiFunction biFunction0) {
    }

    public static Observable combineLatest(Function function0, int v, ObservableSource[] arr_observableSource) {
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

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable compose(ObservableTransformer observableTransformer0) {
        return Observable.wrap(((ObservableTransformer)ObjectHelper.requireNonNull(observableTransformer0, "composer is null")).apply(this));
    }

    public static Observable concat(ObservableSource observableSource0) {
    }

    public static Observable concat(ObservableSource observableSource0, int v) {
    }

    public static Observable concat(ObservableSource observableSource0, ObservableSource observableSource1) {
    }

    public static Observable concat(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable concat(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3) {
        ObjectHelper.requireNonNull(observableSource0, "source1 is null");
        ObjectHelper.requireNonNull(observableSource1, "source2 is null");
        ObjectHelper.requireNonNull(observableSource2, "source3 is null");
        ObjectHelper.requireNonNull(observableSource3, "source4 is null");
        return Observable.concatArray(new ObservableSource[]{observableSource0, observableSource1, observableSource2, observableSource3});
    }

    public static Observable concat(Iterable iterable0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable concatArray(ObservableSource[] arr_observableSource) {
        switch(arr_observableSource.length) {
            case 0: {
                return Observable.empty();
            }
            case 1: {
                return Observable.wrap(arr_observableSource[0]);
            }
            default: {
                return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableConcatMap(Observable.fromArray(arr_observableSource), Functions.eiC(), 0x80, ErrorMode.BOUNDARY));
            }
        }
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable concatArrayDelayError(ObservableSource[] arr_observableSource) {
        switch(arr_observableSource.length) {
            case 0: {
                return Observable.empty();
            }
            case 1: {
                return Observable.wrap(arr_observableSource[0]);
            }
            default: {
                return Observable.concatDelayError(Observable.fromArray(arr_observableSource));
            }
        }
    }

    public static Observable concatArrayEager(int v, int v1, ObservableSource[] arr_observableSource) {
    }

    public static Observable concatArrayEager(ObservableSource[] arr_observableSource) {
    }

    public static Observable concatArrayEagerDelayError(int v, int v1, ObservableSource[] arr_observableSource) {
    }

    public static Observable concatArrayEagerDelayError(ObservableSource[] arr_observableSource) {
    }

    public static Observable concatDelayError(ObservableSource observableSource0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable concatDelayError(ObservableSource observableSource0, int v, boolean z) {
        ObjectHelper.requireNonNull(observableSource0, "sources is null");
        ObjectHelper.verifyPositive(v, "prefetch is null");
        Function function0 = Functions.eiC();
        return z ? RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableConcatMap(observableSource0, function0, v, ErrorMode.END)) : RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableConcatMap(observableSource0, function0, v, ErrorMode.BOUNDARY));
    }

    public static Observable concatDelayError(Iterable iterable0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable concatEager(ObservableSource observableSource0) {
        return Observable.concatEager(observableSource0, Observable.bufferSize(), Observable.bufferSize());
    }

    public static Observable concatEager(ObservableSource observableSource0, int v, int v1) {
    }

    public static Observable concatEager(Iterable iterable0) {
    }

    public static Observable concatEager(Iterable iterable0, int v, int v1) {
    }

    public final Observable concatMap(Function function0) {
    }

    public final Observable concatMap(Function function0, int v) {
    }

    public final Completable concatMapCompletable(Function function0) {
    }

    public final Completable concatMapCompletable(Function function0, int v) {
    }

    public final Completable concatMapCompletableDelayError(Function function0) {
    }

    public final Completable concatMapCompletableDelayError(Function function0, boolean z) {
    }

    public final Completable concatMapCompletableDelayError(Function function0, boolean z, int v) {
    }

    public final Observable concatMapDelayError(Function function0) {
    }

    public final Observable concatMapDelayError(Function function0, int v, boolean z) {
    }

    public final Observable concatMapEager(Function function0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable concatMapEager(Function function0, int v, int v1) {
        ObjectHelper.requireNonNull(function0, "mapper is null");
        ObjectHelper.verifyPositive(v, "maxConcurrency");
        ObjectHelper.verifyPositive(v1, "prefetch");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableConcatMapEager(this, function0, ErrorMode.IMMEDIATE, v, v1));
    }

    public final Observable concatMapEagerDelayError(Function function0, int v, int v1, boolean z) {
    }

    public final Observable concatMapEagerDelayError(Function function0, boolean z) {
    }

    public final Observable concatMapIterable(Function function0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable concatMapIterable(Function function0, int v) {
        ObjectHelper.requireNonNull(function0, "mapper is null");
        ObjectHelper.verifyPositive(v, "prefetch");
        return this.concatMap(ObservableInternalHelper.Illllllllllllllllllllllllll(function0), v);
    }

    public final Observable concatMapMaybe(Function function0) {
    }

    public final Observable concatMapMaybe(Function function0, int v) {
    }

    public final Observable concatMapMaybeDelayError(Function function0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable concatMapMaybeDelayError(Function function0, boolean z) {
        return this.concatMapMaybeDelayError(function0, z, 2);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable concatMapMaybeDelayError(Function function0, boolean z, int v) {
        ObjectHelper.requireNonNull(function0, "mapper is null");
        ObjectHelper.verifyPositive(v, "prefetch");
        return z ? RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableConcatMapMaybe(this, function0, ErrorMode.END, v)) : RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableConcatMapMaybe(this, function0, ErrorMode.BOUNDARY, v));
    }

    public final Observable concatMapSingle(Function function0) {
    }

    public final Observable concatMapSingle(Function function0, int v) {
    }

    public final Observable concatMapSingleDelayError(Function function0) {
    }

    public final Observable concatMapSingleDelayError(Function function0, boolean z) {
    }

    public final Observable concatMapSingleDelayError(Function function0, boolean z, int v) {
    }

    public final Observable concatWith(CompletableSource completableSource0) {
    }

    public final Observable concatWith(MaybeSource maybeSource0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable concatWith(ObservableSource observableSource0) {
        ObjectHelper.requireNonNull(observableSource0, "other is null");
        return Observable.concat(this, observableSource0);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable concatWith(SingleSource singleSource0) {
        ObjectHelper.requireNonNull(singleSource0, "other is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableConcatWithSingle(this, singleSource0));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single contains(Object object0) {
        ObjectHelper.requireNonNull(object0, "element is null");
        return this.any(Functions.fH(object0));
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

    public static Observable defer(Callable callable0) {
    }

    public final Observable delay(long v, TimeUnit timeUnit0) {
    }

    public final Observable delay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final Observable delay(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableDelay(this, v, timeUnit0, scheduler0, z));
    }

    public final Observable delay(long v, TimeUnit timeUnit0, boolean z) {
    }

    public final Observable delay(ObservableSource observableSource0, Function function0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable delay(Function function0) {
        ObjectHelper.requireNonNull(function0, "itemDelay is null");
        return this.flatMap(ObservableInternalHelper.Illlllllllllllllllllllllllll(function0));
    }

    public final Observable delaySubscription(long v, TimeUnit timeUnit0) {
    }

    public final Observable delaySubscription(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable delaySubscription(ObservableSource observableSource0) {
    }

    public final Observable dematerialize() {
    }

    public final Observable dematerialize(Function function0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable distinct() {
        return this.distinct(Functions.eiC(), Functions.createHashSet());
    }

    public final Observable distinct(Function function0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable distinct(Function function0, Callable callable0) {
        ObjectHelper.requireNonNull(function0, "keySelector is null");
        ObjectHelper.requireNonNull(callable0, "collectionSupplier is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableDistinct(this, function0, callable0));
    }

    public final Observable distinctUntilChanged() {
    }

    public final Observable distinctUntilChanged(BiPredicate biPredicate0) {
    }

    public final Observable distinctUntilChanged(Function function0) {
    }

    public final Observable doAfterNext(Consumer consumer0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable doAfterTerminate(Action action0) {
        ObjectHelper.requireNonNull(action0, "onFinally is null");
        return this.doOnEach(Functions.eiD(), Functions.eiD(), Functions.nic, action0);
    }

    public final Observable doFinally(Action action0) {
    }

    public final Observable doOnComplete(Action action0) {
    }

    public final Observable doOnDispose(Action action0) {
    }

    private Observable doOnEach(Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
    }

    public final Observable doOnEach(Observer observer0) {
    }

    public final Observable doOnEach(Consumer consumer0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable doOnError(Consumer consumer0) {
        return this.doOnEach(Functions.eiD(), consumer0, Functions.nic, Functions.nic);
    }

    public final Observable doOnLifecycle(Consumer consumer0, Action action0) {
    }

    public final Observable doOnNext(Consumer consumer0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable doOnSubscribe(Consumer consumer0) {
        return this.doOnLifecycle(consumer0, Functions.nic);
    }

    public final Observable doOnTerminate(Action action0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe elementAt(long v) {
        if(v >= 0L) {
            return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ObservableElementAtMaybe(this, v));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + v);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single elementAt(long v, Object object0) {
        if(v >= 0L) {
            ObjectHelper.requireNonNull(object0, "defaultItem is null");
            return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ObservableElementAtSingle(this, v, object0));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + v);
    }

    public final Single elementAtOrError(long v) {
    }

    public static Observable empty() {
    }

    public static Observable error(Throwable throwable0) {
    }

    public static Observable error(Callable callable0) {
    }

    public final Observable filter(Predicate predicate0) {
    }

    public final Single first(Object object0) {
    }

    public final Maybe firstElement() {
    }

    public final Single firstOrError() {
    }

    public final Observable flatMap(Function function0) {
    }

    public final Observable flatMap(Function function0, int v) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable flatMap(Function function0, BiFunction biFunction0) {
        return this.flatMap(function0, biFunction0, false, 0x80, 0x80);
    }

    public final Observable flatMap(Function function0, BiFunction biFunction0, int v) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable flatMap(Function function0, BiFunction biFunction0, boolean z) {
        return this.flatMap(function0, biFunction0, z, Observable.bufferSize(), Observable.bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable flatMap(Function function0, BiFunction biFunction0, boolean z, int v) {
        return this.flatMap(function0, biFunction0, z, v, Observable.bufferSize());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable flatMap(Function function0, BiFunction biFunction0, boolean z, int v, int v1) {
        ObjectHelper.requireNonNull(function0, "mapper is null");
        ObjectHelper.requireNonNull(biFunction0, "combiner is null");
        return this.flatMap(ObservableInternalHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function0, biFunction0), z, v, v1);
    }

    public final Observable flatMap(Function function0, Function function1, Callable callable0) {
    }

    public final Observable flatMap(Function function0, Function function1, Callable callable0, int v) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable flatMap(Function function0, boolean z) {
        return this.flatMap(function0, z, 0x7FFFFFFF);
    }

    public final Observable flatMap(Function function0, boolean z, int v) {
    }

    public final Observable flatMap(Function function0, boolean z, int v, int v1) {
    }

    public final Completable flatMapCompletable(Function function0) {
    }

    public final Completable flatMapCompletable(Function function0, boolean z) {
    }

    public final Observable flatMapIterable(Function function0) {
    }

    public final Observable flatMapIterable(Function function0, BiFunction biFunction0) {
    }

    public final Observable flatMapMaybe(Function function0) {
    }

    public final Observable flatMapMaybe(Function function0, boolean z) {
    }

    public final Observable flatMapSingle(Function function0) {
    }

    public final Observable flatMapSingle(Function function0, boolean z) {
    }

    public final Disposable forEach(Consumer consumer0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Disposable forEachWhile(Predicate predicate0) {
        return this.forEachWhile(predicate0, Functions.nif, Functions.nic);
    }

    public final Disposable forEachWhile(Predicate predicate0, Consumer consumer0) {
    }

    public final Disposable forEachWhile(Predicate predicate0, Consumer consumer0, Action action0) {
    }

    public static Observable fromArray(Object[] arr_object) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable fromCallable(Callable callable0) {
        ObjectHelper.requireNonNull(callable0, "supplier is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableFromCallable(callable0));
    }

    public static Observable fromFuture(Future future0) {
    }

    public static Observable fromFuture(Future future0, long v, TimeUnit timeUnit0) {
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public static Observable fromFuture(Future future0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return Observable.fromFuture(future0, v, timeUnit0).subscribeOn(scheduler0);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public static Observable fromFuture(Future future0, Scheduler scheduler0) {
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return Observable.fromFuture(future0).subscribeOn(scheduler0);
    }

    public static Observable fromIterable(Iterable iterable0) {
    }

    public static Observable fromPublisher(Publisher publisher0) {
    }

    public static Observable generate(Consumer consumer0) {
    }

    public static Observable generate(Callable callable0, BiConsumer biConsumer0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable generate(Callable callable0, BiConsumer biConsumer0, Consumer consumer0) {
        ObjectHelper.requireNonNull(biConsumer0, "generator  is null");
        return Observable.generate(callable0, ObservableInternalHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(biConsumer0), consumer0);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable generate(Callable callable0, BiFunction biFunction0) {
        return Observable.generate(callable0, biFunction0, Functions.eiD());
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

    @CheckReturnValue
    @SchedulerSupport("custom")
    public static Observable intervalRange(long v, long v1, long v2, long v3, TimeUnit timeUnit0, Scheduler scheduler0) {
        int v4 = Long.compare(v1, 0L);
        if(v4 >= 0) {
            if(v4 == 0) {
                return Observable.empty().delay(v2, timeUnit0, scheduler0);
            }
            long v5 = v + (v1 - 1L);
            if(v > 0L && v5 < 0L) {
                throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
            }
            ObjectHelper.requireNonNull(timeUnit0, "unit is null");
            ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
            return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableIntervalRange(v, v5, Math.max(0L, v2), Math.max(0L, v3), timeUnit0, scheduler0));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + v1);
    }

    public final Single isEmpty() {
    }

    public final Observable join(ObservableSource observableSource0, Function function0, Function function1, BiFunction biFunction0) {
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

    public final Single last(Object object0) {
    }

    public final Maybe lastElement() {
    }

    public final Single lastOrError() {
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

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable merge(Iterable iterable0, int v, int v1) {
        return Observable.fromIterable(iterable0).flatMap(Functions.eiC(), false, v, v1);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable mergeArray(int v, int v1, ObservableSource[] arr_observableSource) {
        return Observable.fromArray(arr_observableSource).flatMap(Functions.eiC(), false, v, v1);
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

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable mergeDelayError(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3) {
        ObjectHelper.requireNonNull(observableSource0, "source1 is null");
        ObjectHelper.requireNonNull(observableSource1, "source2 is null");
        ObjectHelper.requireNonNull(observableSource2, "source3 is null");
        ObjectHelper.requireNonNull(observableSource3, "source4 is null");
        return Observable.fromArray(new ObservableSource[]{observableSource0, observableSource1, observableSource2, observableSource3}).flatMap(Functions.eiC(), true, 4);
    }

    public static Observable mergeDelayError(Iterable iterable0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable mergeDelayError(Iterable iterable0, int v) {
        return Observable.fromIterable(iterable0).flatMap(Functions.eiC(), true, v);
    }

    public static Observable mergeDelayError(Iterable iterable0, int v, int v1) {
    }

    public final Observable mergeWith(CompletableSource completableSource0) {
    }

    public final Observable mergeWith(MaybeSource maybeSource0) {
    }

    public final Observable mergeWith(ObservableSource observableSource0) {
    }

    public final Observable mergeWith(SingleSource singleSource0) {
    }

    public static Observable never() {
    }

    public final Observable observeOn(Scheduler scheduler0) {
    }

    public final Observable observeOn(Scheduler scheduler0, boolean z) {
    }

    public final Observable observeOn(Scheduler scheduler0, boolean z, int v) {
    }

    public final Observable ofType(Class class0) {
    }

    public final Observable onErrorResumeNext(ObservableSource observableSource0) {
    }

    public final Observable onErrorResumeNext(Function function0) {
    }

    public final Observable onErrorReturn(Function function0) {
    }

    public final Observable onErrorReturnItem(Object object0) {
    }

    public final Observable onExceptionResumeNext(ObservableSource observableSource0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable onTerminateDetach() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableDetach(this));
    }

    public final Observable publish(Function function0) {
    }

    public final ConnectableObservable publish() {
    }

    public static Observable range(int v, int v1) {
    }

    public static Observable rangeLong(long v, long v1) {
    }

    public final Maybe reduce(BiFunction biFunction0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single reduce(Object object0, BiFunction biFunction0) {
        ObjectHelper.requireNonNull(object0, "seed is null");
        ObjectHelper.requireNonNull(biFunction0, "reducer is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ObservableReduceSeedSingle(this, object0, biFunction0));
    }

    public final Single reduceWith(Callable callable0, BiFunction biFunction0) {
    }

    public final Observable repeat() {
    }

    public final Observable repeat(long v) {
    }

    public final Observable repeatUntil(BooleanSupplier booleanSupplier0) {
    }

    public final Observable repeatWhen(Function function0) {
    }

    public final Observable replay(Function function0) {
    }

    public final Observable replay(Function function0, int v) {
    }

    public final Observable replay(Function function0, int v, long v1, TimeUnit timeUnit0) {
    }

    public final Observable replay(Function function0, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable replay(Function function0, int v, Scheduler scheduler0) {
    }

    public final Observable replay(Function function0, long v, TimeUnit timeUnit0) {
    }

    public final Observable replay(Function function0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final Observable replay(Function function0, Scheduler scheduler0) {
        ObjectHelper.requireNonNull(function0, "selector is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return ObservableReplay.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableInternalHelper.Wwwwwwwwwwwwwwwwwwww(this), ObservableInternalHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function0, scheduler0));
    }

    public final ConnectableObservable replay() {
    }

    public final ConnectableObservable replay(int v) {
    }

    public final ConnectableObservable replay(int v, long v1, TimeUnit timeUnit0) {
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final ConnectableObservable replay(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        ObjectHelper.verifyPositive(v, "bufferSize");
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return ObservableReplay.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v1, timeUnit0, scheduler0, v);
    }

    public final ConnectableObservable replay(int v, Scheduler scheduler0) {
    }

    public final ConnectableObservable replay(long v, TimeUnit timeUnit0) {
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final ConnectableObservable replay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return ObservableReplay.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v, timeUnit0, scheduler0);
    }

    public final ConnectableObservable replay(Scheduler scheduler0) {
    }

    public final Observable retry() {
    }

    public final Observable retry(long v) {
    }

    public final Observable retry(long v, Predicate predicate0) {
    }

    public final Observable retry(BiPredicate biPredicate0) {
    }

    public final Observable retry(Predicate predicate0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable retryUntil(BooleanSupplier booleanSupplier0) {
        ObjectHelper.requireNonNull(booleanSupplier0, "stop is null");
        return this.retry(0x7FFFFFFFFFFFFFFFL, Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(booleanSupplier0));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable retryWhen(Function function0) {
        ObjectHelper.requireNonNull(function0, "handler is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableRetryWhen(this, function0));
    }

    public final void safeSubscribe(Observer observer0) {
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final Observable sample(long v, TimeUnit timeUnit0) {
        return this.sample(v, timeUnit0, Schedulers.ekK());
    }

    public final Observable sample(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final Observable sample(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableSampleTimed(this, v, timeUnit0, scheduler0, z));
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final Observable sample(long v, TimeUnit timeUnit0, boolean z) {
        return this.sample(v, timeUnit0, Schedulers.ekK(), z);
    }

    public final Observable sample(ObservableSource observableSource0) {
    }

    public final Observable sample(ObservableSource observableSource0, boolean z) {
    }

    public final Observable scan(BiFunction biFunction0) {
    }

    public final Observable scan(Object object0, BiFunction biFunction0) {
    }

    public final Observable scanWith(Callable callable0, BiFunction biFunction0) {
    }

    public static Single sequenceEqual(ObservableSource observableSource0, ObservableSource observableSource1) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Single sequenceEqual(ObservableSource observableSource0, ObservableSource observableSource1, int v) {
        return Observable.sequenceEqual(observableSource0, observableSource1, ObjectHelper.eiG(), v);
    }

    public static Single sequenceEqual(ObservableSource observableSource0, ObservableSource observableSource1, BiPredicate biPredicate0) {
    }

    public static Single sequenceEqual(ObservableSource observableSource0, ObservableSource observableSource1, BiPredicate biPredicate0, int v) {
    }

    public final Observable serialize() {
    }

    public final Observable share() {
    }

    public final Single single(Object object0) {
    }

    public final Maybe singleElement() {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single singleOrError() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ObservableSingleSingle(this, null));
    }

    public final Observable skip(long v) {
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

    public final Observable skipLast(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    public final Observable skipLast(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z, int v1) {
    }

    public final Observable skipLast(long v, TimeUnit timeUnit0, boolean z) {
    }

    public final Observable skipUntil(ObservableSource observableSource0) {
    }

    public final Observable skipWhile(Predicate predicate0) {
    }

    public final Observable sorted() {
    }

    public final Observable sorted(Comparator comparator0) {
    }

    public final Observable startWith(ObservableSource observableSource0) {
    }

    public final Observable startWith(Iterable iterable0) {
    }

    public final Observable startWith(Object object0) {
    }

    public final Observable startWithArray(Object[] arr_object) {
    }

    public final Disposable subscribe() {
    }

    public final Disposable subscribe(Consumer consumer0) {
    }

    public final Disposable subscribe(Consumer consumer0, Consumer consumer1) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Disposable subscribe(Consumer consumer0, Consumer consumer1, Action action0) {
        return this.subscribe(consumer0, consumer1, action0, Functions.eiD());
    }

    public final Disposable subscribe(Consumer consumer0, Consumer consumer1, Action action0, Consumer consumer2) {
    }

    @Override  // io.reactivex.ObservableSource
    public final void subscribe(Observer observer0) {
    }

    protected abstract void subscribeActual(Observer arg1);

    public final Observable subscribeOn(Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observer subscribeWith(Observer observer0) {
        this.subscribe(observer0);
        return observer0;
    }

    public final Observable switchIfEmpty(ObservableSource observableSource0) {
    }

    public final Observable switchMap(Function function0) {
    }

    public final Observable switchMap(Function function0, int v) {
    }

    public final Completable switchMapCompletable(Function function0) {
    }

    public final Completable switchMapCompletableDelayError(Function function0) {
    }

    public final Observable switchMapDelayError(Function function0) {
    }

    public final Observable switchMapDelayError(Function function0, int v) {
    }

    public final Observable switchMapMaybe(Function function0) {
    }

    public final Observable switchMapMaybeDelayError(Function function0) {
    }

    public final Observable switchMapSingle(Function function0) {
    }

    public final Observable switchMapSingleDelayError(Function function0) {
    }

    public static Observable switchOnNext(ObservableSource observableSource0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable switchOnNext(ObservableSource observableSource0, int v) {
        ObjectHelper.requireNonNull(observableSource0, "sources is null");
        ObjectHelper.verifyPositive(v, "bufferSize");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableSwitchMap(observableSource0, Functions.eiC(), v, false));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable switchOnNextDelayError(ObservableSource observableSource0) {
        return Observable.switchOnNextDelayError(observableSource0, 0x80);
    }

    public static Observable switchOnNextDelayError(ObservableSource observableSource0, int v) {
    }

    public final Observable take(long v) {
    }

    public final Observable take(long v, TimeUnit timeUnit0) {
    }

    public final Observable take(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable takeLast(int v) {
    }

    public final Observable takeLast(long v, long v1, TimeUnit timeUnit0) {
    }

    public final Observable takeLast(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final Observable takeLast(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, boolean z, int v2) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        ObjectHelper.verifyPositive(v2, "bufferSize");
        if(v >= 0L) {
            return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableTakeLastTimed(this, v, v1, timeUnit0, scheduler0, v2, z));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + v);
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

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable takeUntil(ObservableSource observableSource0) {
        ObjectHelper.requireNonNull(observableSource0, "other is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableTakeUntil(this, observableSource0));
    }

    public final Observable takeUntil(Predicate predicate0) {
    }

    public final Observable takeWhile(Predicate predicate0) {
    }

    public final TestObserver test() {
    }

    @CheckReturnValue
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

    public final Observable throttleLast(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable throttleLatest(long v, TimeUnit timeUnit0) {
    }

    public final Observable throttleLatest(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable throttleLatest(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    public final Observable throttleLatest(long v, TimeUnit timeUnit0, boolean z) {
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final Observable throttleWithTimeout(long v, TimeUnit timeUnit0) {
        return this.debounce(v, timeUnit0);
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final Observable throttleWithTimeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        return this.debounce(v, timeUnit0, scheduler0);
    }

    public final Observable timeInterval() {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable timeInterval(Scheduler scheduler0) {
        return this.timeInterval(TimeUnit.MILLISECONDS, scheduler0);
    }

    public final Observable timeInterval(TimeUnit timeUnit0) {
    }

    public final Observable timeInterval(TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable timeout(long v, TimeUnit timeUnit0) {
    }

    public final Observable timeout(long v, TimeUnit timeUnit0, ObservableSource observableSource0) {
    }

    public final Observable timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final Observable timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0, ObservableSource observableSource0) {
        ObjectHelper.requireNonNull(observableSource0, "other is null");
        return this.timeout0(v, timeUnit0, observableSource0, scheduler0);
    }

    public final Observable timeout(ObservableSource observableSource0, Function function0) {
    }

    public final Observable timeout(ObservableSource observableSource0, Function function0, ObservableSource observableSource1) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable timeout(Function function0) {
        return this.timeout0(null, function0, null);
    }

    public final Observable timeout(Function function0, ObservableSource observableSource0) {
    }

    private Observable timeout0(long v, TimeUnit timeUnit0, ObservableSource observableSource0, Scheduler scheduler0) {
    }

    private Observable timeout0(ObservableSource observableSource0, Function function0, ObservableSource observableSource1) {
    }

    public static Observable timer(long v, TimeUnit timeUnit0) {
    }

    public static Observable timer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable timestamp() {
        return this.timestamp(TimeUnit.MILLISECONDS, Schedulers.ekK());
    }

    public final Observable timestamp(Scheduler scheduler0) {
    }

    public final Observable timestamp(TimeUnit timeUnit0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable timestamp(TimeUnit timeUnit0, Scheduler scheduler0) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return this.map(Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(timeUnit0, scheduler0));
    }

    public final Object to(Function function0) {
    }

    public final Flowable toFlowable(BackpressureStrategy backpressureStrategy0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Future toFuture() {
        return (Future)this.subscribeWith(new FutureObserver());
    }

    public final Single toList() {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single toList(int v) {
        ObjectHelper.verifyPositive(v, "capacityHint");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ObservableToListSingle(this, v));
    }

    public final Single toList(Callable callable0) {
    }

    public final Single toMap(Function function0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single toMap(Function function0, Function function1) {
        ObjectHelper.requireNonNull(function0, "keySelector is null");
        ObjectHelper.requireNonNull(function1, "valueSelector is null");
        return this.collect(HashMapSupplier.asCallable(), Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function0, function1));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single toMap(Function function0, Function function1, Callable callable0) {
        ObjectHelper.requireNonNull(function0, "keySelector is null");
        ObjectHelper.requireNonNull(function1, "valueSelector is null");
        ObjectHelper.requireNonNull(callable0, "mapSupplier is null");
        return this.collect(callable0, Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function0, function1));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single toMultimap(Function function0) {
        return this.toMultimap(function0, Functions.eiC(), HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    public final Single toMultimap(Function function0, Function function1) {
    }

    public final Single toMultimap(Function function0, Function function1, Callable callable0) {
    }

    public final Single toMultimap(Function function0, Function function1, Callable callable0, Function function2) {
    }

    public final Single toSortedList() {
    }

    public final Single toSortedList(int v) {
    }

    public final Single toSortedList(Comparator comparator0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Single toSortedList(Comparator comparator0, int v) {
        ObjectHelper.requireNonNull(comparator0, "comparator is null");
        return this.toList(v).Kkkkkkk(Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(comparator0));
    }

    public static Observable unsafeCreate(ObservableSource observableSource0) {
    }

    public final Observable unsubscribeOn(Scheduler scheduler0) {
    }

    public static Observable using(Callable callable0, Function function0, Consumer consumer0) {
    }

    public static Observable using(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    public final Observable window(long v) {
    }

    public final Observable window(long v, long v1) {
    }

    public final Observable window(long v, long v1, int v2) {
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final Observable window(long v, long v1, TimeUnit timeUnit0) {
        return this.window(v, v1, timeUnit0, Schedulers.ekK(), Observable.bufferSize());
    }

    public final Observable window(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Observable window(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, int v2) {
    }

    public final Observable window(long v, TimeUnit timeUnit0) {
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

    @CheckReturnValue
    @SchedulerSupport("custom")
    public final Observable window(long v, TimeUnit timeUnit0, Scheduler scheduler0, long v1, boolean z, int v2) {
        ObjectHelper.verifyPositive(v2, "bufferSize");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.verifyPositive(v1, "count");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableWindowTimed(this, v, v, timeUnit0, scheduler0, v1, v2, z));
    }

    public final Observable window(ObservableSource observableSource0) {
    }

    public final Observable window(ObservableSource observableSource0, int v) {
    }

    public final Observable window(ObservableSource observableSource0, Function function0) {
    }

    public final Observable window(ObservableSource observableSource0, Function function0, int v) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable window(Callable callable0) {
        return this.window(callable0, Observable.bufferSize());
    }

    public final Observable window(Callable callable0, int v) {
    }

    public final Observable withLatestFrom(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, Function5 function50) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable withLatestFrom(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, Function4 function40) {
        ObjectHelper.requireNonNull(observableSource0, "o1 is null");
        ObjectHelper.requireNonNull(observableSource1, "o2 is null");
        ObjectHelper.requireNonNull(observableSource2, "o3 is null");
        ObjectHelper.requireNonNull(function40, "combiner is null");
        Function function0 = Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function40);
        return this.withLatestFrom(new ObservableSource[]{observableSource0, observableSource1, observableSource2}, function0);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable withLatestFrom(ObservableSource observableSource0, ObservableSource observableSource1, Function3 function30) {
        ObjectHelper.requireNonNull(observableSource0, "o1 is null");
        ObjectHelper.requireNonNull(observableSource1, "o2 is null");
        ObjectHelper.requireNonNull(function30, "combiner is null");
        Function function0 = Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function30);
        return this.withLatestFrom(new ObservableSource[]{observableSource0, observableSource1}, function0);
    }

    public final Observable withLatestFrom(ObservableSource observableSource0, BiFunction biFunction0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable withLatestFrom(Iterable iterable0, Function function0) {
        ObjectHelper.requireNonNull(iterable0, "others is null");
        ObjectHelper.requireNonNull(function0, "combiner is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableWithLatestFromMany(this, iterable0, function0));
    }

    public final Observable withLatestFrom(ObservableSource[] arr_observableSource, Function function0) {
    }

    public static Observable wrap(ObservableSource observableSource0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, ObservableSource observableSource6, ObservableSource observableSource7, ObservableSource observableSource8, Function9 function90) {
        ObjectHelper.requireNonNull(observableSource0, "source1 is null");
        ObjectHelper.requireNonNull(observableSource1, "source2 is null");
        ObjectHelper.requireNonNull(observableSource2, "source3 is null");
        ObjectHelper.requireNonNull(observableSource3, "source4 is null");
        ObjectHelper.requireNonNull(observableSource4, "source5 is null");
        ObjectHelper.requireNonNull(observableSource5, "source6 is null");
        ObjectHelper.requireNonNull(observableSource6, "source7 is null");
        ObjectHelper.requireNonNull(observableSource7, "source8 is null");
        ObjectHelper.requireNonNull(observableSource8, "source9 is null");
        return Observable.zipArray(Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function90), false, Observable.bufferSize(), new ObservableSource[]{observableSource0, observableSource1, observableSource2, observableSource3, observableSource4, observableSource5, observableSource6, observableSource7, observableSource8});
    }

    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, ObservableSource observableSource6, ObservableSource observableSource7, Function8 function80) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, ObservableSource observableSource6, Function7 function70) {
        ObjectHelper.requireNonNull(observableSource0, "source1 is null");
        ObjectHelper.requireNonNull(observableSource1, "source2 is null");
        ObjectHelper.requireNonNull(observableSource2, "source3 is null");
        ObjectHelper.requireNonNull(observableSource3, "source4 is null");
        ObjectHelper.requireNonNull(observableSource4, "source5 is null");
        ObjectHelper.requireNonNull(observableSource5, "source6 is null");
        ObjectHelper.requireNonNull(observableSource6, "source7 is null");
        return Observable.zipArray(Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function70), false, 0x80, new ObservableSource[]{observableSource0, observableSource1, observableSource2, observableSource3, observableSource4, observableSource5, observableSource6});
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, ObservableSource observableSource5, Function6 function60) {
        ObjectHelper.requireNonNull(observableSource0, "source1 is null");
        ObjectHelper.requireNonNull(observableSource1, "source2 is null");
        ObjectHelper.requireNonNull(observableSource2, "source3 is null");
        ObjectHelper.requireNonNull(observableSource3, "source4 is null");
        ObjectHelper.requireNonNull(observableSource4, "source5 is null");
        ObjectHelper.requireNonNull(observableSource5, "source6 is null");
        return Observable.zipArray(Functions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function60), false, Observable.bufferSize(), new ObservableSource[]{observableSource0, observableSource1, observableSource2, observableSource3, observableSource4, observableSource5});
    }

    public static Observable zip(ObservableSource observableSource0, ObservableSource observableSource1, ObservableSource observableSource2, ObservableSource observableSource3, ObservableSource observableSource4, Function5 function50) {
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

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Observable zip(ObservableSource observableSource0, Function function0) {
        ObjectHelper.requireNonNull(function0, "zipper is null");
        ObjectHelper.requireNonNull(observableSource0, "sources is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableToList(observableSource0, 16).flatMap(ObservableInternalHelper.Illlllllllllllllllllllllll(function0)));
    }

    public static Observable zip(Iterable iterable0, Function function0) {
    }

    public static Observable zipArray(Function function0, boolean z, int v, ObservableSource[] arr_observableSource) {
    }

    public static Observable zipIterable(Iterable iterable0, Function function0, boolean z, int v) {
    }

    public final Observable zipWith(ObservableSource observableSource0, BiFunction biFunction0) {
    }

    public final Observable zipWith(ObservableSource observableSource0, BiFunction biFunction0, boolean z) {
    }

    public final Observable zipWith(ObservableSource observableSource0, BiFunction biFunction0, boolean z, int v) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable zipWith(Iterable iterable0, BiFunction biFunction0) {
        ObjectHelper.requireNonNull(iterable0, "other is null");
        ObjectHelper.requireNonNull(biFunction0, "zipper is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new ObservableZipIterable(this, iterable0, biFunction0));
    }

    class io.reactivex.Observable.1 {
        static final int[] $SwitchMap$io$reactivex$BackpressureStrategy;

        static {
        }
    }

}

