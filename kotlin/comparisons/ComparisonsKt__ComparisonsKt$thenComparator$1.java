package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

public final class ComparisonsKt__ComparisonsKt.thenComparator.1 implements Comparator {
    final Comparator nxM;
    final Function2 nxN;

    public ComparisonsKt__ComparisonsKt.thenComparator.1(Comparator comparator0, Function2 function20) {
        this.nxM = comparator0;
        this.nxN = function20;
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        int v = this.nxM.compare(object0, object1);
        return v == 0 ? ((Number)this.nxN.invoke(object0, object1)).intValue() : v;
    }
}

