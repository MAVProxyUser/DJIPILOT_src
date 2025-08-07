package io.reactivex.internal.functions;

import io.reactivex.Scheduler;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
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
import io.reactivex.functions.LongConsumer;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Timed;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;

public final class Functions {
    static final class ActionConsumer implements Consumer {
        final Action nik;

        ActionConsumer(Action action0) {
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }
    }

    static final class Array2Func implements Function {
        final BiFunction nil;

        Array2Func(BiFunction biFunction0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public Object apply(Object[] arr_object) throws Exception {
        }
    }

    static final class Array3Func implements Function {
        final Function3 nim;

        Array3Func(Function3 function30) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
            return this.apply(((Object[])object0));
        }

        public Object apply(Object[] arr_object) throws Exception {
        }
    }

    static final class Array4Func implements Function {
        final Function4 nin;

        Array4Func(Function4 function40) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public Object apply(Object[] arr_object) throws Exception {
        }
    }

    static final class Array5Func implements Function {
        private final Function5 nio;

        Array5Func(Function5 function50) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public Object apply(Object[] arr_object) throws Exception {
        }
    }

    static final class Array6Func implements Function {
        final Function6 nip;

        Array6Func(Function6 function60) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public Object apply(Object[] arr_object) throws Exception {
        }
    }

    static final class Array7Func implements Function {
        final Function7 niq;

        Array7Func(Function7 function70) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public Object apply(Object[] arr_object) throws Exception {
        }
    }

    static final class Array8Func implements Function {
        final Function8 nir;

        Array8Func(Function8 function80) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public Object apply(Object[] arr_object) throws Exception {
        }
    }

    static final class Array9Func implements Function {
        final Function9 nis;

        Array9Func(Function9 function90) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public Object apply(Object[] arr_object) throws Exception {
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
        final BooleanSupplier nit;

        BooleanSupplierPredicateReverse(BooleanSupplier booleanSupplier0) {
        }

        @Override  // io.reactivex.functions.Predicate
        public boolean test(Object object0) throws Exception {
            return this.nit.getAsBoolean() ^ 1;
        }
    }

    public static class BoundedConsumer implements Consumer {
        final int bufferSize;

        BoundedConsumer(int v) {
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        public void accept(Subscription subscription0) throws Exception {
        }
    }

    static final class CastToClass implements Function {
        final Class clazz;

        CastToClass(Class class0) {
            this.clazz = class0;
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }
    }

    static final class ClassFilter implements Predicate {
        final Class clazz;

        ClassFilter(Class class0) {
        }

        @Override  // io.reactivex.functions.Predicate
        public boolean test(Object object0) throws Exception {
        }
    }

    static final class EmptyAction implements Action {
        @Override  // io.reactivex.functions.Action
        public void run() {
        }

        @Override
        public String toString() {
        }
    }

    static final class EmptyConsumer implements Consumer {
        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) {
        }

        @Override
        public String toString() {
            return "EmptyConsumer";
        }
    }

    static final class EmptyLongConsumer implements LongConsumer {
        @Override  // io.reactivex.functions.LongConsumer
        public void accept(long v) {
        }
    }

    static final class EmptyRunnable implements Runnable {
        @Override
        public void run() {
        }

        @Override
        public String toString() {
            return "EmptyRunnable";
        }
    }

    static final class EqualsPredicate implements Predicate {
        final Object value;

        EqualsPredicate(Object object0) {
        }

        @Override  // io.reactivex.functions.Predicate
        public boolean test(Object object0) throws Exception {
        }
    }

    static final class ErrorConsumer implements Consumer {
        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        public void accept(Throwable throwable0) {
        }
    }

    static final class FalsePredicate implements Predicate {
        @Override  // io.reactivex.functions.Predicate
        public boolean test(Object object0) {
            return false;
        }
    }

    static final class FutureAction implements Action {
        final Future future;

        FutureAction(Future future0) {
            this.future = future0;
        }

