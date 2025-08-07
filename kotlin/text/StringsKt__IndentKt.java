package kotlin.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

class StringsKt__IndentKt extends StringsKt__AppendableKt {
    public static final String DC(String s) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$trimIndent");
        return StringsKt.ah(s, "");
    }

    private static final int DD(String s) {
        int v = s.length();
        int v1;
        for(v1 = 0; v1 < v; ++v1) {
            if((CharsKt.isWhitespace(s.charAt(v1)) ^ 1) != 0) {
                return v1 == -1 ? s.length() : v1;
            }
        }
        v1 = -1;
        return v1 == -1 ? s.length() : v1;
    }

    private static final Function1 DE(String s) {
        return s.length() == 0 ? StringsKt__IndentKt.getIndentFunction.1.nCy : new StringsKt__IndentKt.getIndentFunction.2(s);
    }

    public static final String Illlllllllllllllllllllllllll(String s, String s1, String s2) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, Object object0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s1 = "";
        }
        return StringsKt.ah(s, s1);
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, Object object0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, int v, Object object0) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, Function1 function10, Function1 function11) {
    }

    public static final String ag(String s, String s1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$trimMargin");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s1, "marginPrefix");
        return StringsKt.Illlllllllllllllllllllllllll(s, "", s1);
    }

    public static final String ah(String s, String s1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$replaceIndent");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s1, "newIndent");
        List list0 = StringsKt.Illlll(s);
        Collection collection0 = new ArrayList();
        for(Object object0: list0) {
            if((StringsKt.isBlank(((String)object0)) ^ 1) == 0) {
                continue;
            }
            collection0.add(object0);
        }
        Collection collection1 = new ArrayList(CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((List)collection0), 10));
        for(Object object1: ((List)collection0)) {
            collection1.add(Integer.valueOf(StringsKt__IndentKt.DD(((String)object1))));
        }
        Integer integer0 = (Integer)CollectionsKt.Illllllllllllllllllllllllllll(((List)collection1));
        int v = 0;
        int v1 = integer0 == null ? 0 : ((int)integer0);
        int v2 = s.length() + s1.length() * list0.size();
        Function1 function10 = StringsKt__IndentKt.DE(s1);
        int v3 = CollectionsKt.gG(list0);
        Collection collection2 = new ArrayList();
        for(Object object2: list0) {
            if(v < 0) {
                CollectionsKt.eoS();
            }
            String s2 = (String)object2;
            if((v == 0 || v == v3) && (StringsKt.isBlank(s2))) {
                s2 = null;
            }
            else {
                String s3 = StringsKt.O0000000000(s2, v1);
                if(s3 != null) {
                    String s4 = (String)function10.invoke(s3);
                    if(s4 != null) {
                        s2 = s4;
                    }
                }
            }
            if(s2 != null) {
                collection2.add(s2);
            }
            ++v;
        }
        String s5 = ((StringBuilder)CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((List)collection2), new StringBuilder(v2), "\n", null, null, 0, null, null, 0x7C, null)).toString();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s5, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return s5;
    }

    public static final String ai(String s, String s1) {
    }
}

