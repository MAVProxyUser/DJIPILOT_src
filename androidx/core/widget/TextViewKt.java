package androidx.core.widget;

import android.text.TextWatcher;
import android.widget.TextView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

public final class TextViewKt {
    public static final TextWatcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, Function4 function40) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(textView0, "$this$doOnTextChanged");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function40, "action");
        TextWatcher textWatcher0 = new TextViewKt.doOnTextChanged..inlined.addTextChangedListener.1(function40);
        textView0.addTextChangedListener(textWatcher0);
        return textWatcher0;
    }

    public static final TextWatcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, Function1 function10) {
    }

    public static final TextWatcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, Function4 function40) {
    }

    public static final TextWatcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, Function4 function40, Function4 function41, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(textView0, "$this$addTextChangedListener");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function40, "beforeTextChanged");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function41, "onTextChanged");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "afterTextChanged");
        TextWatcher textWatcher0 = new TextViewKt.addTextChangedListener.textWatcher.1(function10, function40, function41);
        textView0.addTextChangedListener(textWatcher0);
        return textWatcher0;
    }

    public static TextWatcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, Function4 function40, Function4 function41, Function1 function10, int v, Object object0) {
        if((v & 1) != 0) {
            function40 = TextViewKt.addTextChangedListener.1.INSTANCE;
        }
        if((v & 2) != 0) {
            function41 = TextViewKt.addTextChangedListener.2.INSTANCE;
        }
        if((v & 4) != 0) {
            function10 = TextViewKt.addTextChangedListener.3.INSTANCE;
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(textView0, "$this$addTextChangedListener");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function40, "beforeTextChanged");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function41, "onTextChanged");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "afterTextChanged");
        TextWatcher textWatcher0 = new TextViewKt.addTextChangedListener.textWatcher.1(function10, function40, function41);
        textView0.addTextChangedListener(textWatcher0);
        return textWatcher0;
    }
}

