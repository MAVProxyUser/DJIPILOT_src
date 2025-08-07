package kotlin.collections;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class AbstractCollection.toString.1 extends Lambda implements Function1 {
    AbstractCollection.toString.1(AbstractCollection abstractCollection0) {
        AbstractCollection.this = abstractCollection0;
        super(1);
    }

    public final CharSequence gq(Object object0) {
        return object0 == AbstractCollection.this ? "(this Collection)" : String.valueOf(object0);
    }

    @Override  // kotlin.jvm.functions.Function1
    public Object invoke(Object object0) {
    }
}

