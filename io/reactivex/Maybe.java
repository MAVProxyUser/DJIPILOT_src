package io.reactivex;

import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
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
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.observers.BlockingMultiObserver;
import io.reactivex.internal.operators.flowable.FlowableFlatMapPublisher;
import io.reactivex.internal.operators.maybe.MaybeAmb;
import io.reactivex.internal.operators.maybe.MaybeCreate;
import io.reactivex.internal.operators.maybe.MaybeDetach;
import io.reactivex.internal.operators.maybe.MaybeDoOnEvent;
import io.reactivex.internal.operators.maybe.MaybeEmpty;
import io.reactivex.internal.operators.maybe.MaybeEqualSingle;
import io.reactivex.internal.operators.maybe.MaybeFlatMapBiSelector;
import io.reactivex.internal.operators.maybe.MaybeFlatMapIterableFlowable;
import io.reactivex.internal.operators.maybe.MaybeFromAction;
import io.reactivex.internal.operators.maybe.MaybeFromCallable;
import io.reactivex.internal.operators.maybe.MaybeFromCompletable;
import io.reactivex.internal.operators.maybe.MaybeFromFuture;
import io.reactivex.internal.operators.maybe.MaybePeek;
import io.reactivex.internal.operators.maybe.MaybeSwitchIfEmpty;
import io.reactivex.internal.operators.maybe.MaybeTimeoutMaybe;
import io.reactivex.internal.operators.maybe.MaybeTimeoutPublisher;
import io.reactivex.internal.operators.maybe.MaybeToFlowable;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.maybe.MaybeToPublisher;
import io.reactivex.internal.operators.maybe.MaybeUnsafeCreate;
import io.reactivex.observers.TestObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;

public abstract class Maybe implements MaybeSource {
    public final Maybe Illllllllllllllllllllll(Class class0) {
    }

    public final Maybe Illlllllllllllllllllllll(Class class0) {
    }

    public final Maybe Kkkkkkkkkkkk(Function function0) {
    }

    public final Maybe Kkkkkkkkkkkkk(Function function0) {
    }

    public final Maybe Kkkkkkkkkkkkkk(Function function0) {
    }

    public final Maybe Kkkkkkkkkkkkkkk(Function function0) {
    }

    public final Maybe Kkkkkkkkkkkkkkkk(Function function0) {
    }

    public final Single Kkkkkkkkkkkkkkkkk(Function function0) {
    }

    public final Flowable Kkkkkkkkkkkkkkkkkk(Function function0) {
    }

    public final Observable Kkkkkkkkkkkkkkkkkkk(Function function0) {
    }

