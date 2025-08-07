package javax.annotation;

public @interface Resource {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AuthenticationType extends Enum {
        public static final enum AuthenticationType APPLICATION;
        public static final enum AuthenticationType CONTAINER;
        private static final AuthenticationType[] nvm;

        static {
        }

        private AuthenticationType(String s, int v) {
        }

        public static AuthenticationType valueOf(String s) {
        }

        public static final AuthenticationType[] values() {
        }
    }

    AuthenticationType authenticationType();

    String description();

    String mappedName();

    String name();

    boolean shareable();

    Class type();
}

