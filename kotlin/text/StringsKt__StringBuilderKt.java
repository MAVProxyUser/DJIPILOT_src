package kotlin.text;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

class StringsKt__StringBuilderKt extends StringsKt__StringBuilderJVMKt {
    private static final String Wwwwwwwwwwwwwwwww(Function1 function10) {
        StringBuilder stringBuilder0 = new StringBuilder();
        function10.invoke(stringBuilder0);
        String s = stringBuilder0.toString();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    private static final String Wwwwwwwwwwwwwwwwwwwww(int v, Function1 function10) {
    }

    private static final StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0) {
    }

    private static final StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, Object object0) {
        stringBuilder0.append(object0);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, "append(\'\\n\')");
        return stringBuilder0;
    }

    private static final StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, char c) {
    }

    private static final StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, CharSequence charSequence0) {
        stringBuilder0.append(charSequence0);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, "append(\'\\n\')");
        return stringBuilder0;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use append(value: Any?) instead", replaceWith = @ReplaceWith(expression = "append(value = obj)", imports = {}))
    private static final StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, Object object0) {
        stringBuilder0.append(object0);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, "this.append(obj)");
        return stringBuilder0;
    }

    private static final StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, String s) {
    }

    private static final StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, boolean z) {
    }

    private static final StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, char[] arr_c) {
    }

    public static final StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, Object[] arr_object) {
    }

    public static final StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, String[] arr_s) {
    }
}

