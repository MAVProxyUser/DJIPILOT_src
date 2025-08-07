package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;

public final class ComparisonsKt__ComparisonsKt.thenByDescending.2 implements Comparator {
    final Function1 $selector;
    final Comparator nxI;
    final Comparator nxL;

    public ComparisonsKt__ComparisonsKt.thenByDescending.2(Comparator comparator0, Comparator comparator1, Function1 function10) {
    }

    @Override
    public final int compare(Object object0, Object object1) {
        int v = this.nxL.compare(object0, object1);
        if(v == 0) {
            Object object2 = this.$selector.invoke(object1);
            Object object3 = this.$selector.invoke(object0);
            return this.nxI.compare(object2, object3);
        }
        return v;
    }
}

