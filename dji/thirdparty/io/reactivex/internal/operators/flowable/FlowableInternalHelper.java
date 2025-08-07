package dji.thirdparty.io.reactivex.internal.operators.flowable;

import dji.thirdparty.io.reactivex.Emitter;
import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.flowables.ConnectableFlowable;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.BiConsumer;
import dji.thirdparty.io.reactivex.functions.BiFunction;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.org.reactivestreams.Publisher;
import dji.thirdparty.org.reactivestreams.Subscriber;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

public final class FlowableInternalHelper {
    static final class FlatMapIntoIterable implements Function {
        private final Function mapper;

        FlatMapIntoIterable(Function function0) {
        }

        public Publisher apply(Object object0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
            return this.apply(object0);
        }
    }

    static final class FlatMapWithCombinerInner implements Function {
        private final BiFunction combiner;
        private final Object t;

        FlatMapWithCombinerInner(BiFunction biFunction0, Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class FlatMapWithCombinerOuter implements Function {
        private final BiFunction combiner;
        private final Function mapper;

        FlatMapWithCombinerOuter(BiFunction biFunction0, Function function0) {
            this.combiner = biFunction0;
            this.mapper = function0;
        }

        public Publisher apply(Object object0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class ItemDelayFunction implements Function {
        final Function itemDelay;

        ItemDelayFunction(Function function0) {
        }

        public Publisher apply(Object object0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RequestMax extends Enum implements Consumer {
        private static final RequestMax[] $VALUES;
        public static final enum RequestMax INSTANCE;

        static {
            RequestMax.INSTANCE = new RequestMax("INSTANCE", 0);
            RequestMax.$VALUES = new RequestMax[]{RequestMax.INSTANCE};
        }

        private RequestMax(String s, int v) {
            super(s, v);
        }

        public void accept(Subscription subscription0) throws Exception {
            subscription0.request(0x7FFFFFFFFFFFFFFFL);
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        public static RequestMax valueOf(String s) {
        }

        public static RequestMax[] values() {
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
            this.consumer = consumer0;
        }

        public Object apply(Object object0, Emitter emitter0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.BiFunction
        public Object apply(Object object0, Object object1) throws Exception {
        }
    }

    static final class SubscriberOnComplete implements Action {
        final Subscriber subscriber;

        SubscriberOnComplete(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Action
        public void run() throws Exception {
        }
    }

    static final class SubscriberOnError implements Consumer {
        final Subscriber subscriber;

        SubscriberOnError(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        public void accept(Throwable throwable0) throws Exception {
        }
    }

    static final class SubscriberOnNext implements Consumer {
        final Subscriber subscriber;

        SubscriberOnNext(Subscriber subscriber0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }
    }

    static final class ZipIterableFunction implements Function {
        private final Function zipper;

        ZipIterableFunction(Function function0) {
        }

        public Publisher apply(List list0) {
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
    }

    public static Callable replayCallable(Flowable flowable0) {

        final class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableInternalHelper.1 implements Callable {
            final Flowable val$parent;

            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableInternalHelper.1(Flowable flowable0) {
            }

            public ConnectableFlowable call() {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public static Callable replayCallable(Flowable flowable0, int v) {

        final class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableInternalHelper.2 implements Callable {
            final int val$bufferSize;
            final Flowable val$parent;

            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableInternalHelper.2(Flowable flowable0, int v) {
            }

            public ConnectableFlowable call() {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public static Callable replayCallable(Flowable flowable0, int v, long v1, TimeUnit timeUnit0, Scheduler scheduler0) {
        return new Callable(flowable0, v, v1, timeUnit0, scheduler0) {
            final int val$bufferSize;
            final Flowable val$parent;
            final Scheduler val$scheduler;
            final long val$time;
            final TimeUnit val$unit;

            public ConnectableFlowable call() {
            }

            @Override
            public Object call() throws Exception {
            }
        };
    }

    public static Callable replayCallable(Flowable flowable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {

        final class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableInternalHelper.4 implements Callable {
            final Flowable val$parent;
            final Scheduler val$scheduler;
            final long val$time;
            final TimeUnit val$unit;

            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableInternalHelper.4(Flowable flowable0, long v, TimeUnit timeUnit0, Scheduler scheduler0) {
                this.val$parent = flowable0;
                this.val$time = v;
                this.val$unit = timeUnit0;
                this.val$scheduler = scheduler0;
                super();
            }

            public ConnectableFlowable call() {
            }

            @Override
            public Object call() throws Exception {
            }
        }

    }

    public static Function replayFunction(Function function0, Scheduler scheduler0) {

        final class dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableInternalHelper.5 implements Function {
            final Scheduler val$scheduler;
            final Function val$selector;

            dji.thirdparty.io.reactivex.internal.operators.flowable.FlowableInternalHelper.5(Function function0, Scheduler scheduler0) {
            }

            public Publisher apply(Flowable flowable0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    public static BiFunction simpleBiGenerator(BiConsumer biConsumer0) {
        return new SimpleBiGenerator(biConsumer0);
    }

    public static BiFunction simpleGenerator(Consumer consumer0) {
    }

    public static Action subscriberOnComplete(Subscriber subscriber0) {
        return new SubscriberOnComplete(subscriber0);
    }

    public static Consumer subscriberOnError(Subscriber subscriber0) {
    }

    public static Consumer subscriberOnNext(Subscriber subscriber0) {
    }

    public static Function zipIterable(Function function0) {
        return new ZipIterableFunction(function0);
    }
}

