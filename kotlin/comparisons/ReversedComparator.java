package kotlin.comparisons;

import java.util.Comparator;

final class ReversedComparator implements Comparator {
    private final Comparator comparator;

    public ReversedComparator(Comparator comparator0) {
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.comparator.compare(object1, object0);
    }

    public final Comparator getComparator() {
    }

    @Override
    public final Comparator reversed() {
    }
}