        @Override  // io.reactivex.functions.Action
        public void run() throws Exception {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class HashSetCallable extends Enum implements Callable {
        public static final enum HashSetCallable niu;
        private static final HashSetCallable[] niv;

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

    static final class Identity implements Function {
        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) {
            return object0;
        }

        @Override
        public String toString() {
        }
    }

    static final class JustValue implements Function, Callable {
        final Object value;

        JustValue(Object object0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        @Override
        public Object call() throws Exception {
            return this.value;
        }
    }

    static final class ListSorter implements Function {
        final Comparator comparator;

        ListSorter(Comparator comparator0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public List apply(List list0) {
        }
    }

    static final class MaxRequestSubscription implements Consumer {
        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        public void accept(Subscription subscription0) throws Exception {
            subscription0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class NaturalComparator extends Enum implements Comparator {
        public static final enum NaturalComparator niw;
        private static final NaturalComparator[] nix;

        static {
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

    static final class NaturalObjectComparator implements Comparator {
        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    static final class NotificationOnComplete implements Action {
        final Consumer niy;

        NotificationOnComplete(Consumer consumer0) {
        }

        @Override  // io.reactivex.functions.Action
        public void run() throws Exception {
        }
    }

    static final class NotificationOnError implements Consumer {
        final Consumer niy;

        NotificationOnError(Consumer consumer0) {
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        public void accept(Throwable throwable0) throws Exception {
        }
    }

    static final class NotificationOnNext implements Consumer {
        final Consumer niy;

        NotificationOnNext(Consumer consumer0) {
        }

        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }
    }

    static final class NullCallable implements Callable {
        @Override
        public Object call() {
        }
    }

    static final class OnErrorMissingConsumer implements Consumer {
        @Override  // io.reactivex.functions.Consumer
        public void accept(Object object0) throws Exception {
        }

        public void accept(Throwable throwable0) {
        }
    }

    static final class TimestampFunction implements Function {
        final Scheduler scheduler;
        final TimeUnit unit;

        TimestampFunction(TimeUnit timeUnit0, Scheduler scheduler0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public Timed fI(Object object0) throws Exception {
        }
    }

    static final class ToMapKeySelector implements BiConsumer {
        private final Function keySelector;

        ToMapKeySelector(Function function0) {
        }

        @Override  // io.reactivex.functions.BiConsumer
        public void accept(Object object0, Object object1) throws Exception {
        }

        public void accept(Map map0, Object object0) throws Exception {
        }
    }

    static final class ToMapKeyValueSelector implements BiConsumer {
        private final Function keySelector;
        private final Function valueSelector;

        ToMapKeyValueSelector(Function function0, Function function1) {
            this.valueSelector = function0;
            this.keySelector = function1;
        }

        @Override  // io.reactivex.functions.BiConsumer
        public void accept(Object object0, Object object1) throws Exception {
            this.accept(((Map)object0), object1);
        }

        public void accept(Map map0, Object object0) throws Exception {
            map0.put(this.keySelector.apply(object0), this.valueSelector.apply(object0));
        }
    }

    static final class ToMultimapKeyValueSelector implements BiConsumer {
        private final Function keySelector;
        private final Function niz;
        private final Function valueSelector;

        ToMultimapKeyValueSelector(Function function0, Function function1, Function function2) {
            this.niz = function0;
            this.valueSelector = function1;
            this.keySelector = function2;
        }

        @Override  // io.reactivex.functions.BiConsumer
        public void accept(Object object0, Object object1) throws Exception {
        }

        public void accept(Map map0, Object object0) throws Exception {
            Object object1 = this.keySelector.apply(object0);
            Collection collection0 = (Collection)map0.get(object1);
            if(collection0 == null) {
                collection0 = (Collection)this.niz.apply(object1);
                map0.put(object1, collection0);
            }
            collection0.add(this.valueSelector.apply(object0));
        }
    }

    static final class TruePredicate implements Predicate {
        @Override  // io.reactivex.functions.Predicate
        public boolean test(Object object0) {
        }
    }

    public static final Runnable EMPTY_RUNNABLE;
    static final Comparator NATURAL_COMPARATOR;
    static final Callable NULL_SUPPLIER;
    static final Function nib;
    public static final Action nic;
    static final Consumer nid;
    public static final Consumer nie;
    public static final Consumer nif;
    public static final LongConsumer nig;
    static final Predicate nih;
    static final Predicate nii;
    public static final Consumer nij;

    static {
    }

    public static Predicate Illlllllllllllllllll(Class class0) {
    }

    public static Function Illllllllllllllllllll(Class class0) {
    }

    public static BiConsumer Illllllllllllllllllllllllllll(Function function0) {
    }

    public static Consumer Wo(int v) {
    }

    public static Consumer Wwwwwwwwwwww(Action action0) {
    }

    public static Action Wwwwwwwwwwwww(Consumer consumer0) {
        return new NotificationOnComplete(consumer0);
    }

    public static Consumer Wwwwwwwwwwwwww(Consumer consumer0) {
    }

    public static Consumer Wwwwwwwwwwwwwww(Consumer consumer0) {
    }

    public static Action Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Future future0) {
    }

    public static Predicate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BooleanSupplier booleanSupplier0) {
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Comparator comparator0) {
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeUnit timeUnit0, Scheduler scheduler0) {
        return new TimestampFunction(timeUnit0, scheduler0);
    }

    public static BiConsumer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, Function function1) {
        return new ToMapKeyValueSelector(function1, function0);
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BiFunction biFunction0) {
    }

    public static BiConsumer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function function0, Function function1, Function function2) {
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function3 function30) {
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function4 function40) {
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function5 function50) {
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function6 function60) {
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function7 function70) {
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function8 function80) {
    }

    public static Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function9 function90) {
    }

    public static Callable createArrayList(int v) {
    }

    public static Callable createHashSet() {
    }

    public static Function eiC() {
    }

    public static Consumer eiD() {
    }

    public static Predicate eiE() {
    }

    public static Predicate eiF() {
    }

    public static Function fG(Object object0) {
    }

    public static Predicate fH(Object object0) {
    }

    public static Callable justCallable(Object object0) {
        return new JustValue(object0);
    }

    public static Comparator naturalComparator() {
    }

    public static Comparator naturalOrder() {
    }

    public static Callable nullSupplier() {
    }
}

