package butterknife;

public @interface OnPageChange {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Callback extends Enum {
        private static final Callback[] $VALUES;
        public static final enum Callback PAGE_SCROLLED;
        public static final enum Callback PAGE_SCROLL_STATE_CHANGED;
        public static final enum Callback PAGE_SELECTED;

        static {
        }

        private Callback(String s, int v) {
        }

        public static Callback valueOf(String s) {
        }

        public static Callback[] values() {
        }
    }

    Callback callback();

    int[] value();
}

