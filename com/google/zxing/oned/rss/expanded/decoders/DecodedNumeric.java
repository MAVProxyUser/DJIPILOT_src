package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;

final class DecodedNumeric extends DecodedObject {
    static final int FNC1;
    private final int firstDigit;
    private final int secondDigit;

    DecodedNumeric(int v, int v1, int v2) throws FormatException {
    }

    int getFirstDigit() {
    }

    int getSecondDigit() {
    }

    int getValue() {
        return this.firstDigit * 10 + this.secondDigit;
    }

    boolean isAnyFNC1() {
    }

    boolean isFirstDigitFNC1() {
    }

    boolean isSecondDigitFNC1() {
    }
}

