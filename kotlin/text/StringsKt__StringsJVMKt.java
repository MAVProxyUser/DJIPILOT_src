package kotlin.text;

import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

public class StringsKt__StringsJVMKt extends StringsKt__StringNumberConversionsKt {
    public static final byte[] DY(String s) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$encodeToByteArray");
        byte[] arr_b = s.getBytes(Charsets.UTF_8);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(arr_b, "(this as java.lang.String).getBytes(charset)");
        return arr_b;
    }

    private static final char[] DZ(String s) {
    }

    private static final String Ea(String s) {
        if(s != null) {
            String s1 = s.intern();
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s1, "(this as java.lang.String).intern()");
            return s1;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public static final String Eb(String s) {
    }

    private static final Pattern IIl(String s, int v) {
        Pattern pattern0 = Pattern.compile(s, v);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(pattern0, "java.util.regex.Pattern.compile(this, flags)");
        return pattern0;
    }

    private static final int IIll(String s, int v) {
        if(s != null) {
            return s.codePointBefore(v);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private static final int IIlll(String s, int v) {
        if(s != null) {
            return s.codePointAt(v);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private static final String Illllllllllllllllllll(byte[] arr_b, int v, int v1) {
    }

    private static final String Kkkk(char[] arr_c) {
    }

    public static final String Kkkkk(char[] arr_c) {
    }

    private static final String Wwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int v1) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwww(String s, String s1, int v) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwww(String s, String s1, int v) {
        if(s != null) {
            return s.indexOf(s1, v);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$compareTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s1, "other");
        return z ? s.compareToIgnoreCase(s1) : s.compareTo(s1);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z) {
    }

    public static final char[] Wwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$startsWith");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s1, "prefix");
        return z ? StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, 0, s1, 0, s1.length(), z) : s.startsWith(s1);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0) {
        return new String(stringBuilder0);
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, int v, int v1) {
        return new String(arr_c, v, v1);
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Locale locale0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, int v, int v1) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, char c1, boolean z) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, boolean z) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Locale locale0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z, int v, Object object0) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, int v) {
        if(s != null) {
            return s.lastIndexOf(((int)c), v);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, char c1, boolean z) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, char c1, boolean z, int v, Object object0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, boolean z) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, boolean z, int v, Object object0) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Locale locale0) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Locale locale0, Object[] arr_object) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringCompanionObject stringCompanionObject0, Locale locale0, String s, Object[] arr_object) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Charset charset0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char[] arr_c, int v, int v1, int v2, Object object0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z, int v, Object object0) {
    }

    private static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Charset charset0) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Charset charset0, int v, Object object0) {
    }

    private static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, int v) {
        if(s != null) {
            return s.indexOf(((int)c), v);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char c, char c1, boolean z, int v, Object object0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, boolean z, int v, Object object0) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Locale locale0) {
        if(s != null) {
            String s1 = s.toLowerCase(locale0);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s1, "(this as java.lang.String).toLowerCase(locale)");
            return s1;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Locale locale0, Object[] arr_object) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuffer stringBuffer0) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringCompanionObject stringCompanionObject0, String s, Object[] arr_object) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringCompanionObject stringCompanionObject0, Locale locale0, String s, Object[] arr_object) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, Charset charset0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, boolean z, int v2, Object object0) {
    }

    public static final Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringCompanionObject stringCompanionObject0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Pattern pattern0, int v) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Pattern pattern0, int v, int v1, Object object0) {
    }

    static Pattern Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, Object object0) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, CharSequence charSequence1, int v1, int v2, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, CharSequence charSequence1, int v1, int v2, boolean z, int v3, Object object0) {
        return (v3 & 16) == 0 ? StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, v, charSequence1, v1, v2, z) : StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, v, charSequence1, v1, v2, false);
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, int v2, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$regionMatches");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s1, "other");
        return z ? s.regionMatches(z, v, s1, v1, v2) : s.regionMatches(v, s1, v1, v2);
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, int v2, boolean z, int v3, Object object0) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CharSequence charSequence0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, boolean z, int v1, Object object0) {
        if((v1 & 4) != 0) {
            z = false;
        }
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, v, z);
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z, int v, Object object0) {
    }

    private static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, StringBuffer stringBuffer0) {
    }

    public static final byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, boolean z) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, boolean z, int v2, Object object0) {
    }

    public static char[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, int v2, Object object0) {
    }

    private static final char[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char[] arr_c, int v, int v1, int v2) {
    }

    static char[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, char[] arr_c, int v, int v1, int v2, int v3, Object object0) {
    }

    public static final String aB(byte[] arr_b) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(arr_b, "$this$decodeToString");
        return new String(arr_b, Charsets.UTF_8);
    }

    private static final String aC(byte[] arr_b) {
    }

    public static final String capitalize(String s) {
    }

    private static final String format(String s, Object[] arr_object) {
    }

    public static final boolean isBlank(CharSequence charSequence0) {
    }

    private static final String substring(String s, int v) {
    }

    private static final String substring(String s, int v, int v1) {
    }

    private static final String toLowerCase(String s) {
        if(s != null) {
            String s1 = s.toLowerCase();
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s1, "(this as java.lang.String).toLowerCase()");
            return s1;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    private static final String toUpperCase(String s) {
    }
}

