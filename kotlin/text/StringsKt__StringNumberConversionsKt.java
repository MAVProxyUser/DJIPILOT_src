package kotlin.text;

import kotlin.jvm.internal.Intrinsics;

class StringsKt__StringNumberConversionsKt extends StringsKt__StringNumberConversionsJVMKt {
    public static final Byte DT(String s) {
    }

    public static final Short DU(String s) {
    }

    public static final Integer DV(String s) {
    }

    public static final Long DW(String s) {
    }

    public static final Void DX(String s) {
    }

    public static final Long IIllll(String s, int v) {
    }

    public static final Integer IIlllll(String s, int v) {
    }

    public static final Short IIllllll(String s, int v) {
    }

    public static final Byte IIlllllll(String s, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$toByteOrNull");
        Integer integer0 = StringsKt.IIlllll(s, v);
        if(integer0 != null) {
            int v1 = (int)integer0;
            return v1 < 0xFFFFFF80 || v1 > 0x7F ? null : ((byte)v1);
        }
        return null;
    }
}

