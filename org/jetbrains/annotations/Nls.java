package org.jetbrains.annotations;

public @interface Nls {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Capitalization extends Enum {
        private static final Capitalization[] $VALUES;
        public static final enum Capitalization NotSpecified;
        public static final enum Capitalization Sentence;
        public static final enum Capitalization Title;

        static {
        }

        private Capitalization(String s, int v) {
        }

        public static Capitalization valueOf(String s) {
        }

        public static Capitalization[] values() {
        }
    }

    Capitalization capitalization();
}

