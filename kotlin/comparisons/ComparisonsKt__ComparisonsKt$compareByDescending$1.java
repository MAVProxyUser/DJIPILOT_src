package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;

public final class ComparisonsKt__ComparisonsKt.compareByDescending.1 implements Comparator {
    final Function1 $selector;

    public ComparisonsKt__ComparisonsKt.compareByDescending.1(Function1 function10) {
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return ComparisonsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Comparable)this.$selector.invoke(object1)), ((Comparable)this.$selector.invoke(object0)));
    }
}

