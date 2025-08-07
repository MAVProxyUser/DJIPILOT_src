package kotlin.text;

import java.io.Serializable;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

public final class Regex implements Serializable {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final Regex DA(String s) {
        }

        public final String DB(String s) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "literal");
            String s1 = Matcher.quoteReplacement(s);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s1, "Matcher.quoteReplacement(literal)");
            return s1;
        }

        public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Companion regex$Companion0, int v) {
        }

        private final int Zb(int v) {
            return (v & 2) == 0 ? v : v | 0x40;
        }

        public final String escape(String s) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "literal");
            String s1 = Pattern.quote(s);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s1, "Pattern.quote(literal)");
            return s1;
        }
    }

    static final class Serialized implements Serializable {
        public static final class kotlin.text.Regex.Serialized.Companion {
            private kotlin.text.Regex.Serialized.Companion() {
            }

            public kotlin.text.Regex.Serialized.Companion(DefaultConstructorMarker defaultConstructorMarker0) {
            }
        }

        private final int flags;
        public static final kotlin.text.Regex.Serialized.Companion nCt;
        private final String pattern;
        private static final long serialVersionUID;

        static {
        }

        public Serialized(String s, int v) {
        }

        public final int getFlags() {
        }

        public final String getPattern() {
        }

        private final Object readResolve() {
        }
    }

    public static final Companion Companion;
    private Set _options;
    private final Pattern nativePattern;

    static {
    }

    public Regex(String s) {
    }

    public Regex(String s, Set set0) {
    }

    public Regex(String s, RegexOption regexOption0) {
    }

    public Regex(Pattern pattern0) {
    }

    public final boolean containsMatchIn(CharSequence charSequence0) {
    }

    public final MatchResult find(CharSequence charSequence0, int v) {
    }

    public static MatchResult find$default(Regex regex0, CharSequence charSequence0, int v, int v1, Object object0) {
    }

    public final Sequence findAll(CharSequence charSequence0, int v) {
    }

    public static Sequence findAll$default(Regex regex0, CharSequence charSequence0, int v, int v1, Object object0) {
    }

    public final Set getOptions() {
    }

    public final String getPattern() {
    }

    public final MatchResult matchEntire(CharSequence charSequence0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charSequence0, "input");
        Matcher matcher0 = this.nativePattern.matcher(charSequence0);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(matcher0, "nativePattern.matcher(input)");
        return RegexKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(matcher0, charSequence0);
    }

    public final boolean matches(CharSequence charSequence0) {
    }

    public final String replace(CharSequence charSequence0, String s) {
    }

    public final String replace(CharSequence charSequence0, Function1 function10) {
    }

    public final String replaceFirst(CharSequence charSequence0, String s) {
    }

    public final List split(CharSequence charSequence0, int v) {
    }

    public static List split$default(Regex regex0, CharSequence charSequence0, int v, int v1, Object object0) {
    }

    public final Pattern toPattern() {
    }

    @Override
    public String toString() {
    }

    private final Object writeReplace() {
    }
}

