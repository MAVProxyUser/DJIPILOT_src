package dji.thirdparty.io.reactivex.internal.operators.single;

import dji.thirdparty.io.reactivex.Flowable;
import dji.thirdparty.io.reactivex.Observable;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.org.reactivestreams.Publisher;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;

public final class SingleInternalHelper {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class NoSuchElementCallable extends Enum implements Callable {
        private static final NoSuchElementCallable[] $VALUES;
        public static final enum NoSuchElementCallable INSTANCE;

        static {
            NoSuchElementCallable.INSTANCE = new NoSuchElementCallable("INSTANCE", 0);
            NoSuchElementCallable.$VALUES = new NoSuchElementCallable[]{NoSuchElementCallable.INSTANCE};
        }

        private NoSuchElementCallable(String s, int v) {
        }

        @Override
        public Object call() throws Exception {
        }

        public NoSuchElementException call() throws Exception {
        }

        public static NoSuchElementCallable valueOf(String s) {
        }

        public static NoSuchElementCallable[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ToFlowable extends Enum implements Function {
        private static final ToFlowable[] $VALUES;
        public static final enum ToFlowable INSTANCE;

        static {
        }

        private ToFlowable(String s, int v) {
        }

        public Publisher apply(SingleSource singleSource0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public static ToFlowable valueOf(String s) {
            return (ToFlowable)Enum.valueOf(ToFlowable.class, s);
        }

        public static ToFlowable[] values() {
        }
    }

    static final class ToFlowableIterable implements Iterable {
        private final Iterable sources;

        ToFlowableIterable(Iterable iterable0) {
        }

        @Override
        public Iterator iterator() {
        }
    }

    static final class ToFlowableIterator implements Iterator {
        private final Iterator sit;

        ToFlowableIterator(Iterator iterator0) {
        }

        @Override
        public boolean hasNext() {
        }

        public Flowable next() {
        }

        @Override
        public Object next() {
            return this.next();
        }

        @Override
        public void remove() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ToObservable extends Enum implements Function {
        private static final ToObservable[] $VALUES;
        public static final enum ToObservable INSTANCE;

        static {
        }

        private ToObservable(String s, int v) {
            super(s, v);
        }

        public Observable apply(SingleSource singleSource0) {
        }

        @Override  // dji.thirdparty.io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public static ToObservable valueOf(String s) {
            return (ToObservable)Enum.valueOf(ToObservable.class, s);
        }

        public static ToObservable[] values() {
        }
    }

    public static Callable emptyThrower() {
        return NoSuchElementCallable.INSTANCE;
    }

    public static Iterable iterableToFlowable(Iterable iterable0) {
    }

    public static Function toFlowable() {
    }

    public static Function toObservable() {
    }
}

