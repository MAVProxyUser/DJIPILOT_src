package com.google.zxing.oned.rss.expanded;

import com.google.zxing.oned.rss.DataCharacter;
import com.google.zxing.oned.rss.FinderPattern;

final class ExpandedPair {
    private final FinderPattern finderPattern;
    private final DataCharacter leftChar;
    private final boolean mayBeLast;
    private final DataCharacter rightChar;

    ExpandedPair(DataCharacter dataCharacter0, DataCharacter dataCharacter1, FinderPattern finderPattern0, boolean z) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    private static boolean equalsOrNull(Object object0, Object object1) {
        return object0 == null ? object1 == null : object0.equals(object1);
    }

    FinderPattern getFinderPattern() {
    }

    DataCharacter getLeftChar() {
    }

    DataCharacter getRightChar() {
        return this.rightChar;
    }

    @Override
    public int hashCode() {
    }

    private static int hashNotNull(Object object0) {
        return object0 == null ? 0 : object0.hashCode();
    }

    boolean mayBeLast() {
    }

    public boolean mustBeLast() {
        return this.rightChar == null;
    }

    @Override
    public String toString() {
    }
}

