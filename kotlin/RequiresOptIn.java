package kotlin;

public @interface RequiresOptIn {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Level extends Enum {
        public static final enum Level ERROR;
        public static final enum Level WARNING;
        private static final Level[] nvJ;

        static {
            Level[] arr_requiresOptIn$Level = new Level[2];
            Level.WARNING = new Level("WARNING", 0);
            arr_requiresOptIn$Level[0] = Level.WARNING;
            Level.ERROR = new Level("ERROR", 1);
            arr_requiresOptIn$Level[1] = Level.ERROR;
            Level.nvJ = arr_requiresOptIn$Level;
        }

        private Level(String s, int v) {
            super(s, v);
        }

        public static Level valueOf(String s) {
        }

        public static Level[] values() {
        }
    }

    Level level();

    String message();
}

