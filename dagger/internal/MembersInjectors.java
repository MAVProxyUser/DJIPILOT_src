package dagger.internal;

import dagger.MembersInjector;

public final class MembersInjectors {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class NoOpMembersInjector extends Enum implements MembersInjector {
        public static final enum NoOpMembersInjector iRF;
        private static final NoOpMembersInjector[] iRG;

        static {
        }

        private NoOpMembersInjector(String s, int v) {
            super(s, v);
        }

        @Override  // dagger.MembersInjector
        public void O00000000(Object object0) {
            Preconditions.checkNotNull(object0, "Cannot inject members into a null reference");
        }

        public static NoOpMembersInjector valueOf(String s) {
        }

        public static NoOpMembersInjector[] values() {
        }
    }

    public static MembersInjector cMR() {
    }
}

