package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

final class NaturalOrderComparator implements Comparator {
    public static final NaturalOrderComparator nxP;

    static {
    }

    public int compare(Comparable comparable0, Comparable comparable1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(comparable0, "a");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(comparable1, "b");
        return comparable0.compareTo(comparable1);
    }

    @Override
    public int compare(Object object0, Object object1) {
    }

    @Override
    public final Comparator reversed() {
    }
}

