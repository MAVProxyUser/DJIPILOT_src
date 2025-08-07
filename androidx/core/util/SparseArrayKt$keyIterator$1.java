package androidx.core.util;

import android.util.SparseArray;
import kotlin.collections.IntIterator;

public final class SparseArrayKt.keyIterator.1 extends IntIterator {
    final SparseArray WD;
    private int index;

    SparseArrayKt.keyIterator.1(SparseArray sparseArray0) {
        this.WD = sparseArray0;
    }

    public final int getIndex() {
    }

    @Override
    public boolean hasNext() {
        return this.index < this.WD.size();
    }

    @Override  // kotlin.collections.IntIterator
    public int nextInt() {
        int v = this.index;
        this.index = v + 1;
        return this.WD.keyAt(v);
    }

    public final void setIndex(int v) {
    }
}

