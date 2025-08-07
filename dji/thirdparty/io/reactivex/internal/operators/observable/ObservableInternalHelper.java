package dji.thirdparty.io.reactivex.internal.operators.observable;

import dji.thirdparty.io.reactivex.Emitter;
import dji.thirdparty.io.reactivex.Notification;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.ObservableSource;
import dji.thirdparty.io.reactivex.Observer;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.BiConsumer;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.io.reactivex.observables.ConnectableObservable;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

public final class ObservableInternalHelper {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ErrorMapperFilter extends Enum implements Function, Predicate {
        private static final ErrorMapperFilter[] $VALUES;
        public static final enum ErrorMapperFilter INSTANCE;

        static {
        }

        private ErrorMapperFilter(String s, int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
            return this.apply(((Notification)object0));
        }

        public Throwable apply(Notification notification0) throws Exception {
            return notification0.getError();
        }

        public boolean test(Notification notification0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Predicate
        public boolean test(Object object0) throws Exception {
        }

        public static ErrorMapperFilter valueOf(String s) {
        }

        public static ErrorMapperFilter[] values() {
        }
    }

    static final class FlatMapIntoIterable implements Function {
        private final Function mapper;

        FlatMapIntoIterable(Function function0) {
        }

        public ObservableSource apply(Object object0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class FlatMapWithCombinerInner implements Function {
        private final BiFunction combiner;
        private final Object t;

        FlatMapWithCombinerInner(BiFunction biFunction0, Object object0) {
            this.combiner = biFunction0;
            this.t = object0;
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class FlatMapWithCombinerOuter implements Function {
        private final BiFunction combiner;
        private final Function mapper;

        FlatMapWithCombinerOuter(BiFunction biFunction0, Function function0) {
        }

        public ObservableSource apply(Object object0) throws Exception {
            return new ObservableMap(((ObservableSource)this.mapper.apply(object0)), new FlatMapWithCombinerInner(this.combiner, object0));
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class ItemDelayFunction implements Function {
        final Function itemDelay;

        ItemDelayFunction(Function function0) {
        }

        public ObservableSource apply(Object object0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
            return this.apply(object0);
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class MapToInt extends Enum implements Function {
        private static final MapToInt[] $VALUES;
        public static final enum MapToInt INSTANCE;

        static {
        }

        private MapToInt(String s, int v) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public static MapToInt valueOf(String s) {
            return (MapToInt)Enum.valueOf(MapToInt.class, s);
        }

        public static MapToInt[] values() {
        }
    }

    static final class ObserverOnComplete implements Action {
        final Observer observer;

        ObserverOnComplete(Observer observer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Action
        public void run() throws Exception {
            this.observer.onComplete();
        }
    }

    static final class ObserverOnError implements Consumer {
        final Observer observer;

        ObserverOnError(Observer observer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        public void accept(Throwable throwable0) throws Exception {
        }
    }

    static final class ObserverOnNext implements Consumer {
        final Observer observer;

        ObserverOnNext(Observer observer0) {
            this.observer = observer0;
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }
    }

    static final class RepeatWhenOuterHandler implements Function {
        private final Function handler;

        RepeatWhenOuterHandler(Function function0) {
        }

        public ObservableSource apply(Observable observable0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class RetryWhenInner implements Function {
        private final Function handler;

        RetryWhenInner(Function function0) {
        }

        public ObservableSource apply(Observable observable0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class SimpleBiGenerator implements BiFunction {
        final BiConsumer consumer;

        SimpleBiGenerator(BiConsumer biConsumer0) {
        }

        public Object apply(Object object0, Emitter emitter0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.BiFunction
        public Object apply(Object object0, Object object1) throws Exception {
        }
    }

    static final class SimpleGenerator implements BiFunction {
        final Consumer consumer;

        SimpleGenerator(Consumer consumer0) {
        }

        public Object apply(Object object0, Emitter emitter0) throws Exception {
            this.consumer.accept(emitter0);
            return object0;
        }

        @Override  // dji.thirdparty.io.reactivex.functions.BiFunction
        public Object apply(Object object0, Object object1) throws Exception {
        }
    }

    static final class ZipIterableFunction implements Function {
        private final Function zipper;

        ZipIterableFunction(Function function0) {
        }

        public ObservableSource apply(List list0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    public static Function flatMapIntoIterable(Function function0) {
    }

    public static Function flatMapWithCombiner(Function function0, BiFunction biFunction0) {
    }

    public static Function itemDelay(Function function0) {
        return new ItemDelayFunction(function0);
    }

    public static Action observerOnComplete(Observer observer0) {
    }

    public static Consumer observerOnError(Observer observer0) {
    }

    public static Consumer observerOnNext(Observer observer0) {
    }

    public static Function repeatWhenHandler(Function function0) {
        return new RepeatWhenOuterHandler(function0);
    }

    public static Callable replayCallable(Observable observable0) {

        final class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableInternalHelper.1 implements Callable {
            final Observable val$parent;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableInternalHelper.1(Observable observable0) {
            }

            public ConnectableObservable call() {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public static Callable replayCallable(Observable observable0, int v) {

        final class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableInternalHelper.2 implements Callable {
            final int val$bufferSize;
            final Observable val$parent;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableInternalHelper.2(Observable observable0, int v) {
            }

            public ConnectableObservable call() {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public static Callable replayCallable(Observable observable0, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        return new Callable(observable0, v, v1, timeUnit0, scheduler0) {
            final int val$bufferSize;
            final Observable val$parent;
            final Scheduler val$scheduler;
            final long val$time;
            final TimeUnit val$unit;

            public ConnectableObservable call() {
            }

            @Override
            public Object call() throws Exception {
            }
        };
    }

    public static Callable replayCallable(Observable observable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {

        final class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableInternalHelper.4 implements Callable {
            final Observable val$parent;
            final Scheduler val$scheduler;
            final long val$time;
            final TimeUnit val$unit;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableInternalHelper.4(Observable observable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
                this.val$parent = observable0;
                this.val$time = v;
                this.val$unit = timeUnit0;
                this.val$scheduler = scheduler0;
                super();
            }

            public ConnectableObservable call() {
                return this.val$parent.replay(this.val$time, this.val$unit, this.val$scheduler);
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public static Function replayFunction(Function function0, Scheduler scheduler0) {

        final class dji.thirdparty.io.reactivex.internal.operators.observable.ObservableInternalHelper.5 implements Function {
            final Scheduler val$scheduler;
            final Function val$selector;

            dji.thirdparty.io.reactivex.internal.operators.observable.ObservableInternalHelper.5(Function function0, Scheduler scheduler0) {
            }

            public ObservableSource apply(Observable observable0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    public static Function retryWhenHandler(Function function0) {
    }

    public static BiFunction simpleBiGenerator(BiConsumer biConsumer0) {
        return new SimpleBiGenerator(biConsumer0);
    }

    public static BiFunction simpleGenerator(Consumer consumer0) {
        return new SimpleGenerator(consumer0);
    }

    public static Function zipIterable(Function function0) {
    }
}

