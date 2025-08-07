package io.reactivex.internal.operators.flowable;

import io.reactivex.Emitter;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableInternalHelper {
    static final class BufferedReplayCallable implements Callable {
        private final int bufferSize;
        private final Flowable njL;

        BufferedReplayCallable(Flowable flowable0, int v) {
        }

        @Override
        public Object call() throws Exception {
        }

        public ConnectableFlowable eiY() {
        }
    }

    static final class BufferedTimedReplay implements Callable {
        private final int bufferSize;
        private final Flowable njL;
        private final Scheduler scheduler;
        private final long time;
        private final TimeUnit unit;

        BufferedTimedReplay(Flowable flowable0, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override
        public Object call() throws Exception {
        }

        public ConnectableFlowable eiY() {
        }
    }

    static final class FlatMapIntoIterable implements Function {
        private final Function mapper;

        FlatMapIntoIterable(Function function0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public Publisher fJ(Object object0) throws Exception {
        }
    }

    static final class FlatMapWithCombinerInner implements Function {
        private final BiFunction combiner;
        private final Object t;

        FlatMapWithCombinerInner(BiFunction biFunction0, Object object0) {
            this.combiner = biFunction0;
            this.t = object0;
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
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

        public Publisher fJ(Object object0) throws Exception {
        }
    }

    static final class ItemDelayFunction implements Function {
        final Function njM;

        ItemDelayFunction(Function function0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public Publisher fJ(Object object0) throws Exception {
        }
    }

    static final class ReplayCallable implements Callable {
        private final Flowable njL;

        ReplayCallable(Flowable flowable0) {
        }

        @Override
        public Object call() throws Exception {
            return this.eiY();
        }

        public ConnectableFlowable eiY() {
        }
    }

    static final class ReplayFunction implements Function {
        private final Function njA;
        private final Scheduler scheduler;

        ReplayFunction(Function function0, Scheduler scheduler0) {
        }

        public Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0) throws Exception {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Flowable)object0));
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RequestMax extends Enum implements Consumer {
        public static final enum RequestMax INSTANCE;
        private static final RequestMax[] njN;

        static {
        }

        private RequestMax(String s, int v) {
            super(s, v);
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        public void accept(Subscription subscription0) throws Exception {
        }

        public static RequestMax valueOf(String s) {
        }

        public static RequestMax[] values() {
            return (RequestMax[])RequestMax.njN.clone();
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
        }

        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Emitter emitter0) throws Exception {
        }

        @Override  // io.reactivex.functions.BiFunction
        public Object apply(Object object0, Object object1) throws Exception {
        }
    }

    static final class SubscriberOnComplete implements Action {
        final Subscriber subscriber;

        SubscriberOnComplete(Subscriber subscriber0) {
        }

        @Override  // io.reactivex.functions.Action
        public void run() throws Exception {
        }
    }

    static final class SubscriberOnError implements Consumer {
        final Subscriber subscriber;

        SubscriberOnError(Subscriber subscriber0) {
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        public void accept(Throwable throwable0) throws Exception {
        }
    }

    static final class SubscriberOnNext implements Consumer {
        final Subscriber subscriber;

        SubscriberOnNext(Subscriber subscriber0) {
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }
    }

    static final class TimedReplay implements Callable {
        private final Flowable njL;
        private final Scheduler scheduler;
        private final long time;
        private final TimeUnit unit;

        TimedReplay(Flowable flowable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override
        public Object call() throws Exception {
        }

        public ConnectableFlowable eiY() {
        }
    }

    static final class ZipIterableFunction implements Function {
        private final Function zipper;

        ZipIterableFunction(Function function0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public Publisher gz(List list0) {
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
        return new SimpleGenerator(consumer0);
    }

    public static Action Wwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    public static Consumer Wwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
    }

    public static Consumer Wwwwwwwwwwwwwwwwwwwwwwwwwww(Subscriber subscriber0) {
        return new SubscriberOnNext(subscriber0);
    }

    public static Callable Wwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0) {
    }

    public static BiFunction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiConsumer biConsumer0) {
        return new SimpleBiGenerator(biConsumer0);
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, BiFunction biFunction0) {
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, Scheduler scheduler0) {
    }

    public static Callable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0, int v) {
    }

    public static Callable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Callable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
    }
}

