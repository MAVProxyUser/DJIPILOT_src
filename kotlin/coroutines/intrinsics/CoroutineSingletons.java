package kotlin.coroutines.intrinsics;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CoroutineSingletons extends Enum {
    public static final enum CoroutineSingletons COROUTINE_SUSPENDED;
    public static final enum CoroutineSingletons RESUMED;
    public static final enum CoroutineSingletons UNDECIDED;
    private static final CoroutineSingletons[] nyf;

    static {
    }

    private CoroutineSingletons(String s, int v) {
        super(s, v);
    }

    public static CoroutineSingletons valueOf(String s) {
    }

    public static CoroutineSingletons[] values() {
    }
}

