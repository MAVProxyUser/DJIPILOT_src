package kotlin.text;

import kotlin.jvm.internal.DefaultConstructorMarker;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RegexOption extends Enum implements FlagEnum {
    public static final enum RegexOption CANON_EQ;
    public static final enum RegexOption COMMENTS;
    public static final enum RegexOption DOT_MATCHES_ALL;
    public static final enum RegexOption IGNORE_CASE;
    public static final enum RegexOption LITERAL;
    public static final enum RegexOption MULTILINE;
    public static final enum RegexOption UNIX_LINES;
    private final int mask;
    private static final RegexOption[] nCv;
    private final int value;

    static {
    }

    private RegexOption(String s, int v, int v1, int v2) {
        super(s, v);
        this.value = v1;
        this.mask = v2;
    }

    RegexOption(String s, int v, int v1, int v2, int v3, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    @Override  // kotlin.text.FlagEnum
    public int getMask() {
    }

    @Override  // kotlin.text.FlagEnum
    public int getValue() {
        return this.value;
    }

    public static RegexOption valueOf(String s) {
    }

    public static RegexOption[] values() {
        return (RegexOption[])RegexOption.nCv.clone();
    }
}

