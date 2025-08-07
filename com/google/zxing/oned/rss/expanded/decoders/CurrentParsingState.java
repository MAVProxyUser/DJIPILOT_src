package com.google.zxing.oned.rss.expanded.decoders;

final class CurrentParsingState {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class State extends Enum {
        private static final State[] $VALUES;
        public static final enum State ALPHA;
        public static final enum State ISO_IEC_646;
        public static final enum State NUMERIC;

        static {
        }

        private State(String s, int v) {
        }

        public static State valueOf(String s) {
            return (State)Enum.valueOf(State.class, s);
        }

        public static State[] values() {
        }
    }

    private State encoding;
    private int position;

    int getPosition() {
    }

    void incrementPosition(int v) {
        this.position += v;
    }

    boolean isAlpha() {
    }

    boolean isIsoIec646() {
    }

    boolean isNumeric() {
    }

    void setAlpha() {
        this.encoding = State.ALPHA;
    }

    void setIsoIec646() {
    }

    void setNumeric() {
    }

    void setPosition(int v) {
        this.position = v;
    }
}

