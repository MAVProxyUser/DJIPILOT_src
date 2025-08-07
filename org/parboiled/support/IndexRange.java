package org.parboiled.support;

import org.parboiled.common.Preconditions;

public final class IndexRange {
    public static final IndexRange EMPTY;
    public final int end;
    public final int start;

    static {
    }

    public IndexRange(int v, int v1) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return !(object0 instanceof IndexRange) ? false : this.end == ((IndexRange)object0).end && this.start == ((IndexRange)object0).start;
    }

    @Override
    public int hashCode() {
    }

    public boolean isEmpty() {
    }

    public boolean isFollowedBy(IndexRange indexRange0) {
        Preconditions.checkArgNotNull(indexRange0, "other");
        return this.end == indexRange0.start;
    }

    public boolean isPrecededBy(IndexRange indexRange0) {
    }

    public int length() {
    }

    public IndexRange mergedWith(IndexRange indexRange0) {
    }

    public boolean overlapsWith(IndexRange indexRange0) {
    }

    @Override
    public String toString() {
    }

    public boolean touches(IndexRange indexRange0) {
        Preconditions.checkArgNotNull(indexRange0, "other");
        return indexRange0.end == this.start || this.end == indexRange0.start;
    }
}

