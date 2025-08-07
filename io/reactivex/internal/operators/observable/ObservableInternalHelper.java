package io.reactivex.internal.operators.observable;

import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.observables.ConnectableObservable;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

public final class ObservableInternalHelper {
    static final class BufferedReplayCallable implements Callable {
        private final int bufferSize;
        private final Observable nlV;

        BufferedReplayCallable(Observable observable0, int v) {
        }

        @Override
        public Object call() throws Exception {
            return this.eji();
        }

        public ConnectableObservable eji() {
        }
    }

    static final class BufferedTimedReplayCallable implements Callable {
        private final int bufferSize;
        private final Observable nlV;
        private final Scheduler scheduler;
        private final long time;
        private final TimeUnit unit;

        BufferedTimedReplayCallable(Observable observable0, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override
        public Object call() throws Exception {
        }

        public ConnectableObservable eji() {
        }
    }

    static final class FlatMapIntoIterable implements Function {
        private final Function mapper;

        FlatMapIntoIterable(Function function0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public ObservableSource fM(Object object0) throws Exception {
        }
    }

    static final class FlatMapWithCombinerInner implements Function {
        private final BiFunction combiner;
        private final Object t;

        FlatMapWithCombinerInner(BiFunction biFunction0, Object object0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
            return this.combiner.apply(this.t, object0);
        }
    }

    static final class FlatMapWithCombinerOuter implements Function {
        private final BiFunction combiner;
        private final Function mapper;

        FlatMapWithCombinerOuter(BiFunction biFunction0, Function function0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public ObservableSource fM(Object object0) throws Exception {
            return new ObservableMap(((ObservableSource)ObjectHelper.requireNonNull(this.mapper.apply(object0), "The mapper returned a null ObservableSource")), new FlatMapWithCombinerInner(this.combiner, object0));
        }
    }

    static final class ItemDelayFunction implements Function {
        final Function njM;

        ItemDelayFunction(Function function0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public ObservableSource fM(Object object0) throws Exception {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class MapToInt extends Enum implements Function {
        public static final enum MapToInt nlW;
        private static final MapToInt[] nlX;

        static {
        }

        private MapToInt(String s, int v) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
            return (int)0;
        }

        public static MapToInt valueOf(String s) {
        }

        public static MapToInt[] values() {
        }
    }

    static final class ObserverOnComplete implements Action {
        final Observer observer;

        ObserverOnComplete(Observer observer0) {
            this.observer = observer0;
        }

        @Override  // io.reactivex.functions.Action
        public void run() throws Exception {
        }
    }

    static final class ObserverOnError implements Consumer {
        final Observer observer;

        ObserverOnError(Observer observer0) {
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        public void accept(Throwable throwable0) throws Exception {
            this.observer.onError(throwable0);
        }
    }

    static final class ObserverOnNext implements Consumer {
        final Observer observer;

        ObserverOnNext(Observer observer0) {
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }
    }

    static final class ReplayCallable implements Callable {
        private final Observable nlV;

        ReplayCallable(Observable observable0) {
        }

        @Override
        public Object call() throws Exception {
        }

        public ConnectableObservable eji() {
            return this.nlV.replay();
        }
    }

    static final class ReplayFunction implements Function {
        private final Function njA;
        private final Scheduler scheduler;

        ReplayFunction(Function function0, Scheduler scheduler0) {
        }

        public ObservableSource apply(Observable observable0) throws Exception {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class SimpleBiGenerator implements BiFunction {
        final BiConsumer njO;

        SimpleBiGenerator(BiConsumer biConsumer0) {
        }

        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Emitter emitter0) throws Exception {
        }

        @Override  // io.reactivex.functions.BiFunction
        public Object apply(Object object0, Object object1) throws Exception {
        }
    }

    static final class SimpleGenerator implements BiFunction {
        final Consumer njP;

        SimpleGenerator(Consumer consumer0) {
            this.njP = consumer0;
        }

        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Emitter emitter0) throws Exception {
        }

        @Override  // io.reactivex.functions.BiFunction
        public Object apply(Object object0, Object object1) throws Exception {
        }
    }

    static final class TimedReplayCallable implements Callable {
        private final Observable nlV;
        private final Scheduler scheduler;
        private final long time;
        private final TimeUnit unit;

        TimedReplayCallable(Observable observable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override
        public Object call() throws Exception {
        }

        public ConnectableObservable eji() {
            return this.nlV.replay(this.time, this.unit, this.scheduler);
        }
    }

    static final class ZipIterableFunction implements Function {
        private final Function zipper;

        ZipIterableFunction(Function function0) {
        }

        public ObservableSource Illl(List list0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    public static Function Illlllllllllllllllllllllll(Function function0) {
    }

    public static Function Illllllllllllllllllllllllll(Function function0) {
    }

    public static Function Illlllllllllllllllllllllllll(Function function0) {
        return new ItemDelayFunction(function0);
    }

    public static BiFunction Wwwwwwwwwwww(Consumer consumer0) {
    }

    public static Callable Wwwwwwwwwwwwwwwwwwww(Observable observable0) {
    }

    public static Action Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
    }

    public static Consumer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
    }

    public static BiFunction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiConsumer biConsumer0) {
    }

    public static Consumer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, BiFunction biFunction0) {
        return new FlatMapWithCombinerOuter(biFunction0, function0);
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, Scheduler scheduler0) {
    }

    public static Callable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0, int v) {
    }

    public static Callable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        return new BufferedTimedReplayCallable(observable0, v, v1, timeUnit0, scheduler0);
    }

    public static Callable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        return new TimedReplayCallable(observable0, v, timeUnit0, scheduler0);
    }
}

