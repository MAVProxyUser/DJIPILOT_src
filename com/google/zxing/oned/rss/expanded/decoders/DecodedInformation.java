package com.google.zxing.oned.rss.expanded.decoders;

final class DecodedInformation extends DecodedObject {
    private final String newString;
    private final boolean remaining;
    private final int remainingValue;

    DecodedInformation(int v, String s) {
        super(v);
        this.newString = s;
        this.remaining = false;
        this.remainingValue = 0;
    }

    DecodedInformation(int v, String s, int v1) {
    }

    String getNewString() {
    }

    int getRemainingValue() {
    }

    boolean isRemaining() {
    }
}

