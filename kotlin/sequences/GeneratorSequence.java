package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

final class GeneratorSequence implements Sequence {
    private final Function0 nBc;
    private final Function1 nBd;

    public GeneratorSequence(Function0 function00, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function00, "getInitialValue");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "getNextValue");
        super();
        this.nBc = function00;
        this.nBd = function10;
    }

    @Override  // kotlin.sequences.Sequence
    public Iterator iterator() {
    }
}

