package io.reactivex.internal.operators.single;

import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;

public final class SingleInternalHelper {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class NoSuchElementCallable extends Enum implements Callable {
        public static final enum NoSuchElementCallable nnl;
        private static final NoSuchElementCallable[] nnm;

        static {
        }

        private NoSuchElementCallable(String s, int v) {
        }

        @Override
        public Object call() throws Exception {
            return this.call();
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
        public static final enum ToFlowable nnn;
        private static final ToFlowable[] nno;

        static {
        }

        private ToFlowable(String s, int v) {
            super(s, v);
        }

        public Publisher Wwwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public static ToFlowable valueOf(String s) {
        }

        public static ToFlowable[] values() {
            return (ToFlowable[])ToFlowable.nno.clone();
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
            this.sit = iterator0;
        }

        public Flowable ejt() {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        @Override
        public void remove() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ToObservable extends Enum implements Function {
        public static final enum ToObservable nnp;
        private static final ToObservable[] nnq;

        static {
        }

        private ToObservable(String s, int v) {
            super(s, v);
        }

        public Observable Wwwwwwwwwwwwwwwwwwwww(SingleSource singleSource0) {
        }

        @Override  // io.reactivex.functions.Function
        public Object apply(Object object0) throws Exception {
        }

        public static ToObservable valueOf(String s) {
            return (ToObservable)Enum.valueOf(ToObservable.class, s);
        }

        public static ToObservable[] values() {
        }
    }

    public static Function ejr() {
    }

    public static Function ejs() {
    }

    public static Callable emptyThrower() {
    }

    public static Iterable iterableToFlowable(Iterable iterable0) {
    }
}

