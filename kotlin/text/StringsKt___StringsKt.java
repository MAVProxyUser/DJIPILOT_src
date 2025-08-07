package kotlin.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.UInt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

class StringsKt___StringsKt extends StringsKt___StringsJvmKt {
    private static final String Ef(String s) {
        if(s != null) {
            return StringsKt.IIllll(s).toString();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    public static final List IIl(CharSequence charSequence0) {
    }

    public static final List IIll(CharSequence charSequence0) {
    }

    public static final HashSet IIlll(CharSequence charSequence0) {
    }

    public static final CharSequence IIllll(CharSequence charSequence0) {
    }

    public static final Character IIlllll(CharSequence charSequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$singleOrNull");
        return charSequence0.length() == 1 ? Character.valueOf(charSequence0.charAt(0)) : null;
    }

    public static final char IIllllll(CharSequence charSequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$single");
        switch(charSequence0.length()) {
            case 0: {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            case 1: {
                return charSequence0.charAt(0);
            }
            default: {
                throw new IllegalArgumentException("Char sequence has more than one element.");
            }
        }
    }

    private static final Character IIlllllll(CharSequence charSequence0) {
    }

    private static final char IIllllllll(CharSequence charSequence0) {
    }

    public static final Character IIlllllllll(CharSequence charSequence0) {
    }

    public static final char Il(CharSequence charSequence0) {
    }

    public static final Character Ill(CharSequence charSequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$firstOrNull");
        return charSequence0.length() == 0 ? null : Character.valueOf(charSequence0.charAt(0));
    }

    public static final char Illl(CharSequence charSequence0) {
    }

    public static final Pair Illllllllllllllllllllllllll(CharSequence charSequence0, Function1 function10) {
    }

    private static final long Illlllllllllllllllllllllllll(CharSequence charSequence0, Function1 function10) {
    }

    private static final int Illllllllllllllllllllllllllll(CharSequence charSequence0, Function1 function10) {
        int v1 = 0;
        for(int v = 0; v < charSequence0.length(); ++v) {
            v1 = UInt.Xq(v1 + ((UInt)function10.invoke(Character.valueOf(charSequence0.charAt(v)))).eoo());
        }
        return v1;
    }

    private static final long Kk(CharSequence charSequence0, Function1 function10) {
        long v = 0L;
        for(int v1 = 0; v1 < charSequence0.length(); ++v1) {
            v += ((Number)function10.invoke(Character.valueOf(charSequence0.charAt(v1)))).longValue();
        }
        return v;
    }

    private static final int Kkk(CharSequence charSequence0, Function1 function10) {
        int v1 = 0;
        for(int v = 0; v < charSequence0.length(); ++v) {
            v1 += ((Number)function10.invoke(Character.valueOf(charSequence0.charAt(v)))).intValue();
        }
        return v1;
    }

    private static final double Kkkk(CharSequence charSequence0, Function1 function10) {
    }

    public static final double Kkkkk(CharSequence charSequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$sumByDouble");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "selector");
        double f = 0.0;
        for(int v = 0; v < charSequence0.length(); ++v) {
            f += ((Number)function10.invoke(Character.valueOf(charSequence0.charAt(v)))).doubleValue();
        }
        return f;
    }

    public static final int Kkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    public static final CharSequence Kkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    public static final boolean Kkkkkkkk(CharSequence charSequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$none");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        for(int v = 0; v < charSequence0.length(); ++v) {
            if(((Boolean)function10.invoke(Character.valueOf(charSequence0.charAt(v)))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    private static final Comparable Kkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    private static final Float Kkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    private static final Double Kkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    private static final Comparable Kkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    private static final float Kkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    private static final double Kkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
        if(charSequence0.length() != 0) {
            double f = ((Number)function10.invoke(Character.valueOf(charSequence0.charAt(0)))).doubleValue();
            int v1 = StringsKt.Illlllll(charSequence0);
            if(1 <= v1) {
                for(int v = 1; true; ++v) {
                    f = Math.min(f, ((Number)function10.invoke(Character.valueOf(charSequence0.charAt(v)))).doubleValue());
                    if(v == v1) {
                        return f;
                    }
                }
            }
            return f;
        }
        throw new NoSuchElementException();
    }

    public static final Character Kkkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    @Deprecated(message = "Use minByOrNull instead.", replaceWith = @ReplaceWith(expression = "minByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    public static final Character Kkkkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$minBy");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "selector");
        if(charSequence0.length() == 0) {
            return null;
        }
        int v1 = charSequence0.charAt(0);
        int v2 = StringsKt.Illlllll(charSequence0);
        if(v2 == 0) {
            return Character.valueOf(((char)v1));
        }
        Comparable comparable0 = (Comparable)function10.invoke(Character.valueOf(((char)v1)));
        if(1 <= v2) {
            for(int v = 1; true; ++v) {
                int v3 = charSequence0.charAt(v);
                Comparable comparable1 = (Comparable)function10.invoke(Character.valueOf(((char)v3)));
                if(comparable0.compareTo(comparable1) > 0) {
                    v1 = v3;
                    comparable0 = comparable1;
                }
                if(v == v2) {
                    break;
                }
            }
        }
        return Character.valueOf(((char)v1));
    }

    private static final Comparable Kkkkkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    private static final Float Kkkkkkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
        if(charSequence0.length() == 0) {
            return null;
        }
        float f = ((Number)function10.invoke(Character.valueOf(charSequence0.charAt(0)))).floatValue();
        int v1 = StringsKt.Illlllll(charSequence0);
        if(1 <= v1) {
            for(int v = 1; true; ++v) {
                f = Math.max(f, ((Number)function10.invoke(Character.valueOf(charSequence0.charAt(v)))).floatValue());
                if(v == v1) {
                    return f;
                }
            }
        }
        return f;
    }

    private static final Double Kkkkkkkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    private static final Comparable Kkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    private static final float Kkkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    private static final double Kkkkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    public static final Character Kkkkkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    public static final Character Kkkkkkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    public static final void Kkkkkkkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    public static final int Kkkkkkkkkkkkkkkkkkkkkkkkkk(CharSequence charSequence0, Function1 function10) {
    }

    public static final List O0(CharSequence charSequence0) {
    }

    public static final boolean O00(CharSequence charSequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$none");
        return charSequence0.length() == 0;
    }

    public static final Character O000(CharSequence charSequence0) {
    }

    public static final Character O0000(CharSequence charSequence0) {
    }

    public static final Character O00000(CharSequence charSequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$maxOrNull");
        if(charSequence0.length() == 0) {
            return null;
        }
        int v1 = charSequence0.charAt(0);
        int v2 = StringsKt.Illlllll(charSequence0);
        if(1 <= v2) {
            for(int v = 1; true; ++v) {
                int v3 = charSequence0.charAt(v);
                if(Intrinsics.compare(v1, v3) < 0) {
                    v1 = v3;
                }
                if(v == v2) {
                    break;
                }
            }
        }
        return Character.valueOf(((char)v1));
    }

    @Deprecated(message = "Use maxOrNull instead.", replaceWith = @ReplaceWith(expression = "maxOrNull()", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    public static final Character O000000(CharSequence charSequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$max");
        return StringsKt.O00000(charSequence0);
    }

    private static final int O0000000(CharSequence charSequence0) {
    }

    public static final String O0000000(String s, int v) {
    }

    public static final String O00000000(String s, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$take");
        if(v >= 0) {
            String s1 = s.substring(0, RangesKt.eB(v, s.length()));
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s1, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return s1;
        }
        throw new IllegalArgumentException(("Requested character count " + v + " is less than zero.").toString());
    }

    public static final boolean O00000000(CharSequence charSequence0) {
    }

    public static final Iterable O000000000(CharSequence charSequence0) {
    }

    public static final String O000000000(String s, int v) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$dropLast");
        if(v >= 0) {
            return StringsKt.O00000000(s, RangesKt.eA(s.length() - v, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + v + " is less than zero.").toString());
    }

    public static final String O0000000000(String s, int v) {
    }

    public static final Set O0000000000(CharSequence charSequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$toSet");
        switch(charSequence0.length()) {
            case 0: {
                return SetsKt.emptySet();
            }
            case 1: {
                return SetsKt.gy(Character.valueOf(charSequence0.charAt(0)));
            }
            default: {
                return (Set)StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, new LinkedHashSet(MapsKt.XX(RangesKt.eB(charSequence0.length(), 0x80))));
            }
        }
    }

    public static final Sequence OO00000000(CharSequence charSequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$asSequence");
        return ((charSequence0 instanceof String)) && charSequence0.length() == 0 ? SequencesKt.etj() : new StringsKt___StringsKt.asSequence..inlined.Sequence.1(charSequence0);
    }

    public static final Iterable OO000000000(CharSequence charSequence0) {
    }

    public static final boolean Www(CharSequence charSequence0, Function1 function10) {
    }

    public static final boolean Wwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final List Wwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final List Wwwwww(CharSequence charSequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$map");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "transform");
        Collection collection0 = new ArrayList(charSequence0.length());
        for(int v = 0; v < charSequence0.length(); ++v) {
            collection0.add(function10.invoke(Character.valueOf(charSequence0.charAt(v))));
        }
        return (List)collection0;
    }

    public static final Grouping Wwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final Map Wwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final List Wwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final Map Wwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final Map Wwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final CharSequence Wwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final CharSequence Wwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$takeLastWhile");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        for(int v = StringsKt.Illlllll(charSequence0); v >= 0; --v) {
            if(!((Boolean)function10.invoke(Character.valueOf(charSequence0.charAt(v)))).booleanValue()) {
                return charSequence0.subSequence(v + 1, charSequence0.length());
            }
        }
        return charSequence0.subSequence(0, charSequence0.length());
    }

    public static final CharSequence Wwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$filterNot");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        Appendable appendable0 = new StringBuilder();
        for(int v = 0; v < charSequence0.length(); ++v) {
            int v1 = charSequence0.charAt(v);
            if(!((Boolean)function10.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                appendable0.append(((char)v1));
            }
        }
        return (CharSequence)appendable0;
    }

    public static final CharSequence Wwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final Character Wwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final char Wwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$single");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        int v = 0;
        Character character0 = (Character)0;
        int v1 = 0;
        while(v < charSequence0.length()) {
            int v2 = charSequence0.charAt(v);
            if(((Boolean)function10.invoke(Character.valueOf(((char)v2)))).booleanValue()) {
                if(v1 == 0) {
                    character0 = Character.valueOf(((char)v2));
                    v1 = 1;
                    goto label_13;
                }
                throw new IllegalArgumentException("Char sequence contains more than one matching element.");
            }
        label_13:
            ++v;
        }
        if(v1 != 0) {
            if(character0 != null) {
                return character0.charValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Char");
        }
        throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
    }

    public static final Character Wwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v) {
    }

    public static final char Wwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
    }