    public final Observable Kkkkkkkkkkkkkkkkkkkk(Function function0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public final Flowable Kkkkkkkkkkkkkkkkkkkkk(Function function0) {
        ObjectHelper.requireNonNull(function0, "mapper is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwww(new MaybeFlatMapIterableFlowable(this, function0));
    }

    public final Maybe Kkkkkkkkkkkkkkkkkkkkkk(Function function0) {
    }

    public final Maybe Kkkkkkkkkkkkkkkkkkkkkkk(Function function0) {
    }

    public final Maybe Wwww(Publisher publisher0) {
    }

    public final Maybe Wwwww(long v, TimeUnit timeUnit0) {
    }

    public final Maybe Wwwww(Publisher publisher0) {
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final Maybe Wwwwww(long v, TimeUnit timeUnit0) {
        return this.Wwwwwwwwww(v, timeUnit0, Schedulers.ekK());
    }

    public final Maybe Wwwwww(Publisher publisher0) {
    }

    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    public final Maybe Wwwwwww(long v, TimeUnit timeUnit0) {
        return this.Wwwwwwwwwww(v, timeUnit0, Schedulers.ekK());
    }

    public final Maybe Wwwwwww(Publisher publisher0) {
    }

    public static Maybe Wwwwwwww(long v, TimeUnit timeUnit0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public final Flowable Wwwwwwwww(Function function0) {
        return this.ehz().Wwwwwwwww(function0);
    }

    public final Maybe Wwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Maybe Wwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public final Maybe Wwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Maybe Wwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Maybe Wwwwwwwwwwwwwww(Runnable runnable0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Maybe Wwwwwwwwwwwwwwww(Iterable iterable0) {
        ObjectHelper.requireNonNull(iterable0, "sources is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeAmb(null, iterable0));
    }

    public static Flowable Wwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwww(Action action0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Maybe Wwwwwwwwwwwwwwwwwww(Callable callable0) {
        ObjectHelper.requireNonNull(callable0, "callable is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeFromCallable(callable0));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe Wwwwwwwwwwwwwwwwwww(Action action0) {
        Action action1 = (Action)ObjectHelper.requireNonNull(action0, "onDispose is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybePeek(this, Functions.eiD(), Functions.eiD(), Functions.eiD(), Functions.nic, Functions.nic, action1));
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwww(Callable callable0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwww(Action action0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwww(Callable callable0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwww(Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe Wwwwwwwwwwwwwwwwwwwww(Action action0) {
        Action action1 = (Action)ObjectHelper.requireNonNull(action0, "onAfterTerminate is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybePeek(this, Functions.eiD(), Functions.eiD(), Functions.eiD(), Functions.nic, action1, Functions.nic));
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Maybe Wwwwwwwwwwwwwwwwwwwwww(Action action0) {
        ObjectHelper.requireNonNull(action0, "run is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeFromAction(action0));
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwww(Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe Wwwwwwwwwwwwwwwwwwwwww(Consumer consumer0) {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybePeek(this, ((Consumer)ObjectHelper.requireNonNull(consumer0, "onSubscribe is null")), Functions.eiD(), Functions.eiD(), Functions.nic, Functions.nic, Functions.nic));
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwww(Scheduler scheduler0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe Wwwwwwwwwwwwwwwwwwwwwww(Consumer consumer0) {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybePeek(this, Functions.eiD(), Functions.eiD(), ((Consumer)ObjectHelper.requireNonNull(consumer0, "onError is null")), Functions.nic, Functions.nic, Functions.nic));
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwww(CompletableSource completableSource0) {
        ObjectHelper.requireNonNull(completableSource0, "completableSource is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeFromCompletable(completableSource0));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
        ObjectHelper.requireNonNull(maybeSource0, "other is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeSwitchIfEmpty(this, maybeSource0));
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwww(Consumer consumer0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwww(Predicate predicate0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7FFFFFFFFFFFFFFFL, predicate0);
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
        ObjectHelper.requireNonNull(maybeSource0, "next is null");
        return this.Kkkkkkkkkkkkkk(Functions.fG(maybeSource0));
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwww(Predicate predicate0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
        return Flowable.Wwwwwwwwwwwwwwwwwwwwwwwww(publisher0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeToPublisher.instance());
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwww(Predicate predicate0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
        if((maybeSource0 instanceof Maybe)) {
            return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Maybe)maybeSource0));
        }
        ObjectHelper.requireNonNull(maybeSource0, "onSubscribe is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeUnsafeCreate(maybeSource0));
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, int v) {
        ObjectHelper.requireNonNull(publisher0, "source is null");
        ObjectHelper.verifyPositive(v, "maxConcurrency");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwww(new FlowableFlatMapPublisher(publisher0, MaybeToPublisher.instance(), true, v, 1));
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource[] arr_maybeSource) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
        if(!(maybeSource0 instanceof Maybe)) {
            ObjectHelper.requireNonNull(maybeSource0, "onSubscribe is null");
            return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeUnsafeCreate(maybeSource0));
        }
        throw new IllegalArgumentException("unsafeCreate(Maybe) should be upgraded");
    }

    public final Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, int v) {
        ObjectHelper.requireNonNull(publisher0, "source is null");
        ObjectHelper.verifyPositive(v, "maxConcurrency");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwww(new FlowableFlatMapPublisher(publisher0, MaybeToPublisher.instance(), false, v, 1));
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource[] arr_maybeSource) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Function function0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1) {
        ObjectHelper.requireNonNull(maybeSource0, "timeoutIndicator is null");
        ObjectHelper.requireNonNull(maybeSource1, "fallback is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeTimeoutMaybe(this, maybeSource0, maybeSource1));
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, int v) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource[] arr_maybeSource) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1) {
    }

    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiPredicate biPredicate0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BooleanSupplier booleanSupplier0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource[] arr_maybeSource) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0, Function function0, Consumer consumer0) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0, Function function0, Consumer consumer0, boolean z) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Future future0) {
        ObjectHelper.requireNonNull(future0, "future is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeFromFuture(future0, 0L, null));
    }

    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Predicate predicate0) {
        return this.ehz().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, predicate0).singleElement();
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, BiFunction biFunction0) {
        ObjectHelper.requireNonNull(function0, "mapper is null");
        ObjectHelper.requireNonNull(biFunction0, "resultSelector is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeFlatMapBiSelector(this, function0, biFunction0));
    }

    public final MaybeObserver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2) {
        ObjectHelper.requireNonNull(maybeSource0, "source1 is null");
        ObjectHelper.requireNonNull(maybeSource1, "source2 is null");
        ObjectHelper.requireNonNull(maybeSource2, "source3 is null");
        return Maybe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeSource[]{maybeSource0, maybeSource1, maybeSource2});
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3) {
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource[] arr_maybeSource) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Future future0, long v, TimeUnit timeUnit0) {
    }

    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BooleanSupplier booleanSupplier0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, Function function1, Callable callable0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver arg1);

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2) {
        ObjectHelper.requireNonNull(maybeSource0, "source1 is null");
        ObjectHelper.requireNonNull(maybeSource1, "source2 is null");
        ObjectHelper.requireNonNull(maybeSource2, "source3 is null");
        return Maybe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeSource[]{maybeSource0, maybeSource1, maybeSource2});
    }

    public static Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeOnSubscribe maybeOnSubscribe0) {
        ObjectHelper.requireNonNull(maybeOnSubscribe0, "onSubscribe is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeCreate(maybeOnSubscribe0));
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3, MaybeSource maybeSource4, MaybeSource maybeSource5, MaybeSource maybeSource6, MaybeSource maybeSource7, MaybeSource maybeSource8, Function9 function90) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3, MaybeSource maybeSource4, MaybeSource maybeSource5, MaybeSource maybeSource6, MaybeSource maybeSource7, Function8 function80) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3, MaybeSource maybeSource4, MaybeSource maybeSource5, MaybeSource maybeSource6, Function7 function70) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3, MaybeSource maybeSource4, MaybeSource maybeSource5, Function6 function60) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3, MaybeSource maybeSource4, Function5 function50) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, MaybeSource maybeSource3, Function4 function40) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, MaybeSource maybeSource2, Function3 function30) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, BiFunction biFunction0) {
    }

    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, MaybeSource[] arr_maybeSource) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource[] arr_maybeSource) {
        switch(arr_maybeSource.length) {
            case 0: {
                return Maybe.eia();
            }
            case 1: {
                return Maybe.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_maybeSource[0]);
            }
            default: {
                return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeAmb(arr_maybeSource, null));
            }
        }
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, MaybeSource maybeSource1, BiPredicate biPredicate0) {
        ObjectHelper.requireNonNull(maybeSource0, "source1 is null");
        ObjectHelper.requireNonNull(maybeSource1, "source2 is null");
        ObjectHelper.requireNonNull(biPredicate0, "isEqual is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeEqualSingle(maybeSource0, maybeSource1, biPredicate0));
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, MaybeSource maybeSource0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, TimeUnit timeUnit0, Scheduler scheduler0, MaybeSource maybeSource0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeOperator maybeOperator0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeSource maybeSource0, BiFunction biFunction0) {
    }

    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeTransformer maybeTransformer0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiConsumer biConsumer0) {
        ObjectHelper.requireNonNull(biConsumer0, "onEvent is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeDoOnEvent(this, biConsumer0));
    }

    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, MaybeSource maybeSource0) {
        ObjectHelper.requireNonNull(publisher0, "timeoutIndicator is null");
        ObjectHelper.requireNonNull(maybeSource0, "fallback is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeTimeoutPublisher(this, publisher0, maybeSource0));
    }

    public final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeConverter maybeConverter0) {
    }

    @Override  // io.reactivex.MaybeSource
    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeObserver maybeObserver0) {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public final Flowable aH(long v) {
        return this.ehz().aH(v);
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe aN(long v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, Functions.eiE());
    }

    public static Maybe al(Throwable throwable0) {
    }

    public final Object blockingGet() {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Object blockingGet(Object object0) {
        ObjectHelper.requireNonNull(object0, "defaultValue is null");
        BlockingMultiObserver blockingMultiObserver0 = new BlockingMultiObserver();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(blockingMultiObserver0);
        return blockingMultiObserver0.blockingGet(object0);
    }

    public final Single contains(Object object0) {
    }

    public final Single count() {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Observable ehB() {
        return (this instanceof FuseToObservable) ? ((FuseToObservable)this).eiJ() : RxJavaPlugins.Wwwwwwwwwwwwwwwwwww(new MaybeToObservable(this));
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public final Flowable ehQ() {
        return this.aH(0x7FFFFFFFFFFFFFFFL);
    }

    public final Single eht() {
    }

    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    public final Flowable ehz() {
        return (this instanceof FuseToFlowable) ? ((FuseToFlowable)this).eiH() : RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwww(new MaybeToFlowable(this));
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public static Maybe eia() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaybeEmpty.nkS);
    }

    public static Maybe eib() {
    }

    public final Maybe eic() {
    }

    public final Maybe eid() {
    }

    public final Completable eie() {
    }

    public final Single eif() {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe eig() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwww(Functions.eiE());
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Maybe eih() {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MaybeDetach(this));
    }

    public final Maybe eii() {
    }

    public final Maybe fA(Object object0) {
    }

    public final Single fB(Object object0) {
    }

    public final Maybe fC(Object object0) {
    }

    public final Completable flatMapCompletable(Function function0) {
    }

    public static Maybe fz(Object object0) {
    }

    public final Single isEmpty() {
    }

    public final Disposable subscribe() {
    }

    public final Disposable subscribe(Consumer consumer0) {
    }

    @CheckReturnValue
    @SchedulerSupport("none")
    public final Disposable subscribe(Consumer consumer0, Consumer consumer1) {
        return this.subscribe(consumer0, consumer1, Functions.nic);
    }

    public final Disposable subscribe(Consumer consumer0, Consumer consumer1, Action action0) {
    }

    public final TestObserver test() {
    }

    public final TestObserver test(boolean z) {
    }

    public final Object to(Function function0) {
    }
}

