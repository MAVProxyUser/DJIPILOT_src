package butterknife.internal;

public @interface ListenerClass {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NONE extends Enum {
        private static final NONE[] $VALUES;

        static {
        }

        private NONE(String s, int v) {
        }

        public static NONE valueOf(String s) {
        }

        public static NONE[] values() {
        }
    }

    Class callbacks();

    ListenerMethod[] method();

    String remover();

    String setter();

    String targetType();

    String type();
}

