package io.reactivex.internal.util;

import io.reactivex.functions.BiFunction;
import java.util.List;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ListAddBiConsumer extends Enum implements BiFunction {
    public static final enum ListAddBiConsumer INSTANCE;
    private static final ListAddBiConsumer[] noE;

    static {
    }

    private ListAddBiConsumer(String s, int v) {
        super(s, v);
    }

    @Override  // io.reactivex.functions.BiFunction
    public Object apply(Object object0, Object object1) throws Exception {
    }

    public List apply(List list0, Object object0) throws Exception {
    }

    public static BiFunction instance() {
    }

    public static ListAddBiConsumer valueOf(String s) {
    }

    public static ListAddBiConsumer[] values() {
        return (ListAddBiConsumer[])ListAddBiConsumer.noE.clone();
    }
}

