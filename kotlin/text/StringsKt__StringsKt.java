package kotlin.text;

import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CharIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

public class StringsKt__StringsKt extends StringsKt__StringsJVMKt {
    private static final String Ec(String s) {
    }

    private static final String Ed(String s) {
    }

    private static final String Ee(String s) {
    }

    public static final List Illlll(CharSequence charSequence0) {
    }

    public static final Sequence Illllll(CharSequence charSequence0) {
    }

    public static final int Illlllll(CharSequence charSequence0) {
    }

    public static final IntRange Illllllll(CharSequence charSequence0) {
    }

    public static final CharIterator Illlllllll(CharSequence charSequence0) {
    }

    private static final boolean Illllllllll(CharSequence charSequence0) {
    }

    private static final boolean Illlllllllll(CharSequence charSequence0) {
    }

    private static final boolean Illllllllllll(CharSequence charSequence0) {
    }

    public static final CharSequence Illlllllllllll(CharSequence charSequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$trimEnd");
        int v = charSequence0.length();
        do {
            --v;
            if(v < 0) {
                return "";
            }
        }
        while(CharsKt.isWhitespace(charSequence0.charAt(v)));
        return charSequence0.subSequence(0, v + 1);
    }

    public static final CharSequence Illllllllllllll(CharSequence charSequence0) {
    }

    private static final boolean Illllllllllllllllllll(CharSequence charSequence0) {
    }

    public static final String Illlllllllllllllllllllll(String s, String s1, String s2) {
    }

    public static final String Illllllllllllllllllllllll(String s, String s1, String s2) {
    }

    public static final String Illlllllllllllllllllllllll(String s, String s1, String s2) {
    }

    public static final String Illllllllllllllllllllllllll(String s, String s1, String s2) {
    }

    public static final String Wwwwww(String s, String s1, String s2, String s3) {
    }

    public static final String Wwwwwww(String s, String s1, String s2, String s3) {
    }

