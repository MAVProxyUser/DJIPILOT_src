package dji.thirdparty.io.reactivex;

import dji.thirdparty.io.reactivex.annotations.BackpressureKind;
import dji.thirdparty.io.reactivex.annotations.BackpressureSupport;
import dji.thirdparty.io.reactivex.annotations.SchedulerSupport;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.Exceptions;
import dji.thirdparty.io.reactivex.flowables.ConnectableFlowable;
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
import dji.thirdparty.io.reactivex.functions.LongConsumer;
import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.io.reactivex.internal.functions.Functions;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.fuseable.ScalarCallable;
import dji.thirdparty.io.reactivex.internal.operators.flowable.BlockingFlowableIterable;
import dji.thirdparty.io.reactivex.internal.operators.flowable.BlockingFlowableMostRecent;
import dji.thirdparty.io.reactivex.internal.operators.flowable.BlockingFlowableNext;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableAmb;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableBlockingSubscribe;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableBufferExactBoundary;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableCombineLatest;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableConcatMap;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDebounce;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDelaySubscriptionOther;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableDematerialize;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableFlatMapSingle;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableFromFuture;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableIgnoreElementsCompletable;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableInternalHelper;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableJoin;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableNever;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReduceMaybe;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableReplay;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableScalarXMap;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableSingleSingle;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableSkipUntil;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableUnsubscribeOn;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableUsing;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableWindowTimed;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableWithLatestFromMany;
import dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableZipIterable;
import dji.thirdparty.io.reactivex.internal.subscribers.BlockingFirstSubscriber;
import dji.thirdparty.io.reactivex.internal.util.ArrayListSupplier;
import dji.thirdparty.io.reactivex.internal.util.ErrorMode;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import dji.thirdparty.io.reactivex.internal.util.HashMapSupplier;
import dji.thirdparty.io.reactivex.plugins.RxJavaPlugins;
import dji.thirdparty.io.reactivex.schedulers.Schedulers;
import dji.thirdparty.io.reactivex.subscribers.TestSubscriber;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public abstract class Flowable implements Publisher {
    static final int BUFFER_SIZE;

    static {
    }

    public final Single all(Predicate predicate0) {
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public static Flowable amb(Iterable iterable0) {
        ObjectHelper.requireNonNull(iterable0, "sources is null");
        return RxJavaPlugins.onAssembly(new FlowableAmb(null, iterable0));
    }

    public static Flowable ambArray(Publisher[] arr_publisher) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable ambWith(Publisher publisher0) {
        ObjectHelper.requireNonNull(publisher0, "other is null");
        return Flowable.ambArray(new Publisher[]{this, publisher0});
    }

    public final Single any(Predicate predicate0) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Object blockingFirst() {
        BlockingFirstSubscriber blockingFirstSubscriber0 = new BlockingFirstSubscriber();
        this.subscribe(blockingFirstSubscriber0);
        Object object0 = blockingFirstSubscriber0.blockingGet();
        if(object0 != null) {
            return object0;
        }
        throw new NoSuchElementException();
    }

    public final Object blockingFirst(Object object0) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final void blockingForEach(Consumer consumer0) {
        Iterator iterator0 = this.blockingIterable().iterator();
        while(iterator0.hasNext()) {
            try {
                Object object0 = iterator0.next();
                consumer0.accept(object0);
            }
            catch(Throwable throwable0) {
                Exceptions.throwIfFatal(throwable0);
                ((Disposable)iterator0).dispose();
                throw ExceptionHelper.wrapOrThrow(throwable0);
            }
        }
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Iterable blockingIterable() {
        return this.blockingIterable(0x80);
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Iterable blockingIterable(int v) {
        ObjectHelper.verifyPositive(v, "bufferSize");
        return new BlockingFlowableIterable(this, v);
    }

    public final Object blockingLast() {
    }

    public final Object blockingLast(Object object0) {
    }

    public final Iterable blockingLatest() {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Iterable blockingMostRecent(Object object0) {
        return new BlockingFlowableMostRecent(this, object0);
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Iterable blockingNext() {
        return new BlockingFlowableNext(this);
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Object blockingSingle() {
        return this.singleOrError().blockingGet();
    }

    public final Object blockingSingle(Object object0) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final void blockingSubscribe() {
        FlowableBlockingSubscribe.subscribe(this);
    }

    public final void blockingSubscribe(Consumer consumer0) {
    }

    public final void blockingSubscribe(Consumer consumer0, Consumer consumer1) {
    }

    public final void blockingSubscribe(Consumer consumer0, Consumer consumer1, Action action0) {
    }

    public final void blockingSubscribe(Subscriber subscriber0) {
    }

    public final Flowable buffer(int v) {
    }

    public final Flowable buffer(int v, int v1) {
    }

    public final Flowable buffer(int v, int v1, Callable callable0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable buffer(int v, Callable callable0) {
        return this.buffer(v, v, callable0);
    }

    public final Flowable buffer(long v, long v1, TimeUnit timeUnit0) {
    }

    public final Flowable buffer(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable buffer(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, Callable callable0) {
    }

    public final Flowable buffer(long v, TimeUnit timeUnit0) {
    }

    public final Flowable buffer(long v, TimeUnit timeUnit0, int v1) {
    }

    public final Flowable buffer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable buffer(long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1) {
    }

    public final Flowable buffer(long v, TimeUnit timeUnit0, Scheduler scheduler0, int v1, Callable callable0, boolean z) {
    }

    public final Flowable buffer(Flowable flowable0, Function function0) {
    }

    public final Flowable buffer(Flowable flowable0, Function function0, Callable callable0) {
    }

    public final Flowable buffer(Publisher publisher0) {
    }

    public final Flowable buffer(Publisher publisher0, int v) {
    }

    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final Flowable buffer(Publisher publisher0, Callable callable0) {
        ObjectHelper.requireNonNull(publisher0, "boundaryIndicator is null");
        ObjectHelper.requireNonNull(callable0, "bufferSupplier is null");
        return RxJavaPlugins.onAssembly(new FlowableBufferExactBoundary(this, publisher0, callable0));
    }

    public final Flowable buffer(Callable callable0) {
    }

    public final Flowable buffer(Callable callable0, Callable callable1) {
    }

    // String Decryptor: 10 succeeded, 0 failed
    public static int bufferSize() {
        return Flowable.BUFFER_SIZE;
    }

    public final Flowable cache() {
    }

    public final Flowable cacheWithInitialCapacity(int v) {
    }

    public final Flowable cast(Class class0) {
    }

    public final Single collect(Callable callable0, BiConsumer biConsumer0) {
    }

    public final Single collectInto(Object object0, BiConsumer biConsumer0) {
    }

    public static Flowable combineLatest(Function function0, Publisher[] arr_publisher) {
    }

    public static Flowable combineLatest(Publisher publisher0, Publisher publisher1, BiFunction biFunction0) {
    }

    public static Flowable combineLatest(Publisher publisher0, Publisher publisher1, Publisher publisher2, Function3 function30) {
    }

    public static Flowable combineLatest(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Function4 function40) {
    }

    public static Flowable combineLatest(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Publisher publisher4, Function5 function50) {
    }

    public static Flowable combineLatest(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Publisher publisher4, Publisher publisher5, Function6 function60) {
    }

    public static Flowable combineLatest(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Publisher publisher4, Publisher publisher5, Publisher publisher6, Function7 function70) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable combineLatest(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Publisher publisher4, Publisher publisher5, Publisher publisher6, Publisher publisher7, Function8 function80) {
        ObjectHelper.requireNonNull(publisher0, "source1 is null");
        ObjectHelper.requireNonNull(publisher1, "source2 is null");
        ObjectHelper.requireNonNull(publisher2, "source3 is null");
        ObjectHelper.requireNonNull(publisher3, "source4 is null");
        ObjectHelper.requireNonNull(publisher4, "source5 is null");
        ObjectHelper.requireNonNull(publisher5, "source6 is null");
        ObjectHelper.requireNonNull(publisher6, "source7 is null");
        ObjectHelper.requireNonNull(publisher7, "source8 is null");
        return Flowable.combineLatest(Functions.toFunction(function80), new Publisher[]{publisher0, publisher1, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7});
    }

    public static Flowable combineLatest(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Publisher publisher4, Publisher publisher5, Publisher publisher6, Publisher publisher7, Publisher publisher8, Function9 function90) {
    }

    public static Flowable combineLatest(Iterable iterable0, Function function0) {
    }

    public static Flowable combineLatest(Iterable iterable0, Function function0, int v) {
    }

    public static Flowable combineLatest(Publisher[] arr_publisher, Function function0) {
    }

    public static Flowable combineLatest(Publisher[] arr_publisher, Function function0, int v) {
    }

    public static Flowable combineLatestDelayError(Function function0, int v, Publisher[] arr_publisher) {
    }

    public static Flowable combineLatestDelayError(Function function0, Publisher[] arr_publisher) {
    }

    public static Flowable combineLatestDelayError(Iterable iterable0, Function function0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable combineLatestDelayError(Iterable iterable0, Function function0, int v) {
        ObjectHelper.requireNonNull(iterable0, "sources is null");
        ObjectHelper.requireNonNull(function0, "combiner is null");
        ObjectHelper.verifyPositive(v, "bufferSize");
        return RxJavaPlugins.onAssembly(new FlowableCombineLatest(iterable0, function0, v, true));
    }

    public static Flowable combineLatestDelayError(Publisher[] arr_publisher, Function function0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable combineLatestDelayError(Publisher[] arr_publisher, Function function0, int v) {
        ObjectHelper.requireNonNull(arr_publisher, "sources is null");
        ObjectHelper.requireNonNull(function0, "combiner is null");
        ObjectHelper.verifyPositive(v, "bufferSize");
        return arr_publisher.length == 0 ? Flowable.empty() : RxJavaPlugins.onAssembly(new FlowableCombineLatest(arr_publisher, function0, v, true));
    }

    public final Flowable compose(FlowableTransformer flowableTransformer0) {
    }

    public static Flowable concat(Publisher publisher0) {
    }

    public static Flowable concat(Publisher publisher0, int v) {
    }

    public static Flowable concat(Publisher publisher0, Publisher publisher1) {
    }

    public static Flowable concat(Publisher publisher0, Publisher publisher1, Publisher publisher2) {
    }

    public static Flowable concat(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3) {
    }

    public static Flowable concat(Iterable iterable0) {
    }

    public static Flowable concatArray(Publisher[] arr_publisher) {
    }

    public static Flowable concatArrayDelayError(Publisher[] arr_publisher) {
    }

    public static Flowable concatArrayEager(int v, int v1, Publisher[] arr_publisher) {
    }

    public static Flowable concatArrayEager(Publisher[] arr_publisher) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable concatDelayError(Publisher publisher0) {
        return Flowable.concatDelayError(publisher0, 0x80, true);
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable concatDelayError(Publisher publisher0, int v, boolean z) {
        return Flowable.fromPublisher(publisher0).concatMapDelayError(Functions.identity(), v, z);
    }

    public static Flowable concatDelayError(Iterable iterable0) {
    }

    public static Flowable concatEager(Publisher publisher0) {
    }

    public static Flowable concatEager(Publisher publisher0, int v, int v1) {
    }

    public static Flowable concatEager(Iterable iterable0) {
    }

    public static Flowable concatEager(Iterable iterable0, int v, int v1) {
    }

    public final Flowable concatMap(Function function0) {
    }

    public final Flowable concatMap(Function function0, int v) {
    }

    public final Flowable concatMapDelayError(Function function0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable concatMapDelayError(Function function0, int v, boolean z) {
        ObjectHelper.requireNonNull(function0, "mapper is null");
        if((this instanceof ScalarCallable)) {
            Object object0 = ((ScalarCallable)this).call();
            return object0 == null ? Flowable.empty() : FlowableScalarXMap.scalarXMap(object0, function0);
        }
        ObjectHelper.verifyPositive(v, "prefetch");
        return z ? RxJavaPlugins.onAssembly(new FlowableConcatMap(this, function0, v, ErrorMode.END)) : RxJavaPlugins.onAssembly(new FlowableConcatMap(this, function0, v, ErrorMode.BOUNDARY));
    }

    public final Flowable concatMapEager(Function function0) {
    }

    public final Flowable concatMapEager(Function function0, int v, int v1) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable concatMapEagerDelayError(Function function0, int v, int v1, boolean z) {
        return z ? RxJavaPlugins.onAssembly(new FlowableConcatMapEager(this, function0, v, v1, ErrorMode.END)) : RxJavaPlugins.onAssembly(new FlowableConcatMapEager(this, function0, v, v1, ErrorMode.BOUNDARY));
    }

    public final Flowable concatMapEagerDelayError(Function function0, boolean z) {
    }

    public final Flowable concatMapIterable(Function function0) {
    }

    public final Flowable concatMapIterable(Function function0, int v) {
    }

    public final Flowable concatWith(Publisher publisher0) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Single contains(Object object0) {
        ObjectHelper.requireNonNull(object0, "item is null");
        return this.any(Functions.equalsWith(object0));
    }

    public final Single count() {
    }

    public static Flowable create(FlowableOnSubscribe flowableOnSubscribe0, BackpressureStrategy backpressureStrategy0) {
    }

    public final Flowable debounce(long v, TimeUnit timeUnit0) {
    }

    public final Flowable debounce(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final Flowable debounce(Function function0) {
        ObjectHelper.requireNonNull(function0, "debounceIndicator is null");
        return RxJavaPlugins.onAssembly(new FlowableDebounce(this, function0));
    }

    public final Flowable defaultIfEmpty(Object object0) {
    }

    public static Flowable defer(Callable callable0) {
    }

    public final Flowable delay(long v, TimeUnit timeUnit0) {
    }

    public final Flowable delay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable delay(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    public final Flowable delay(long v, TimeUnit timeUnit0, boolean z) {
    }

    public final Flowable delay(Function function0) {
    }

    public final Flowable delay(Publisher publisher0, Function function0) {
    }

    public final Flowable delaySubscription(long v, TimeUnit timeUnit0) {
    }

    public final Flowable delaySubscription(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable delaySubscription(Publisher publisher0) {
        ObjectHelper.requireNonNull(publisher0, "subscriptionIndicator is null");
        return RxJavaPlugins.onAssembly(new FlowableDelaySubscriptionOther(this, publisher0));
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable dematerialize() {
        return RxJavaPlugins.onAssembly(new FlowableDematerialize(this));
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable distinct() {
        return this.distinct(Functions.identity(), Functions.createHashSet());
    }

    public final Flowable distinct(Function function0) {
    }

    public final Flowable distinct(Function function0, Callable callable0) {
    }

    public final Flowable distinctUntilChanged() {
    }

    public final Flowable distinctUntilChanged(BiPredicate biPredicate0) {
    }

    public final Flowable distinctUntilChanged(Function function0) {
    }

    public final Flowable doAfterTerminate(Action action0) {
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final Flowable doOnCancel(Action action0) {
        return this.doOnLifecycle(Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, action0);
    }

    public final Flowable doOnComplete(Action action0) {
    }

    private Flowable doOnEach(Consumer consumer0, Consumer consumer1, Action action0, Action action1) {
    }

    public final Flowable doOnEach(Consumer consumer0) {
    }

    public final Flowable doOnEach(Subscriber subscriber0) {
    }

    public final Flowable doOnError(Consumer consumer0) {
    }

    public final Flowable doOnLifecycle(Consumer consumer0, LongConsumer longConsumer0, Action action0) {
    }

    public final Flowable doOnNext(Consumer consumer0) {
    }

    public final Flowable doOnRequest(LongConsumer longConsumer0) {
    }

    public final Flowable doOnSubscribe(Consumer consumer0) {
    }

    public final Flowable doOnTerminate(Action action0) {
    }

    public final Maybe elementAt(long v) {
    }

    public final Single elementAt(long v, Object object0) {
    }

    public final Single elementAtOrError(long v) {
    }

    public static Flowable empty() {
    }

    public static Flowable error(Throwable throwable0) {
    }

    public static Flowable error(Callable callable0) {
    }

    public final Flowable filter(Predicate predicate0) {
    }

    public final Single first(Object object0) {
    }

    public final Maybe firstElement() {
    }

    public final Single firstOrError() {
    }

    public final Flowable flatMap(Function function0) {
    }

    public final Flowable flatMap(Function function0, int v) {
    }

    public final Flowable flatMap(Function function0, BiFunction biFunction0) {
    }

    public final Flowable flatMap(Function function0, BiFunction biFunction0, int v) {
    }

    public final Flowable flatMap(Function function0, BiFunction biFunction0, boolean z) {
    }

    public final Flowable flatMap(Function function0, BiFunction biFunction0, boolean z, int v) {
    }

    public final Flowable flatMap(Function function0, BiFunction biFunction0, boolean z, int v, int v1) {
    }

    public final Flowable flatMap(Function function0, Function function1, Callable callable0) {
    }

    public final Flowable flatMap(Function function0, Function function1, Callable callable0, int v) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable flatMap(Function function0, boolean z) {
        return this.flatMap(function0, z, 0x80, 0x80);
    }

    public final Flowable flatMap(Function function0, boolean z, int v) {
    }

    public final Flowable flatMap(Function function0, boolean z, int v, int v1) {
    }

    public final Completable flatMapCompletable(Function function0) {
    }

    public final Completable flatMapCompletable(Function function0, boolean z, int v) {
    }

    public final Flowable flatMapIterable(Function function0) {
    }

    public final Flowable flatMapIterable(Function function0, int v) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable flatMapIterable(Function function0, BiFunction biFunction0) {
        ObjectHelper.requireNonNull(function0, "mapper is null");
        ObjectHelper.requireNonNull(biFunction0, "resultSelector is null");
        return this.flatMap(FlowableInternalHelper.flatMapIntoIterable(function0), biFunction0, false, 0x80, 0x80);
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable flatMapIterable(Function function0, BiFunction biFunction0, int v) {
        ObjectHelper.requireNonNull(function0, "mapper is null");
        ObjectHelper.requireNonNull(biFunction0, "resultSelector is null");
        return this.flatMap(FlowableInternalHelper.flatMapIntoIterable(function0), biFunction0, false, 0x80, v);
    }

    public final Flowable flatMapMaybe(Function function0) {
    }

    public final Flowable flatMapMaybe(Function function0, boolean z, int v) {
    }

    public final Flowable flatMapSingle(Function function0) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Flowable flatMapSingle(Function function0, boolean z, int v) {
        ObjectHelper.requireNonNull(function0, "mapper is null");
        ObjectHelper.verifyPositive(v, "maxConcurrency");
        return RxJavaPlugins.onAssembly(new FlowableFlatMapSingle(this, function0, z, v));
    }

    public final Disposable forEach(Consumer consumer0) {
    }

    public final Disposable forEachWhile(Predicate predicate0) {
    }

    public final Disposable forEachWhile(Predicate predicate0, Consumer consumer0) {
    }

    public final Disposable forEachWhile(Predicate predicate0, Consumer consumer0, Action action0) {
    }

    public static Flowable fromArray(Object[] arr_object) {
    }

    public static Flowable fromCallable(Callable callable0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable fromFuture(Future future0) {
        ObjectHelper.requireNonNull(future0, "future is null");
        return RxJavaPlugins.onAssembly(new FlowableFromFuture(future0, 0L, null));
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable fromFuture(Future future0, long v, TimeUnit timeUnit0) {
        ObjectHelper.requireNonNull(future0, "future is null");
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        return RxJavaPlugins.onAssembly(new FlowableFromFuture(future0, v, timeUnit0));
    }

    public static Flowable fromFuture(Future future0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Flowable fromFuture(Future future0, Scheduler scheduler0) {
    }

    public static Flowable fromIterable(Iterable iterable0) {
    }

    public static Flowable fromPublisher(Publisher publisher0) {
    }

    public static Flowable generate(Consumer consumer0) {
    }

    public static Flowable generate(Callable callable0, BiConsumer biConsumer0) {
    }

    public static Flowable generate(Callable callable0, BiConsumer biConsumer0, Consumer consumer0) {
    }

    public static Flowable generate(Callable callable0, BiFunction biFunction0) {
    }

    public static Flowable generate(Callable callable0, BiFunction biFunction0, Consumer consumer0) {
    }

    public final Flowable groupBy(Function function0) {
    }

    public final Flowable groupBy(Function function0, Function function1) {
    }

    public final Flowable groupBy(Function function0, Function function1, boolean z) {
    }

    public final Flowable groupBy(Function function0, Function function1, boolean z, int v) {
    }

    public final Flowable groupBy(Function function0, boolean z) {
    }

    public final Flowable groupJoin(Publisher publisher0, Function function0, Function function1, BiFunction biFunction0) {
    }

    public final Flowable hide() {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Completable ignoreElements() {
        return RxJavaPlugins.onAssembly(new FlowableIgnoreElementsCompletable(this));
    }

    public static Flowable interval(long v, long v1, TimeUnit timeUnit0) {
    }

    public static Flowable interval(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Flowable interval(long v, TimeUnit timeUnit0) {
    }

    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public static Flowable interval(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        return Flowable.interval(v, v, timeUnit0, scheduler0);
    }

    public static Flowable intervalRange(long v, long v1, long v2, long v3, TimeUnit timeUnit0) {
    }

    public static Flowable intervalRange(long v, long v1, long v2, long v3, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Single isEmpty() {
        return this.all(Functions.alwaysFalse());
    }

    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final Flowable join(Publisher publisher0, Function function0, Function function1, BiFunction biFunction0) {
        return RxJavaPlugins.onAssembly(new FlowableJoin(this, publisher0, function0, function1, biFunction0));
    }

    public static Flowable just(Object object0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable just(Object object0, Object object1) {
        ObjectHelper.requireNonNull(object0, "The first item is null");
        ObjectHelper.requireNonNull(object1, "The second item is null");
        return Flowable.fromArray(new Object[]{object0, object1});
    }

    public static Flowable just(Object object0, Object object1, Object object2) {
    }

    public static Flowable just(Object object0, Object object1, Object object2, Object object3) {
    }

    public static Flowable just(Object object0, Object object1, Object object2, Object object3, Object object4) {
    }

    public static Flowable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
    }

    public static Flowable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6) {
    }

    public static Flowable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
    }

    public static Flowable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8) {
    }

    public static Flowable just(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9) {
    }

    public final Single last(Object object0) {
    }

    public final Maybe lastElement() {
    }

    public final Single lastOrError() {
    }

    public final Flowable lift(FlowableOperator flowableOperator0) {
    }

    public final Flowable map(Function function0) {
    }

    public final Flowable materialize() {
    }

    public static Flowable merge(Publisher publisher0) {
    }

    public static Flowable merge(Publisher publisher0, int v) {
    }

    public static Flowable merge(Publisher publisher0, Publisher publisher1) {
    }

    public static Flowable merge(Publisher publisher0, Publisher publisher1, Publisher publisher2) {
    }

    public static Flowable merge(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3) {
    }

    public static Flowable merge(Iterable iterable0) {
    }

    public static Flowable merge(Iterable iterable0, int v) {
    }

    public static Flowable merge(Iterable iterable0, int v, int v1) {
    }

    public static Flowable mergeArray(int v, int v1, Publisher[] arr_publisher) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable mergeArray(Publisher[] arr_publisher) {
        return Flowable.fromArray(arr_publisher).flatMap(Functions.identity(), arr_publisher.length);
    }

    public static Flowable mergeArrayDelayError(int v, int v1, Publisher[] arr_publisher) {
    }

    public static Flowable mergeArrayDelayError(Publisher[] arr_publisher) {
    }

    public static Flowable mergeDelayError(Publisher publisher0) {
    }

    public static Flowable mergeDelayError(Publisher publisher0, int v) {
    }

    public static Flowable mergeDelayError(Publisher publisher0, Publisher publisher1) {
    }

    public static Flowable mergeDelayError(Publisher publisher0, Publisher publisher1, Publisher publisher2) {
    }

    public static Flowable mergeDelayError(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable mergeDelayError(Iterable iterable0) {
        return Flowable.fromIterable(iterable0).flatMap(Functions.identity(), true);
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable mergeDelayError(Iterable iterable0, int v) {
        return Flowable.fromIterable(iterable0).flatMap(Functions.identity(), true, v);
    }

    public static Flowable mergeDelayError(Iterable iterable0, int v, int v1) {
    }

    public final Flowable mergeWith(Publisher publisher0) {
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public static Flowable never() {
        return RxJavaPlugins.onAssembly(FlowableNever.INSTANCE);
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final Flowable observeOn(Scheduler scheduler0) {
        return this.observeOn(scheduler0, false, 0x80);
    }

    public final Flowable observeOn(Scheduler scheduler0, boolean z) {
    }

    public final Flowable observeOn(Scheduler scheduler0, boolean z, int v) {
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final Flowable ofType(Class class0) {
        ObjectHelper.requireNonNull(class0, "clazz is null");
        return this.filter(Functions.isInstanceOf(class0)).cast(class0);
    }

    public final Flowable onBackpressureBuffer() {
    }

    public final Flowable onBackpressureBuffer(int v) {
    }

    public final Flowable onBackpressureBuffer(int v, Action action0) {
    }

    public final Flowable onBackpressureBuffer(int v, boolean z) {
    }

    public final Flowable onBackpressureBuffer(int v, boolean z, boolean z1) {
    }

    public final Flowable onBackpressureBuffer(int v, boolean z, boolean z1, Action action0) {
    }

    public final Flowable onBackpressureBuffer(long v, Action action0, BackpressureOverflowStrategy backpressureOverflowStrategy0) {
    }

    public final Flowable onBackpressureBuffer(boolean z) {
    }

    public final Flowable onBackpressureDrop() {
    }

    public final Flowable onBackpressureDrop(Consumer consumer0) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Flowable onBackpressureLatest() {
        return RxJavaPlugins.onAssembly(new FlowableOnBackpressureLatest(this));
    }

    public final Flowable onErrorResumeNext(Function function0) {
    }

    public final Flowable onErrorResumeNext(Publisher publisher0) {
    }

    public final Flowable onErrorReturn(Function function0) {
    }

    public final Flowable onErrorReturnItem(Object object0) {
    }

    public final Flowable onExceptionResumeNext(Publisher publisher0) {
    }

    public final Flowable onTerminateDetach() {
    }

    public final Flowable publish(Function function0) {
    }

    public final Flowable publish(Function function0, int v) {
    }

    public final ConnectableFlowable publish() {
    }

    public final ConnectableFlowable publish(int v) {
    }

    public static Flowable range(int v, int v1) {
    }

    public static Flowable rangeLong(long v, long v1) {
    }

    public final Flowable rebatchRequests(int v) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Maybe reduce(BiFunction biFunction0) {
        ObjectHelper.requireNonNull(biFunction0, "reducer is null");
        return RxJavaPlugins.onAssembly(new FlowableReduceMaybe(this, biFunction0));
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Single reduce(Object object0, BiFunction biFunction0) {
        return RxJavaPlugins.onAssembly(new FlowableSingleSingle(this.scan(object0, biFunction0).takeLast(1), null));
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Single reduceWith(Callable callable0, BiFunction biFunction0) {
        return RxJavaPlugins.onAssembly(new FlowableSingleSingle(this.scanWith(callable0, biFunction0).takeLast(1), null));
    }

    public final Flowable repeat() {
    }

    public final Flowable repeat(long v) {
    }

    public final Flowable repeatUntil(BooleanSupplier booleanSupplier0) {
    }

    public final Flowable repeatWhen(Function function0) {
    }

    public final Flowable replay(Function function0) {
    }

    public final Flowable replay(Function function0, int v) {
    }

    public final Flowable replay(Function function0, int v, long v1, TimeUnit timeUnit0) {
    }

    public final Flowable replay(Function function0, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable replay(Function function0, int v, Scheduler scheduler0) {
    }

    public final Flowable replay(Function function0, long v, TimeUnit timeUnit0) {
    }

    public final Flowable replay(Function function0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable replay(Function function0, Scheduler scheduler0) {
    }

    public final ConnectableFlowable replay() {
    }

    public final ConnectableFlowable replay(int v) {
    }

    public final ConnectableFlowable replay(int v, long v1, TimeUnit timeUnit0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final ConnectableFlowable replay(int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        ObjectHelper.verifyPositive(v, "bufferSize");
        return FlowableReplay.create(this, v1, timeUnit0, scheduler0, v);
    }

    public final ConnectableFlowable replay(int v, Scheduler scheduler0) {
    }

    public final ConnectableFlowable replay(long v, TimeUnit timeUnit0) {
    }

    public final ConnectableFlowable replay(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final ConnectableFlowable replay(Scheduler scheduler0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable retry() {
        return this.retry(0x7FFFFFFFFFFFFFFFL, Functions.alwaysTrue());
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable retry(long v) {
        return this.retry(v, Functions.alwaysTrue());
    }

    public final Flowable retry(long v, Predicate predicate0) {
    }

    public final Flowable retry(BiPredicate biPredicate0) {
    }

    public final Flowable retry(Predicate predicate0) {
    }

    public final Flowable retryUntil(BooleanSupplier booleanSupplier0) {
    }

    public final Flowable retryWhen(Function function0) {
    }

    public final void safeSubscribe(Subscriber subscriber0) {
    }

    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    public final Flowable sample(long v, TimeUnit timeUnit0) {
        return this.sample(v, timeUnit0, Schedulers.computation());
    }

    public final Flowable sample(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable sample(Publisher publisher0) {
    }

    public final Flowable scan(BiFunction biFunction0) {
    }

    public final Flowable scan(Object object0, BiFunction biFunction0) {
    }

    public final Flowable scanWith(Callable callable0, BiFunction biFunction0) {
    }

    public static Single sequenceEqual(Publisher publisher0, Publisher publisher1) {
    }

    public static Single sequenceEqual(Publisher publisher0, Publisher publisher1, int v) {
    }

    public static Single sequenceEqual(Publisher publisher0, Publisher publisher1, BiPredicate biPredicate0) {
    }

    public static Single sequenceEqual(Publisher publisher0, Publisher publisher1, BiPredicate biPredicate0, int v) {
    }

    public final Flowable serialize() {
    }

    public final Flowable share() {
    }

    public final Single single(Object object0) {
    }

    public final Maybe singleElement() {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Single singleOrError() {
        return RxJavaPlugins.onAssembly(new FlowableSingleSingle(this, null));
    }

    public final Flowable skip(long v) {
    }

    public final Flowable skip(long v, TimeUnit timeUnit0) {
    }

    public final Flowable skip(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable skipLast(int v) {
    }

    public final Flowable skipLast(long v, TimeUnit timeUnit0) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("custom")
    public final Flowable skipLast(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        return this.skipLast(v, timeUnit0, scheduler0, false, Flowable.bufferSize());
    }

    public final Flowable skipLast(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    public final Flowable skipLast(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z, int v1) {
    }

    public final Flowable skipLast(long v, TimeUnit timeUnit0, boolean z) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable skipUntil(Publisher publisher0) {
        ObjectHelper.requireNonNull(publisher0, "other is null");
        return RxJavaPlugins.onAssembly(new FlowableSkipUntil(this, publisher0));
    }

    public final Flowable skipWhile(Predicate predicate0) {
    }

    public final Flowable sorted() {
    }

    public final Flowable sorted(Comparator comparator0) {
    }

    public final Flowable startWith(Publisher publisher0) {
    }

    public final Flowable startWith(Iterable iterable0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable startWith(Object object0) {
        ObjectHelper.requireNonNull(object0, "item is null");
        return Flowable.concatArray(new Publisher[]{Flowable.just(object0), this});
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable startWithArray(Object[] arr_object) {
        Flowable flowable0 = Flowable.fromArray(arr_object);
        return flowable0 == Flowable.empty() ? RxJavaPlugins.onAssembly(this) : Flowable.concatArray(new Publisher[]{flowable0, this});
    }

    public final Disposable subscribe() {
    }

    public final Disposable subscribe(Consumer consumer0) {
    }

    public final Disposable subscribe(Consumer consumer0, Consumer consumer1) {
    }

    public final Disposable subscribe(Consumer consumer0, Consumer consumer1, Action action0) {
    }

    public final Disposable subscribe(Consumer consumer0, Consumer consumer1, Action action0, Consumer consumer2) {
    }

    @Override  // dji.thirdparty.org.reactivestreams.Publisher
    public final void subscribe(Subscriber subscriber0) {
    }

    protected abstract void subscribeActual(Subscriber arg1);

    public final Flowable subscribeOn(Scheduler scheduler0) {
    }

    public final Subscriber subscribeWith(Subscriber subscriber0) {
    }

    public final Flowable switchIfEmpty(Publisher publisher0) {
    }

    public final Flowable switchMap(Function function0) {
    }

    public final Flowable switchMap(Function function0, int v) {
    }

    Flowable switchMap0(Function function0, int v, boolean z) {
    }

    public final Flowable switchMapDelayError(Function function0) {
    }

    public final Flowable switchMapDelayError(Function function0, int v) {
    }

    public static Flowable switchOnNext(Publisher publisher0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable switchOnNext(Publisher publisher0, int v) {
        return Flowable.fromPublisher(publisher0).switchMap(Functions.identity(), v);
    }

    public static Flowable switchOnNextDelayError(Publisher publisher0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable switchOnNextDelayError(Publisher publisher0, int v) {
        return Flowable.fromPublisher(publisher0).switchMapDelayError(Functions.identity(), v);
    }

    public final Flowable take(long v) {
    }

    public final Flowable take(long v, TimeUnit timeUnit0) {
    }

    public final Flowable take(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable takeLast(int v) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable takeLast(long v, long v1, TimeUnit timeUnit0) {
        return this.takeLast(v, v1, timeUnit0, Schedulers.computation(), false, Flowable.bufferSize());
    }

    public final Flowable takeLast(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable takeLast(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, boolean z, int v2) {
    }

    public final Flowable takeLast(long v, TimeUnit timeUnit0) {
    }

    public final Flowable takeLast(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable takeLast(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    public final Flowable takeLast(long v, TimeUnit timeUnit0, Scheduler scheduler0, boolean z, int v1) {
        return this.takeLast(0x7FFFFFFFFFFFFFFFL, v, timeUnit0, scheduler0, z, v1);
    }

    public final Flowable takeLast(long v, TimeUnit timeUnit0, boolean z) {
    }

    public final Flowable takeUntil(Predicate predicate0) {
    }

    public final Flowable takeUntil(Publisher publisher0) {
    }

    public final Flowable takeWhile(Predicate predicate0) {
    }

    public final TestSubscriber test() {
    }

    public final TestSubscriber test(long v) {
    }

    public final TestSubscriber test(long v, boolean z) {
    }

    public final Flowable throttleFirst(long v, TimeUnit timeUnit0) {
    }

    public final Flowable throttleFirst(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable throttleLast(long v, TimeUnit timeUnit0) {
    }

    public final Flowable throttleLast(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable throttleWithTimeout(long v, TimeUnit timeUnit0) {
    }

    public final Flowable throttleWithTimeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable timeInterval() {
    }

    public final Flowable timeInterval(Scheduler scheduler0) {
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final Flowable timeInterval(TimeUnit timeUnit0) {
        return this.timeInterval(timeUnit0, Schedulers.computation());
    }

    public final Flowable timeInterval(TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("io.reactivex:computation")
    public final Flowable timeout(long v, TimeUnit timeUnit0) {
        return this.timeout0(v, timeUnit0, null, Schedulers.computation());
    }

    public final Flowable timeout(long v, TimeUnit timeUnit0, Flowable flowable0) {
    }

    public final Flowable timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable timeout(long v, TimeUnit timeUnit0, Scheduler scheduler0, Flowable flowable0) {
    }

    public final Flowable timeout(Function function0) {
    }

    public final Flowable timeout(Function function0, Flowable flowable0) {
    }

    public final Flowable timeout(Publisher publisher0, Function function0) {
    }

    public final Flowable timeout(Publisher publisher0, Function function0, Publisher publisher1) {
    }

    private Flowable timeout0(long v, TimeUnit timeUnit0, Flowable flowable0, Scheduler scheduler0) {
    }

    private Flowable timeout0(Publisher publisher0, Function function0, Publisher publisher1) {
    }

    public static Flowable timer(long v, TimeUnit timeUnit0) {
    }

    public static Flowable timer(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final Flowable timestamp() {
        return this.timestamp(TimeUnit.MILLISECONDS, Schedulers.computation());
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final Flowable timestamp(Scheduler scheduler0) {
        return this.timestamp(TimeUnit.MILLISECONDS, scheduler0);
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final Flowable timestamp(TimeUnit timeUnit0) {
        return this.timestamp(timeUnit0, Schedulers.computation());
    }

    public final Flowable timestamp(TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Object to(Function function0) {
    }

    public final Future toFuture() {
    }

    public final Single toList() {
    }

    public final Single toList(int v) {
    }

    public final Single toList(Callable callable0) {
    }

    public final Single toMap(Function function0) {
    }

    public final Single toMap(Function function0, Function function1) {
    }

    public final Single toMap(Function function0, Function function1, Callable callable0) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Single toMultimap(Function function0) {
        return this.toMultimap(function0, Functions.identity(), HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    public final Single toMultimap(Function function0, Function function1) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Single toMultimap(Function function0, Function function1, Callable callable0) {
        return this.toMultimap(function0, function1, callable0, ArrayListSupplier.asFunction());
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Single toMultimap(Function function0, Function function1, Callable callable0, Function function2) {
        ObjectHelper.requireNonNull(function0, "keySelector is null");
        ObjectHelper.requireNonNull(function1, "valueSelector is null");
        ObjectHelper.requireNonNull(callable0, "mapSupplier is null");
        ObjectHelper.requireNonNull(function2, "collectionFactory is null");
        return this.collect(callable0, Functions.toMultimapKeyValueSelector(function0, function1, function2));
    }

    public final Observable toObservable() {
    }

    public final Single toSortedList() {
    }

    public final Single toSortedList(int v) {
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Single toSortedList(Comparator comparator0) {
        ObjectHelper.requireNonNull(comparator0, "comparator is null");
        return this.toList().map(Functions.listSorter(comparator0));
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final Single toSortedList(Comparator comparator0, int v) {
        ObjectHelper.requireNonNull(comparator0, "comparator is null");
        return this.toList(v).map(Functions.listSorter(comparator0));
    }

    public static Flowable unsafeCreate(Publisher publisher0) {
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("custom")
    public final Flowable unsubscribeOn(Scheduler scheduler0) {
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        return RxJavaPlugins.onAssembly(new FlowableUnsubscribeOn(this, scheduler0));
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public static Flowable using(Callable callable0, Function function0, Consumer consumer0) {
        return Flowable.using(callable0, function0, consumer0, true);
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public static Flowable using(Callable callable0, Function function0, Consumer consumer0, boolean z) {
        ObjectHelper.requireNonNull(callable0, "resourceSupplier is null");
        ObjectHelper.requireNonNull(function0, "sourceSupplier is null");
        ObjectHelper.requireNonNull(consumer0, "disposer is null");
        return RxJavaPlugins.onAssembly(new FlowableUsing(callable0, function0, consumer0, z));
    }

    public final Flowable window(long v) {
    }

    public final Flowable window(long v, long v1) {
    }

    public final Flowable window(long v, long v1, int v2) {
    }

    public final Flowable window(long v, long v1, TimeUnit timeUnit0) {
    }

    public final Flowable window(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable window(long v, long v1, TimeUnit timeUnit0, Scheduler scheduler0, int v2) {
    }

    public final Flowable window(long v, TimeUnit timeUnit0) {
    }

    public final Flowable window(long v, TimeUnit timeUnit0, long v1) {
    }

    public final Flowable window(long v, TimeUnit timeUnit0, long v1, boolean z) {
    }

    public final Flowable window(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Flowable window(long v, TimeUnit timeUnit0, Scheduler scheduler0, long v1) {
    }

    public final Flowable window(long v, TimeUnit timeUnit0, Scheduler scheduler0, long v1, boolean z) {
    }

    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    public final Flowable window(long v, TimeUnit timeUnit0, Scheduler scheduler0, long v1, boolean z, int v2) {
        ObjectHelper.verifyPositive(v2, "bufferSize");
        ObjectHelper.requireNonNull(scheduler0, "scheduler is null");
        ObjectHelper.requireNonNull(timeUnit0, "unit is null");
        ObjectHelper.verifyPositive(v1, "count");
        return RxJavaPlugins.onAssembly(new FlowableWindowTimed(this, v, v, timeUnit0, scheduler0, v1, v2, z));
    }

    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    public final Flowable window(Publisher publisher0) {
        return this.window(publisher0, 0x80);
    }

    public final Flowable window(Publisher publisher0, int v) {
    }

    public final Flowable window(Publisher publisher0, Function function0) {
    }

    public final Flowable window(Publisher publisher0, Function function0, int v) {
    }

    public final Flowable window(Callable callable0) {
    }

    public final Flowable window(Callable callable0, int v) {
    }

    public final Flowable withLatestFrom(Publisher publisher0, BiFunction biFunction0) {
    }

    public final Flowable withLatestFrom(Publisher publisher0, Publisher publisher1, Function3 function30) {
    }

    public final Flowable withLatestFrom(Publisher publisher0, Publisher publisher1, Publisher publisher2, Function4 function40) {
    }

    public final Flowable withLatestFrom(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Function5 function50) {
    }

    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final Flowable withLatestFrom(Iterable iterable0, Function function0) {
        ObjectHelper.requireNonNull(iterable0, "others is null");
        ObjectHelper.requireNonNull(function0, "combiner is null");
        return RxJavaPlugins.onAssembly(new FlowableWithLatestFromMany(this, iterable0, function0));
    }

    public final Flowable withLatestFrom(Publisher[] arr_publisher, Function function0) {
    }

    public static Flowable zip(Publisher publisher0, Function function0) {
    }

    public static Flowable zip(Publisher publisher0, Publisher publisher1, BiFunction biFunction0) {
    }

    public static Flowable zip(Publisher publisher0, Publisher publisher1, BiFunction biFunction0, boolean z) {
    }

    public static Flowable zip(Publisher publisher0, Publisher publisher1, BiFunction biFunction0, boolean z, int v) {
    }

    public static Flowable zip(Publisher publisher0, Publisher publisher1, Publisher publisher2, Function3 function30) {
    }

    public static Flowable zip(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Function4 function40) {
    }

    public static Flowable zip(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Publisher publisher4, Function5 function50) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public static Flowable zip(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Publisher publisher4, Publisher publisher5, Function6 function60) {
        ObjectHelper.requireNonNull(publisher0, "source1 is null");
        ObjectHelper.requireNonNull(publisher1, "source2 is null");
        ObjectHelper.requireNonNull(publisher2, "source3 is null");
        ObjectHelper.requireNonNull(publisher3, "source4 is null");
        ObjectHelper.requireNonNull(publisher4, "source5 is null");
        ObjectHelper.requireNonNull(publisher5, "source6 is null");
        return Flowable.zipArray(Functions.toFunction(function60), false, Flowable.bufferSize(), new Publisher[]{publisher0, publisher1, publisher2, publisher3, publisher4, publisher5});
    }

    public static Flowable zip(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Publisher publisher4, Publisher publisher5, Publisher publisher6, Function7 function70) {
    }

    public static Flowable zip(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Publisher publisher4, Publisher publisher5, Publisher publisher6, Publisher publisher7, Function8 function80) {
    }

    public static Flowable zip(Publisher publisher0, Publisher publisher1, Publisher publisher2, Publisher publisher3, Publisher publisher4, Publisher publisher5, Publisher publisher6, Publisher publisher7, Publisher publisher8, Function9 function90) {
    }

    public static Flowable zip(Iterable iterable0, Function function0) {
    }

    public static Flowable zipArray(Function function0, boolean z, int v, Publisher[] arr_publisher) {
    }

    public static Flowable zipIterable(Iterable iterable0, Function function0, boolean z, int v) {
    }

    public final Flowable zipWith(Publisher publisher0, BiFunction biFunction0) {
    }

    public final Flowable zipWith(Publisher publisher0, BiFunction biFunction0, boolean z) {
    }

    public final Flowable zipWith(Publisher publisher0, BiFunction biFunction0, boolean z, int v) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final Flowable zipWith(Iterable iterable0, BiFunction biFunction0) {
        ObjectHelper.requireNonNull(iterable0, "other is null");
        ObjectHelper.requireNonNull(biFunction0, "zipper is null");
        return RxJavaPlugins.onAssembly(new FlowableZipIterable(this, iterable0, biFunction0));
    }
}

