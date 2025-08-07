package com.google.zxing.oned.rss.expanded.decoders;

final class DecodedChar extends DecodedObject {
    static final char FNC1;
    private final char value;

    DecodedChar(int v, char c) {
        super(v);
        this.value = c;
    }

    char getValue() {
    }

    boolean isFNC1() {
        return this.value == 36;
    }
}

