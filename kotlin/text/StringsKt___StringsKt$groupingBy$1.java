package kotlin.text;

import java.util.Iterator;
import kotlin.collections.Grouping;
import kotlin.jvm.functions.Function1;

public final class StringsKt___StringsKt.groupingBy.1 implements Grouping {
    final CharSequence nCD;
    final Function1 nwT;

    public StringsKt___StringsKt.groupingBy.1(CharSequence charSequence0, Function1 function10) {
        this.nCD = charSequence0;
        this.nwT = function10;
        super();
    }

    public Object Wwwwwwwwwwwwwww(char c) {
    }

    @Override  // kotlin.collections.Grouping
    public Iterator eoK() {
    }

    @Override  // kotlin.collections.Grouping
    public Object gu(Object object0) {
        return this.Wwwwwwwwwwwwwww(((Character)object0).charValue());
    }
}

