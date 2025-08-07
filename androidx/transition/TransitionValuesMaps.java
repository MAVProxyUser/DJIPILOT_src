package androidx.transition;

import android.util.SparseArray;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;

class TransitionValuesMaps {
    final SparseArray aPA;
    final LongSparseArray aPB;
    final ArrayMap aPC;
    final ArrayMap aPz;

    TransitionValuesMaps() {
        this.aPz = new ArrayMap();
        this.aPA = new SparseArray();
        this.aPB = new LongSparseArray();
        this.aPC = new ArrayMap();
    }
}

