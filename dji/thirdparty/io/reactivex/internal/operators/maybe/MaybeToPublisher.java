package dji.thirdparty.io.reactivex.internal.operators.maybe;

import dji.thirdparty.io.reactivex.MaybeSource;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.org.reactivestreams.Publisher;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MaybeToPublisher extends Enum implements Function {
    private static final MaybeToPublisher[] $VALUES;
    public static final enum MaybeToPublisher INSTANCE;

    static {
    }

    private MaybeToPublisher(String s, int v) {
    }

    public Publisher apply(MaybeSource maybeSource0) throws Exception {
    }

    @Override  // dji.thirdparty.io.reactivex.functions.Function
    public Object apply(Object object0) throws Exception {
    }

    public static Function instance() {
    }

    public static MaybeToPublisher valueOf(String s) {
    }

    public static MaybeToPublisher[] values() {
    }
}

