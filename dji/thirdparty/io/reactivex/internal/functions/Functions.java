package dji.thirdparty.io.reactivex.internal.functions;

import dji.thirdparty.io.reactivex.Scheduler;
import dji.thirdparty.io.reactivex.functions.Action;
import dji.thirdparty.io.reactivex.functions.BiConsumer;
import dji.thirdparty.io.reactivex.functions.BiFunction;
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
import dji.thirdparty.io.reactivex.schedulers.Timed;
import dji.thirdparty.org.reactivestreams.Subscription;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class Functions {
    static final class ActionConsumer implements Consumer {
        final Action action;

        ActionConsumer(Action action0) {
            this.action = action0;
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }
    }

    static final class ArrayListCapacityCallable implements Callable {
        final int capacity;

        ArrayListCapacityCallable(int v) {
        }

        @Override
        public Object call() throws Exception {
        }

        public List call() throws Exception {
        }
    }

    static final class BooleanSupplierPredicateReverse implements Predicate {
        final BooleanSupplier supplier;

        BooleanSupplierPredicateReverse(BooleanSupplier booleanSupplier0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Predicate
        public boolean test(Object object0) throws Exception {
            return this.supplier.getAsBoolean() ^ 1;
        }
    }

    static final class CastToClass implements Function {
        final Class clazz;

        CastToClass(Class class0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
            return this.clazz.cast(object0);
        }
    }

    static final class ClassFilter implements Predicate {
        final Class clazz;

        ClassFilter(Class class0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Predicate
        public boolean test(Object object0) throws Exception {
            return this.clazz.isInstance(object0);
        }
    }

    static final class EqualsPredicate implements Predicate {
        final Object value;

        EqualsPredicate(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Predicate
        public boolean test(Object object0) throws Exception {
            return ObjectHelper.equals(object0, this.value);
        }
    }

    static final class FutureAction implements Action {
        final Future future;

        FutureAction(Future future0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Action
        public void run() throws Exception {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class HashSetCallable extends Enum implements Callable {
        private static final HashSetCallable[] $VALUES;
        public static final enum HashSetCallable INSTANCE;

        static {
        }

        private HashSetCallable(String s, int v) {
        }

        @Override
        public Object call() throws Exception {
        }

        public Set call() throws Exception {
        }

        public static HashSetCallable valueOf(String s) {
        }

        public static HashSetCallable[] values() {
        }
    }

    static final class JustValue implements Function, Callable {
        final Object value;

        JustValue(Object object0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        @Override
        public Object call() throws Exception {
        }
    }

    static final class ListSorter implements Function {
        private final Comparator comparator;

        ListSorter(Comparator comparator0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public List apply(List list0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class NaturalComparator extends Enum implements Comparator {
        private static final NaturalComparator[] $VALUES;
        public static final enum NaturalComparator INSTANCE;

        static {
            NaturalComparator.INSTANCE = new NaturalComparator("INSTANCE", 0);
            NaturalComparator.$VALUES = new NaturalComparator[]{NaturalComparator.INSTANCE};
        }

        private NaturalComparator(String s, int v) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }

        public static NaturalComparator valueOf(String s) {
        }

        public static NaturalComparator[] values() {
        }
    }

    static final class NotificationOnComplete implements Action {
        final Consumer onNotification;

        NotificationOnComplete(Consumer consumer0) {
            this.onNotification = consumer0;
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Action
        public void run() throws Exception {
        }
    }

    static final class NotificationOnError implements Consumer {
        final Consumer onNotification;

        NotificationOnError(Consumer consumer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        public void accept(Throwable throwable0) throws Exception {
        }
    }

    static final class NotificationOnNext implements Consumer {
        final Consumer onNotification;

        NotificationOnNext(Consumer consumer0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }
    }

    static final class TimestampFunction implements Function {
        final Scheduler scheduler;
        final TimeUnit unit;

        TimestampFunction(TimeUnit timeUnit0, Scheduler scheduler0) {
            this.unit = timeUnit0;
            this.scheduler = scheduler0;
        }

        public Timed apply(Object object0) throws Exception {
            return new Timed(object0, this.scheduler.now(this.unit), this.unit);
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class ToMapKeySelector implements BiConsumer {
        private final Function keySelector;

        ToMapKeySelector(Function function0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.BiConsumer
        public void accept(Object object0, Object object1) throws Exception {
            this.accept(((Map)object0), object1);
        }

        public void accept(Map map0, Object object0) throws Exception {
        }
    }

    static final class ToMapKeyValueSelector implements BiConsumer {
        private final Function keySelector;
        private final Function valueSelector;

        ToMapKeyValueSelector(Function function0, Function function1) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.BiConsumer
        public void accept(Object object0, Object object1) throws Exception {
        }

        public void accept(Map map0, Object object0) throws Exception {
        }
    }

    static final class ToMultimapKeyValueSelector implements BiConsumer {
        private final Function collectionFactory;
        private final Function keySelector;
        private final Function valueSelector;

        ToMultimapKeyValueSelector(Function function0, Function function1, Function function2) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.BiConsumer
        public void accept(Object object0, Object object1) throws Exception {
        }

        public void accept(Map map0, Object object0) throws Exception {
        }
    }

    static final Predicate ALWAYS_FALSE;
    static final Predicate ALWAYS_TRUE;
    public static final Action EMPTY_ACTION;
    static final Consumer EMPTY_CONSUMER;
    public static final LongConsumer EMPTY_LONG_CONSUMER;
    public static final Runnable EMPTY_RUNNABLE;
    public static final Consumer ERROR_CONSUMER;
    static final Function IDENTITY;
    static final Comparator NATURAL_COMPARATOR;
    static final Callable NULL_SUPPLIER;
    public static final Consumer REQUEST_MAX;

    static {
    }

    private Functions() {
        throw new IllegalStateException("No instances!");
    }

    public static Consumer actionConsumer(Action action0) {
    }

    public static Predicate alwaysFalse() {
    }

    public static Predicate alwaysTrue() {
    }

    public static Function castFunction(Class class0) {
    }

    public static Callable createArrayList(int v) {
    }

    public static Callable createHashSet() {
    }

    public static Consumer emptyConsumer() {
        return Functions.EMPTY_CONSUMER;
    }

    public static Predicate equalsWith(Object object0) {
    }

    public static Action futureAction(Future future0) {
        return new FutureAction(future0);
    }

    public static Function identity() {
    }

    public static Predicate isInstanceOf(Class class0) {
    }

    public static Callable justCallable(Object object0) {
    }

    public static Function justFunction(Object object0) {
    }

    public static Function listSorter(Comparator comparator0) {
    }

    public static Comparator naturalComparator() {
    }

    public static Comparator naturalOrder() {
    }

    public static Action notificationOnComplete(Consumer consumer0) {
    }

    public static Consumer notificationOnError(Consumer consumer0) {
    }

    public static Consumer notificationOnNext(Consumer consumer0) {
    }

    public static Callable nullSupplier() {
    }

    public static Predicate predicateReverseFor(BooleanSupplier booleanSupplier0) {
    }

    public static Function timestampWith(TimeUnit timeUnit0, Scheduler scheduler0) {
    }

    public static Function toFunction(BiFunction biFunction0) {

        final class dji.thirdparty.io.reactivex.internal.functions.Functions.1 implements Function {
            final BiFunction val$f;

            dji.thirdparty.io.reactivex.internal.functions.Functions.1(BiFunction biFunction0) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public Object apply(Object[] arr_object) throws Exception {
            }
        }

    }

    public static Function toFunction(Function3 function30) {

        final class dji.thirdparty.io.reactivex.internal.functions.Functions.2 implements Function {
            final Function3 val$f;

            dji.thirdparty.io.reactivex.internal.functions.Functions.2(Function3 function30) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public Object apply(Object[] arr_object) throws Exception {
            }
        }

    }

    public static Function toFunction(Function4 function40) {

        final class dji.thirdparty.io.reactivex.internal.functions.Functions.3 implements Function {
            final Function4 val$f;

            dji.thirdparty.io.reactivex.internal.functions.Functions.3(Function4 function40) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public Object apply(Object[] arr_object) throws Exception {
                if(arr_object.length == 4) {
                    return this.val$f.apply(arr_object[0], arr_object[1], arr_object[2], arr_object[3]);
                }
                throw new IllegalArgumentException("Array of size 4 expected but got " + arr_object.length);
            }
        }

    }

    public static Function toFunction(Function5 function50) {

        final class dji.thirdparty.io.reactivex.internal.functions.Functions.4 implements Function {
            final Function5 val$f;

            dji.thirdparty.io.reactivex.internal.functions.Functions.4(Function5 function50) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public Object apply(Object[] arr_object) throws Exception {
            }
        }

    }

    public static Function toFunction(Function6 function60) {

        final class dji.thirdparty.io.reactivex.internal.functions.Functions.5 implements Function {
            final Function6 val$f;

            dji.thirdparty.io.reactivex.internal.functions.Functions.5(Function6 function60) {
                this.val$f = function60;
                super();
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public Object apply(Object[] arr_object) throws Exception {
            }
        }

    }

    public static Function toFunction(Function7 function70) {

        final class dji.thirdparty.io.reactivex.internal.functions.Functions.6 implements Function {
            final Function7 val$f;

            dji.thirdparty.io.reactivex.internal.functions.Functions.6(Function7 function70) {
                this.val$f = function70;
                super();
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public Object apply(Object[] arr_object) throws Exception {
            }
        }

    }

    public static Function toFunction(Function8 function80) {
        ObjectHelper.requireNonNull(function80, "f is null");
        return new Function(function80) {
            final Function8 val$f;

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public Object apply(Object[] arr_object) throws Exception {
            }
        };
    }

    public static Function toFunction(Function9 function90) {

        final class dji.thirdparty.io.reactivex.internal.functions.Functions.8 implements Function {
            final Function9 val$f;

            dji.thirdparty.io.reactivex.internal.functions.Functions.8(Function9 function90) {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public Object apply(Object[] arr_object) throws Exception {
            }
        }

    }

    public static BiConsumer toMapKeySelector(Function function0) {
        return new ToMapKeySelector(function0);
    }

    public static BiConsumer toMapKeyValueSelector(Function function0, Function function1) {
        return new ToMapKeyValueSelector(function1, function0);
    }

    public static BiConsumer toMultimapKeyValueSelector(Function function0, Function function1, Function function2) {
        return new ToMultimapKeyValueSelector(function2, function1, function0);
    }

    final class dji.thirdparty.io.reactivex.internal.functions.Functions.10 implements Runnable {
        @Override
        public void run() {
        }

        @Override
        public String toString() {
        }
    }


    final class dji.thirdparty.io.reactivex.internal.functions.Functions.17 implements Callable {
        @Override
        public Object call() {
        }
    }


    final class dji.thirdparty.io.reactivex.internal.functions.Functions.18 implements Comparator {
        dji.thirdparty.io.reactivex.internal.functions.Functions.18() {
            super();
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }


    final class dji.thirdparty.io.reactivex.internal.functions.Functions.11 implements Action {
        @Override  // dji.thirdparty.io.reactivex.functions.Action
        public void run() {
        }

        @Override
        public String toString() {
        }
    }


    final class dji.thirdparty.io.reactivex.internal.functions.Functions.12 implements Consumer {
        @Override  // dji.thirdparty.io.reactivex.functions.Consumer
        public void accept(Object object0) {
        }

        @Override
        public String toString() {
            return "EmptyConsumer";
        }
    }


    final class dji.thirdparty.io.reactivex.internal.functions.Functions.13 implements Consumer {
        @Override  // dji.thirdparty.io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
            this.accept(((Throwable)object0));
        }

        public void accept(Throwable throwable0) {
        }
    }


    final class dji.thirdparty.io.reactivex.internal.functions.Functions.14 implements LongConsumer {
        @Override  // dji.thirdparty.io.reactivex.functions.LongConsumer
        public void accept(long v) {
        }
    }


    final class dji.thirdparty.io.reactivex.internal.functions.Functions.15 implements Predicate {
        @Override  // dji.thirdparty.io.reactivex.functions.Predicate
        public boolean test(Object object0) {
        }
    }


    final class dji.thirdparty.io.reactivex.internal.functions.Functions.16 implements Predicate {
        dji.thirdparty.io.reactivex.internal.functions.Functions.16() {
            super();
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Predicate
        public boolean test(Object object0) {
        }
    }


    final class dji.thirdparty.io.reactivex.internal.functions.Functions.19 implements Consumer {
        public void accept(Subscription subscription0) throws Exception {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }
    }


    final class dji.thirdparty.io.reactivex.internal.functions.Functions.9 implements Function {
        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

}

