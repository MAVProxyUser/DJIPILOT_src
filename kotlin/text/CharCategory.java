package kotlin.text;

import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CharCategory extends Enum {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final CharCategory YT(int v) {
            CharCategory charCategory0 = (CharCategory)this.etk().get(Integer.valueOf(v));
            if(charCategory0 != null) {
                return charCategory0;
            }
            throw new IllegalArgumentException("Category #" + v + " is not defined.");
        }

        private final Map etk() {
        }
    }

    public static final enum CharCategory COMBINING_SPACING_MARK;
    public static final enum CharCategory CONNECTOR_PUNCTUATION;
    public static final enum CharCategory CONTROL;
    public static final enum CharCategory CURRENCY_SYMBOL;
    public static final Companion Companion;
    public static final enum CharCategory DASH_PUNCTUATION;
    public static final enum CharCategory DECIMAL_DIGIT_NUMBER;
    public static final enum CharCategory ENCLOSING_MARK;
    public static final enum CharCategory END_PUNCTUATION;
    public static final enum CharCategory FINAL_QUOTE_PUNCTUATION;
    public static final enum CharCategory FORMAT;
    public static final enum CharCategory INITIAL_QUOTE_PUNCTUATION;
    public static final enum CharCategory LETTER_NUMBER;
    public static final enum CharCategory LINE_SEPARATOR;
    public static final enum CharCategory LOWERCASE_LETTER;
    public static final enum CharCategory MATH_SYMBOL;
    public static final enum CharCategory MODIFIER_LETTER;
    public static final enum CharCategory MODIFIER_SYMBOL;
    public static final enum CharCategory NON_SPACING_MARK;
    public static final enum CharCategory OTHER_LETTER;
    public static final enum CharCategory OTHER_NUMBER;
    public static final enum CharCategory OTHER_PUNCTUATION;
    public static final enum CharCategory OTHER_SYMBOL;
    public static final enum CharCategory PARAGRAPH_SEPARATOR;
    public static final enum CharCategory PRIVATE_USE;
    public static final enum CharCategory SPACE_SEPARATOR;
    public static final enum CharCategory START_PUNCTUATION;
    public static final enum CharCategory SURROGATE;
    public static final enum CharCategory TITLECASE_LETTER;
    public static final enum CharCategory UNASSIGNED;
    public static final enum CharCategory UPPERCASE_LETTER;
    private final String code;
    private static final CharCategory[] nBY;
    private static final Lazy nBZ;
    private final int value;

    static {
    }

    private CharCategory(String s, int v, int v1, String s1) {
    }

    public static final Lazy access$getCategoryMap$cp() {
    }

    public final boolean contains(char c) {
    }

    public final String getCode() {
        return this.code;
    }

    public final int getValue() {
    }

    public static CharCategory valueOf(String s) {
    }

    public static CharCategory[] values() {
    }
}

