package kotlinx.android.extensions;

import kotlin.jvm.internal.DefaultConstructorMarker;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CacheImplementation extends Enum {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final CacheImplementation eur() {
        }
    }

    public static final Companion Companion;
    public static final enum CacheImplementation HASH_MAP;
    public static final enum CacheImplementation NO_CACHE;
    public static final enum CacheImplementation SPARSE_ARRAY;
    private static final CacheImplementation[] nDO;
    private static final CacheImplementation nDP;

    static {
    }

    private CacheImplementation(String s, int v) {
    }

    public static final CacheImplementation access$getDEFAULT$cp() {
    }

    public static CacheImplementation valueOf(String s) {
    }

    public static CacheImplementation[] values() {
    }
}