    public static final String Wwwwwwww(String s, String s1, String s2, String s3) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$replaceAfter");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s1, "delimiter");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s2, "replacement");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s3, "missingDelimiterValue");
        int v = StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, 0, false, 6, null);
        return v == -1 ? s3 : StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v + s1.length(), s.length(), s2).toString();
    }

    public static final String Wwwwwwwww(String s, String s1, String s2, String s3) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    private static final CharSequence Wwwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Function1 function10) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, charSequence1, z);
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, int v, boolean z) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, int v, boolean z, int v1, Object object0) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1, String s2) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1, String s2, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CharSequence charSequence0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, int v, Object object0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Function1 function10) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, int v, boolean z) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, int v, boolean z, int v1, Object object0) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$removeRange");
        if(v1 >= v) {
            if(v1 == v) {
                return charSequence0.subSequence(0, charSequence0.length());
            }
            StringBuilder stringBuilder0 = new StringBuilder(charSequence0.length() - (v1 - v));
            stringBuilder0.append(charSequence0, 0, v);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, "this.append(value, startIndex, endIndex)");
            stringBuilder0.append(charSequence0, v1, charSequence0.length());
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(stringBuilder0, "this.append(value, startIndex, endIndex)");
            return stringBuilder0;
        }
        throw new IndexOutOfBoundsException("End index (" + v1 + ") is less than start index (" + v + ").");
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, IntRange intRange0) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$trimEnd");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_c, "chars");
        int v = charSequence0.length();
        do {
            --v;
            if(v < 0) {
                return "";
            }
        }
        while(ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_c, charSequence0.charAt(v)));
        return charSequence0.subSequence(0, v + 1);
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, charSequence1, z);
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1, String s2) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1, String s2, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CharSequence charSequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$removeSuffix");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "suffix");
        if(StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, charSequence0, false, 2, null)) {
            s = s.substring(0, s.length() - charSequence0.length());
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        return s;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, int v, Object object0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Function1 function10) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, IntRange intRange0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char[] arr_c) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char c, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char c, boolean z, int v, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char c, int v, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$lastIndexOf");
        return (z) || !(charSequence0 instanceof String) ? StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, new char[]{c}, v, z) : ((String)charSequence0).lastIndexOf(((int)c), v);
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char c, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = StringsKt.Illlllll(charSequence0);
        }
        if((v1 & 4) != 0) {
            z = false;
        }
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, c, v, z);
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, String s, int v, boolean z) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, String s, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = StringsKt.Illlllll(charSequence0);
        }
        if((v1 & 4) != 0) {
            z = false;
        }
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, s, v, z);
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c, int v, boolean z) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c, int v, boolean z, int v1, Object object0) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, char c) {
    }

    public static CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, char c, int v1, Object object0) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function0 function00) {
        return StringsKt.isBlank(charSequence0) ? function00.invoke() : charSequence0;
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, IntRange intRange0) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Regex regex0, String s) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1, String s2) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1, String s2, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, char c) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, char c, int v1, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CharSequence charSequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$removePrefix");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "prefix");
        if(StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, charSequence0, false, 2, null)) {
            s = s.substring(charSequence0.length());
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "(this as java.lang.String).substring(startIndex)");
        }
        return s;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, int v, Object object0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, IntRange intRange0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char[] arr_c) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c, boolean z, int v) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c, boolean z, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, arr_c, z, v);
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, String[] arr_s, boolean z, int v) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, String[] arr_s, boolean z, int v, int v1, Object object0) {
    }

    public static final Pair Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, int v, boolean z) {
    }

    public static Pair Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = StringsKt.Illlllll(charSequence0);
        }
        if((v1 & 4) != 0) {
            z = false;
        }
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, collection0, v, z);
    }

    public static final Pair Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, int v, boolean z, boolean z1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char c, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$endsWith");
        return charSequence0.length() > 0 && (CharsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0.charAt(StringsKt.Illlllll(charSequence0)), c, z));
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char c, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, c, z);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, CharSequence charSequence1, int v1, int v2, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$regionMatchesImpl");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence1, "other");
        if(v1 >= 0 && v >= 0 && v <= charSequence0.length() - v2 && v1 <= charSequence1.length() - v2) {
            for(int v3 = 0; v3 < v2; ++v3) {
                if(!CharsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0.charAt(v + v3), charSequence1.charAt(v1 + v3), z)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$endsWith");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence1, "suffix");
        return (z) || !(charSequence0 instanceof String) || !(charSequence1 instanceof String) ? StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, charSequence0.length() - charSequence1.length(), charSequence1, 0, charSequence1.length(), z) : StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((String)charSequence0), ((String)charSequence1), false, 2, null);
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, charSequence1, z);
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Regex regex0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char c, int v, boolean z) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char c, int v, boolean z, int v1, Object object0) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, int v, int v1, boolean z, boolean z1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, int v, int v1, boolean z, boolean z1, int v2, Object object0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, String s, int v, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$indexOf");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "string");
        return (z) || !(charSequence0 instanceof String) ? StringsKt__StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, s, v, charSequence0.length(), z, false, 16, null) : ((String)charSequence0).indexOf(s, v);
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, String s, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0;
        }
        if((v1 & 4) != 0) {
            z = false;
        }
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, s, v, z);
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c, int v, boolean z) {
        int v5;
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$indexOfAny");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_c, "chars");
        if(!z && arr_c.length == 1 && ((charSequence0 instanceof String))) {
            return ((String)charSequence0).indexOf(ArraysKt.Wwwwwwwwwwwwww(arr_c), v);
        }
        int v1 = RangesKt.eA(v, 0);
        int v2 = StringsKt.Illlllll(charSequence0);
        if(v1 <= v2) {
            while(true) {
                int v3 = charSequence0.charAt(v1);
                int v4 = 0;
                while(v4 < arr_c.length) {
                    if(CharsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_c[v4], ((char)v3), z)) {
                        v5 = 1;
                        goto label_16;
                    }
                    ++v4;
                }
                v5 = 0;
            label_16:
                if(v5 != 0) {
                    return v1;
                }
                if(v1 == v2) {
                    return -1;
                }
                ++v1;
            }
        }
        return -1;
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c, int v, boolean z, int v1, Object object0) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, char c) {
    }

    public static CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, char c, int v1, Object object0) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1, CharSequence charSequence1) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, IntRange intRange0) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, IntRange intRange0, CharSequence charSequence1) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function0 function00) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1, int v2, Object object0) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Regex regex0, String s) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Regex regex0, Function1 function10) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1, String s2) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$replaceBefore");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s1, "replacement");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s2, "missingDelimiterValue");
        int v = StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, c, 0, false, 6, null);
        return v == -1 ? s2 : StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, 0, v, s1).toString();
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, String s1, String s2, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, char c) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, char c, int v1, Object object0) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, CharSequence charSequence0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CharSequence charSequence0, CharSequence charSequence1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$removeSurrounding");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "prefix");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence1, "suffix");
        if(s.length() >= charSequence0.length() + charSequence1.length() && (StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, charSequence0, false, 2, null)) && (StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, charSequence1, false, 2, null))) {
            s = s.substring(charSequence0.length(), s.length() - charSequence1.length());
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        return s;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, int v, Object object0) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, IntRange intRange0, CharSequence charSequence0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char[] arr_c) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$trim");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_c, "chars");
        int v = s.length() - 1;
        int v1 = 0;
        int v2 = 0;
        while(v1 <= v) {
            boolean z = ArraysKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_c, s.charAt((v2 == 0 ? v1 : v)));
            if(v2 == 0) {
                if(!z) {
                    v2 = 1;
                    continue;
                }
                ++v1;
                continue;
            }
            if(!z) {
                break;
            }
            --v;
        }
        return s.subSequence(v1, v + 1).toString();
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, String s, boolean z, int v) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Regex regex0, int v) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Regex regex0, int v, int v1, Object object0) {
    }

    public static final Pair Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, int v, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$findAnyOf");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "strings");
        return StringsKt__StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, collection0, v, z, false);
    }

    public static Pair Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, int v, boolean z, int v1, Object object0) {
    }

    private static final Pair Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, int v, boolean z, boolean z1) {
    }

    private static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c, int v, boolean z, int v1) {
    }

    static Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c, int v, boolean z, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            z = false;
        }
        if((v2 & 8) != 0) {
            v1 = 0;
        }
        return StringsKt__StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, arr_c, v, z, v1);
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c, boolean z, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$splitToSequence");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_c, "delimiters");
        return SequencesKt.Wwwwwwww(StringsKt__StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, arr_c, 0, z, v, 2, null), new StringsKt__StringsKt.splitToSequence.2(charSequence0));
    }

    public static Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char[] arr_c, boolean z, int v, int v1, Object object0) {
    }

    private static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, String[] arr_s, int v, boolean z, int v1) {
    }

    static Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, String[] arr_s, int v, boolean z, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            z = false;
        }
        if((v2 & 8) != 0) {
            v1 = 0;
        }
        return StringsKt__StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, arr_s, v, z, v1);
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, String[] arr_s, boolean z, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$splitToSequence");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_s, "delimiters");
        return SequencesKt.Wwwwwwww(StringsKt__StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, arr_s, 0, z, v, 2, null), new StringsKt__StringsKt.splitToSequence.1(charSequence0));
    }

    public static Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, String[] arr_s, boolean z, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, arr_s, z, v);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char c, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, char c, boolean z, int v, Object object0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, int v, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$startsWith");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence1, "prefix");
        return (z) || !(charSequence0 instanceof String) || !(charSequence1 instanceof String) ? StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, v, charSequence1, 0, charSequence1.length(), z) : StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((String)charSequence0), ((String)charSequence1), v, false, 4, null);
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, int v, boolean z, int v1, Object object0) {
        if((v1 & 4) != 0) {
            z = false;
        }
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, charSequence1, v, z);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, boolean z, int v, Object object0) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Regex regex0) {
        return regex0.matches(charSequence0);
    }

    private static final boolean isEmpty(CharSequence charSequence0) {
    }

    private static final String ps(String s) {
    }

    private static final String substring(CharSequence charSequence0, int v, int v1) {
    }

    public static final CharSequence trim(CharSequence charSequence0) {
    }
}

