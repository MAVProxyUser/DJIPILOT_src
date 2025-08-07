package io.reactivex.parallel;

import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.LongConsumer;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.parallel.ParallelDoOnNextTry;
import io.reactivex.internal.operators.parallel.ParallelMap;
import io.reactivex.internal.operators.parallel.ParallelPeek;
import io.reactivex.internal.util.ListAddBiConsumer;
import io.reactivex.internal.util.MergerBiFunction;
import io.reactivex.internal.util.SorterFunction;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Comparator;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

public abstract class ParallelFlowable {
    public final ParallelFlowable Illllllllllllllllllllll(Function function0) {
    }

    @CheckReturnValue
    public final ParallelFlowable Illlllllllllllllllllllll(Function function0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function0, false, 0x7FFFFFFF, Flowable.bufferSize());
    }

    @CheckReturnValue
    public final ParallelFlowable Illllllllllllllllllllllll(Function function0) {
        ObjectHelper.requireNonNull(function0, "mapper");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ParallelMap(this, function0));
    }

    public static ParallelFlowable Kkkkkkkkkkkkkkkkkkkkkk(Publisher publisher0) {
    }

    @CheckReturnValue
    public final ParallelFlowable Wwwwwww(Consumer consumer0) {
        ObjectHelper.requireNonNull(consumer0, "onSubscribe is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ParallelPeek(this, Functions.eiD(), Functions.eiD(), Functions.eiD(), Functions.nic, Functions.nic, consumer0, Functions.nig, Functions.nic));
    }

    public final ParallelFlowable Wwwwwwww(Consumer consumer0) {
    }

    public final ParallelFlowable Wwwwwwwww(Action action0) {
    }

    public final ParallelFlowable Wwwwwwwww(Consumer consumer0) {
    }

    public final ParallelFlowable Wwwwwwwwww(Action action0) {
    }

    @CheckReturnValue
    public final ParallelFlowable Wwwwwwwwww(Consumer consumer0) {
        ObjectHelper.requireNonNull(consumer0, "onNext is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ParallelPeek(this, consumer0, Functions.eiD(), Functions.eiD(), Functions.nic, Functions.nic, Functions.eiD(), Functions.nig, Functions.nic));
    }

    public final ParallelFlowable Wwwwwwwwwww(Action action0) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwww(Scheduler scheduler0) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwww(Predicate predicate0) {
    }

    public static ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, int v) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwww(Function function0, int v) {
    }

    public static ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwww(Publisher[] arr_publisher) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, boolean z) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, boolean z, int v) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, boolean z) {
    }

    @CheckReturnValue
    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(comparator0, 16);
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, BiFunction biFunction0) {
    }

    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiFunction biFunction0) {
    }

    @CheckReturnValue
    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(comparator0, 16);
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, int v, boolean z) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0, BiFunction biFunction0) {
    }

    public static ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Publisher publisher0, int v, int v1) {
    }

    @CheckReturnValue
    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0, int v) {
        ObjectHelper.requireNonNull(comparator0, "comparator is null");
        ObjectHelper.verifyPositive(v, "capacityHint");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Functions.createArrayList(v / this.ejl() + 1), ListAddBiConsumer.instance()).Illllllllllllllllllllllll(new SorterFunction(comparator0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MergerBiFunction(comparator0)));
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, boolean z, int v, int v1) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongConsumer longConsumer0) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callable callable0, BiConsumer biConsumer0) {
    }

    protected final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arr_subscriber) {
    }

    public final Flowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0, int v) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scheduler scheduler0, int v) {
    }

    @CheckReturnValue
    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Consumer consumer0, BiFunction biFunction0) {
        ObjectHelper.requireNonNull(consumer0, "onNext is null");
        ObjectHelper.requireNonNull(biFunction0, "errorHandler is null");
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ParallelDoOnNextTry(this, consumer0, biFunction0));
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Consumer consumer0, ParallelFailureHandling parallelFailureHandling0) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, ParallelFailureHandling parallelFailureHandling0) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Predicate predicate0, BiFunction biFunction0) {
    }

    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Predicate predicate0, ParallelFailureHandling parallelFailureHandling0) {
    }

    @CheckReturnValue
    public final ParallelFlowable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParallelTransformer parallelTransformer0) {
        return RxJavaPlugins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ParallelTransformer)ObjectHelper.requireNonNull(parallelTransformer0, "composer is null")).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this));
    }

    public final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParallelFlowableConverter parallelFlowableConverter0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber[] arg1);

    public final Flowable Wx(int v) {
    }

    public final Flowable Wy(int v) {
    }

    public final Flowable ejX() {
    }

    public final Flowable ejY() {
    }

    public abstract int ejl();

    public final Object to(Function function0) {
    }
}

