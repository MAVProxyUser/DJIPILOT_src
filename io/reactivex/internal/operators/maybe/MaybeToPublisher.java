package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeSource;
import io.reactivex.functions.Function;
import org.reactivestreams.Publisher;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MaybeToPublisher extends Enum implements Function {
    public static final enum MaybeToPublisher INSTANCE;
    private static final MaybeToPublisher[] nli;

    static {
    }

    private MaybeToPublisher(String s, int v) {
    }

    @Override  // io.reactivex.functions.Function
    public Object apply(Object object0) throws Exception {
    }

    public Publisher apply(MaybeSource maybeSource0) throws Exception {
    }

    public static Function instance() {
        return MaybeToPublisher.INSTANCE;
    }

    public static MaybeToPublisher valueOf(String s) {
    }

    public static MaybeToPublisher[] values() {
    }
}

