package dji.thirdparty.io.reactivex.internal.util;

import dji.thirdparty.io.reactivex.functions.Function;
import java.util.List;
import java.util.concurrent.Callable;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ArrayListSupplier extends Enum implements Function, Callable {
    private static final ArrayListSupplier[] $VALUES;
    public static final enum ArrayListSupplier INSTANCE;

    static {
    }

    private ArrayListSupplier(String s, int v) {
    }

    @Override  // dji.thirdparty.io.reactivex.functions.Function
    public Object apply(Object object0) throws Exception {
    }

    public List apply(Object object0) throws Exception {
    }

    public static Callable asCallable() {
    }

    public static Function asFunction() {
    }

    @Override
    public Object call() throws Exception {
    }

    public List call() throws Exception {
    }

    public static ArrayListSupplier valueOf(String s) {
    }

    public static ArrayListSupplier[] values() {
    }
}

