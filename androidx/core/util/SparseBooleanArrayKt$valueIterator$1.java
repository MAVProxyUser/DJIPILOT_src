package androidx.core.util;

import android.util.SparseBooleanArray;
import kotlin.collections.BooleanIterator;

public final class SparseBooleanArrayKt.valueIterator.1 extends BooleanIterator {
    final SparseBooleanArray WG;
    private int index;

    SparseBooleanArrayKt.valueIterator.1(SparseBooleanArray sparseBooleanArray0) {
    }

    public final int getIndex() {
        return this.index;
    }

    @Override
    public boolean hasNext() {
    }

    @Override  // kotlin.collections.BooleanIterator
    public boolean nextBoolean() {
        int v = this.index;
        this.index = v + 1;
        return this.WG.valueAt(v);
    }

    public final void setIndex(int v) {
    }
}

