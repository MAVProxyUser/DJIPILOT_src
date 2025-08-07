package androidx.annotation;

public @interface RestrictTo {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Scope extends Enum {
        public static final enum Scope GROUP_ID;
        private static final Scope[] Kkkkkk;
        public static final enum Scope LIBRARY;
        public static final enum Scope LIBRARY_GROUP;
        public static final enum Scope LIBRARY_GROUP_PREFIX;
        public static final enum Scope SUBCLASSES;
        public static final enum Scope TESTS;

        static {
            Scope.LIBRARY = new Scope("LIBRARY", 0);
            Scope.LIBRARY_GROUP = new Scope("LIBRARY_GROUP", 1);
            Scope.LIBRARY_GROUP_PREFIX = new Scope("LIBRARY_GROUP_PREFIX", 2);
            Scope.GROUP_ID = new Scope("GROUP_ID", 3);
            Scope.TESTS = new Scope("TESTS", 4);
            Scope.SUBCLASSES = new Scope("SUBCLASSES", 5);
            Scope.Kkkkkk = new Scope[]{Scope.LIBRARY, Scope.LIBRARY_GROUP, Scope.LIBRARY_GROUP_PREFIX, Scope.GROUP_ID, Scope.TESTS, Scope.SUBCLASSES};
        }

        private Scope(String s, int v) {
        }

        public static Scope valueOf(String s) {
        }

        public static Scope[] values() {
            return (Scope[])Scope.Kkkkkk.clone();
        }
    }

    Scope[] value();
}

