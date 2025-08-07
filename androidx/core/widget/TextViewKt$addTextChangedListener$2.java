package androidx.core.widget;

import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

public final class TextViewKt.addTextChangedListener.2 extends Lambda implements Function4 {
    public static final TextViewKt.addTextChangedListener.2 INSTANCE;

    static {
        TextViewKt.addTextChangedListener.2.INSTANCE = new TextViewKt.addTextChangedListener.2();
    }

    @Override  // kotlin.jvm.functions.Function4
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        CharSequence charSequence0 = (CharSequence)object0;
        ((Number)object1).intValue();
        ((Number)object2).intValue();
        ((Number)object3).intValue();
        return Unit.nwa;
    }

    public final void invoke(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

