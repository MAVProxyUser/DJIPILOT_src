package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.markers.KMappedMarker;

public final class ArraysKt___ArraysKt.asIterable..inlined.Iterable.2 implements Iterable, KMappedMarker {
    final byte[] nwB;

    public ArraysKt___ArraysKt.asIterable..inlined.Iterable.2(byte[] arr_b) {
    }

    @Override
    public Iterator iterator() {
        return ArrayIteratorsKt.ay(this.nwB);
    }
}

