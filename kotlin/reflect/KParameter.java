package kotlin.reflect;

public interface KParameter extends KAnnotatedElement {
    public static final class DefaultImpls {
        public static void esJ() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Kind extends Enum {
        public static final enum Kind EXTENSION_RECEIVER;
        public static final enum Kind INSTANCE;
        public static final enum Kind VALUE;
        private static final Kind[] nAx;

        static {
        }

        private Kind(String s, int v) {
        }

        public static Kind valueOf(String s) {
        }

        public static Kind[] values() {
            return (Kind[])Kind.nAx.clone();
        }
    }

    KType esG();

    Kind esH();

    boolean esI();

    int getIndex();

    String getName();

    boolean isOptional();
}

