package com.squareup.wire;

public @interface WireField {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Label extends Enum {
        public static final enum Label ONE_OF;
        public static final enum Label OPTIONAL;
        public static final enum Label PACKED;
        public static final enum Label REPEATED;
        public static final enum Label REQUIRED;
        private static final Label[] iAU;

        static {
        }

        private Label(String s, int v) {
            super(s, v);
        }

        boolean cFw() {
        }

        boolean isPacked() {
            return this == Label.PACKED;
        }

        boolean isRepeated() {
        }

        public static Label valueOf(String s) {
        }

        public static Label[] values() {
        }
    }

    String adapter();

    String keyAdapter();

    Label label();

    boolean redacted();

    int tag();
}

