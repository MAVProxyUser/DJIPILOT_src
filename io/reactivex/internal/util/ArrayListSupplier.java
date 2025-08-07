package io.reactivex.internal.util;

import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ArrayListSupplier extends Enum implements Function, Callable {
    public static final enum ArrayListSupplier INSTANCE;
    private static final ArrayListSupplier[] noA;

    static {
    }

    private ArrayListSupplier(String s, int v) {
        super(s, v);
    }

    @Override  // io.reactivex.functions.Function
    public Object apply(Object object0) throws Exception {
    }

    public List apply(Object object0) throws Exception {
        return new ArrayList();
    }

    public static Callable asCallable() {
    }

    public static Function asFunction() {
    }

    @Override
    public Object call() throws Exception {
        return this.call();
    }

    public List call() throws Exception {
    }

    public static ArrayListSupplier valueOf(String s) {
    }

    public static ArrayListSupplier[] values() {
    }
}

