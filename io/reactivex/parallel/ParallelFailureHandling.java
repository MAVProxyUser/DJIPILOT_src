package io.reactivex.parallel;

import io.reactivex.functions.BiFunction;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ParallelFailureHandling extends Enum implements BiFunction {
    public static final enum ParallelFailureHandling ERROR;
    public static final enum ParallelFailureHandling RETRY;
    public static final enum ParallelFailureHandling SKIP;
    public static final enum ParallelFailureHandling STOP;
    private static final ParallelFailureHandling[] noM;

    static {
    }

    private ParallelFailureHandling(String s, int v) {
    }

    public ParallelFailureHandling apply(Long long0, Throwable throwable0) {
    }

    @Override  // io.reactivex.functions.BiFunction
    public Object apply(Object object0, Object object1) throws Exception {
    }

    public static ParallelFailureHandling valueOf(String s) {
    }

    public static ParallelFailureHandling[] values() {
    }
}