    public static final Pair Wwwwwwwwwwwwwwwwwwwwwww(String s, Function1 function10) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwww(String s, Function1 function10) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v) {
    }

    public static final Character Wwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final Character Wwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwww(String s, Function1 function10) {
    }

    public static final char Wwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$first");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        for(int v = 0; v < charSequence0.length(); ++v) {
            char c = charSequence0.charAt(v);
            if(((Boolean)function10.invoke(Character.valueOf(c))).booleanValue()) {
                return c;
            }
        }
        throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
    }

    public static final char Wwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$filterNot");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        Appendable appendable0 = new StringBuilder();
        for(int v = 0; v < s.length(); ++v) {
            int v1 = s.charAt(v);
            if(!((Boolean)function10.invoke(Character.valueOf(((char)v1)))).booleanValue()) {
                appendable0.append(((char)v1));
            }
        }
        String s1 = ((StringBuilder)appendable0).toString();
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s1, "filterNotTo(StringBuilder(), predicate).toString()");
        return s1;
    }

    public static final Character Wwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v) {
    }

    private static final Character Wwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
        int v1;
        int v = charSequence0.length();
        do {
            --v;
            if(v < 0) {
                return null;
            }
            v1 = charSequence0.charAt(v);
        }
        while(!((Boolean)function10.invoke(Character.valueOf(((char)v1)))).booleanValue());
        return Character.valueOf(((char)v1));
    }

    public static final Character Wwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Function1 function10) {
    }

    public static final char Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$reduce");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "operation");
        if(charSequence0.length() != 0) {
            char c = charSequence0.charAt(0);
            int v1 = StringsKt.Illlllll(charSequence0);
            if(1 <= v1) {
                for(int v = 1; true; ++v) {
                    c = ((Character)function20.invoke(Character.valueOf(c), Character.valueOf(charSequence0.charAt(v)))).charValue();
                    if(v == v1) {
                        return c;
                    }
                }
            }
            return c;
        }
        throw new UnsupportedOperationException("Empty char sequence can\'t be reduced.");
    }

    private static final Character Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v) {
    }

    private static final Character Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Function1 function10) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$onEachIndexed");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "action");
        int v1 = 0;
        for(int v = 0; v < charSequence0.length(); ++v) {
            Integer integer0 = v1;
            ++v1;
            function20.invoke(integer0, Character.valueOf(charSequence0.charAt(v)));
        }
        return charSequence0;
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "$this$dropLastWhile");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "predicate");
        for(int v = StringsKt.Illlllll(s); v >= 0; --v) {
            if(!((Boolean)function10.invoke(Character.valueOf(s.charAt(v)))).booleanValue()) {
                String s1 = s.substring(0, v + 1);
                Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s1, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return s1;
            }
        }
        return "";
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function3 function30) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function3 function30) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, IntRange intRange0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$slice");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(intRange0, "indices");
        return intRange0.isEmpty() ? "" : StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, intRange0);
    }

    public static final Character Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Comparator comparator0) {
    }

    public static final Character Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function3 function30) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Comparator comparator0, Function1 function10) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, IntRange intRange0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Object object0, Function2 function20) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Object object0, Function3 function30) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Map map0, Function1 function10) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, Function1 function10) {
    }

    public static final char Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function3 function30) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$reduceRightIndexed");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function30, "operation");
        int v = StringsKt.Illlllll(charSequence0);
        if(v >= 0) {
            int v1 = v - 1;
            char c = charSequence0.charAt(v);
            while(v1 >= 0) {
                c = ((Character)function30.invoke(Integer.valueOf(v1), Character.valueOf(charSequence0.charAt(v1)), Character.valueOf(c))).charValue();
                --v1;
            }
            return c;
        }
        throw new UnsupportedOperationException("Empty char sequence can\'t be reduced.");
    }

    public static final Character Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Comparator comparator0) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Comparator comparator0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$mapIndexedTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "transform");
        int v1 = 0;
        for(int v = 0; v < charSequence0.length(); ++v) {
            Integer integer0 = v1;
            ++v1;
            collection0.add(function20.invoke(integer0, Character.valueOf(charSequence0.charAt(v))));
        }
        return collection0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$chunked");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "transform");
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, v, v, true, function10);
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Object object0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$runningFold");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "operation");
        if(charSequence0.length() == 0) {
            return CollectionsKt.listOf(object0);
        }
        ArrayList arrayList0 = new ArrayList(charSequence0.length() + 1);
        arrayList0.add(object0);
        for(int v = 0; v < charSequence0.length(); ++v) {
            object0 = function20.invoke(object0, Character.valueOf(charSequence0.charAt(v)));
            arrayList0.add(object0);
        }
        return arrayList0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Object object0, Function3 function30) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Map map0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$associateWithTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "valueSelector");
        for(int v = 0; v < charSequence0.length(); ++v) {
            int v1 = charSequence0.charAt(v);
            map0.put(Character.valueOf(((char)v1)), function10.invoke(Character.valueOf(((char)v1))));
        }
        return map0;
    }

    private static final char Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, Function1 function10) {
    }

    public static final Appendable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Appendable appendable0, Function1 function10) {
    }

    public static final Character Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Comparator comparator0) {
    }

    public static final Character Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function3 function30) {
    }

    public static final Character Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Random random0) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Object object0, Function2 function20) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Object object0, Function3 function30) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Comparator comparator0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, Function1 function10) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, Function2 function20) {
    }

    private static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Map map0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$associateTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "transform");
        for(int v = 0; v < charSequence0.length(); ++v) {
            Pair pair0 = (Pair)function10.invoke(Character.valueOf(charSequence0.charAt(v)));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Map map0, Function1 function10, Function1 function11) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10, Function1 function11) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$groupBy");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "keySelector");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function11, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(int v = 0; v < charSequence0.length(); ++v) {
            int v1 = charSequence0.charAt(v);
            Object object0 = function10.invoke(Character.valueOf(((char)v1)));
            Object object1 = map0.get(object0);
            if(object1 == null) {
                object1 = new ArrayList();
                map0.put(object0, object1);
            }
            ((List)object1).add(function11.invoke(Character.valueOf(((char)v1))));
        }
        return map0;
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1, boolean z) {
    }

    public static Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1, boolean z, int v2, Object object0) {
    }

    public static final Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1, boolean z, Function1 function10) {
    }

    public static Sequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1, boolean z, Function1 function10, int v2, Object object0) {
    }

    private static final char Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, Function1 function10) {
    }

    public static final char Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function3 function30) {
    }

    public static final char Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Random random0) {
    }

    public static final Appendable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Appendable appendable0, Function1 function10) {
    }

    public static final Appendable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Appendable appendable0, Function2 function20) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Iterable iterable0) {
    }

    public static final CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function2 function20) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$filterIndexed");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function20, "predicate");
        Appendable appendable0 = new StringBuilder();
        int v = 0;
        for(int v1 = 0; v < charSequence0.length(); ++v1) {
            int v2 = charSequence0.charAt(v);
            if(((Boolean)function20.invoke(Integer.valueOf(v1), Character.valueOf(((char)v2)))).booleanValue()) {
                appendable0.append(((char)v2));
            }
            ++v;
        }
        return (CharSequence)appendable0;
    }

    @Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @ReplaceWith(expression = "maxWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.4")
    public static final Character Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Comparator comparator0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$maxWith");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(comparator0, "comparator");
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, comparator0);
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Object object0, Function2 function20) {
    }

    public static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Object object0, Function3 function30) {
    }

    private static final Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Comparator comparator0, Function1 function10) {
    }

    private static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Iterable iterable0) {
    }

    public static final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Function2 function20) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0) {
    }

    public static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$flatMapTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(collection0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "transform");
        for(int v = 0; v < charSequence0.length(); ++v) {
            CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, ((Iterable)function10.invoke(Character.valueOf(charSequence0.charAt(v)))));
        }
        return collection0;
    }

    private static final Collection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Collection collection0, Function2 function20) {
        int v1 = 0;
        for(int v = 0; v < charSequence0.length(); ++v) {
            Integer integer0 = v1;
            ++v1;
            CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(collection0, ((Iterable)function20.invoke(integer0, Character.valueOf(charSequence0.charAt(v)))));
        }
        return collection0;
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1, boolean z) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$windowed");
        return StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, v, v1, z, StringsKt___StringsKt.windowed.1.nCE);
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1, boolean z, int v2, Object object0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1, boolean z, Function1 function10) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1, boolean z, Function1 function10, int v2, Object object0) {
    }

    public static final List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1, Function2 function20) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Map map0, Function1 function10) {
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Map map0, Function1 function10, Function1 function11) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "$this$associateByTo");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(map0, "destination");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function10, "keySelector");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(function11, "valueTransform");
        for(int v = 0; v < charSequence0.length(); ++v) {
            int v1 = charSequence0.charAt(v);
            map0.put(function10.invoke(Character.valueOf(((char)v1))), function11.invoke(Character.valueOf(((char)v1))));
        }
        return map0;
    }

    public static final Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Function1 function10, Function1 function11) {
    }
}

