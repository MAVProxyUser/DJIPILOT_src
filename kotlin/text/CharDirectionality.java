package kotlin.text;

import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CharDirectionality extends Enum {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final CharDirectionality YU(int v) {
        }

        private final Map etl() {
        }
    }

    public static final enum CharDirectionality ARABIC_NUMBER;
    public static final enum CharDirectionality BOUNDARY_NEUTRAL;
    public static final enum CharDirectionality COMMON_NUMBER_SEPARATOR;
    public static final Companion Companion;
    public static final enum CharDirectionality EUROPEAN_NUMBER;
    public static final enum CharDirectionality EUROPEAN_NUMBER_SEPARATOR;
    public static final enum CharDirectionality EUROPEAN_NUMBER_TERMINATOR;
    public static final enum CharDirectionality LEFT_TO_RIGHT;
    public static final enum CharDirectionality LEFT_TO_RIGHT_EMBEDDING;
    public static final enum CharDirectionality LEFT_TO_RIGHT_OVERRIDE;
    public static final enum CharDirectionality NONSPACING_MARK;
    public static final enum CharDirectionality OTHER_NEUTRALS;
    public static final enum CharDirectionality PARAGRAPH_SEPARATOR;
    public static final enum CharDirectionality POP_DIRECTIONAL_FORMAT;
    public static final enum CharDirectionality RIGHT_TO_LEFT;
    public static final enum CharDirectionality RIGHT_TO_LEFT_ARABIC;
    public static final enum CharDirectionality RIGHT_TO_LEFT_EMBEDDING;
    public static final enum CharDirectionality RIGHT_TO_LEFT_OVERRIDE;
    public static final enum CharDirectionality SEGMENT_SEPARATOR;
    public static final enum CharDirectionality UNDEFINED;
    public static final enum CharDirectionality WHITESPACE;
    private static final CharDirectionality[] nCb;
    private static final Lazy nCc;
    private final int value;

    static {
    }

    private CharDirectionality(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static final Lazy access$getDirectionalityMap$cp() {
        return CharDirectionality.nCc;
    }

    public final int getValue() {
    }

    public static CharDirectionality valueOf(String s) {
    }

    public static CharDirectionality[] values() {
    }
}

