package kotlin;

public @interface Experimental {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Level extends Enum {
        public static final enum Level ERROR;
        public static final enum Level WARNING;
        private static final Level[] nvD;

        static {
        }

        private Level(String s, int v) {
        }

        public static Level valueOf(String s) {
        }

        public static Level[] values() {
        }
    }

    Level level();
}

