package com.google.zxing.oned.rss.expanded;

import java.util.ArrayList;
import java.util.List;

final class ExpandedRow {
    private final List pairs;
    private final int rowNumber;
    private final boolean wasReversed;

    ExpandedRow(List list0, int v, boolean z) {
        this.pairs = new ArrayList(list0);
        this.rowNumber = v;
        this.wasReversed = z;
    }

    @Override
    public boolean equals(Object object0) {
    }

    List getPairs() {
    }

    int getRowNumber() {
        return this.rowNumber;
    }

    @Override
    public int hashCode() {
        return this.pairs.hashCode() ^ Boolean.valueOf(this.wasReversed).hashCode();
    }

    boolean isEquivalent(List list0) {
    }

    boolean isReversed() {
    }

    @Override
    public String toString() {
    }
}

