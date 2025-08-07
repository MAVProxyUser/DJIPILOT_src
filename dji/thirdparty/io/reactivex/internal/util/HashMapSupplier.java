package dji.thirdparty.io.reactivex.internal.util;

import java.util.Map;
import java.util.concurrent.Callable;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class HashMapSupplier extends Enum implements Callable {
    private static final HashMapSupplier[] $VALUES;
    public static final enum HashMapSupplier INSTANCE;

    static {
    }

    private HashMapSupplier(String s, int v) {
    }

    public static Callable asCallable() {
    }

    @Override
    public Object call() throws Exception {
    }

    public Map call() throws Exception {
    }

    public static HashMapSupplier valueOf(String s) {
    }

    public static HashMapSupplier[] values() {
    }
}

