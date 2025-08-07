package dji.flysafe;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CDLWarningEventType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum CDLWarningEventType InAuthAreaWithLicense;
    public static final enum CDLWarningEventType InAuthAreaWithoutLicense;
    public static final enum CDLWarningEventType InLimitArea;
    public static final enum CDLWarningEventType InLimitHeightArea;
    private static final CDLWarningEventType[] jcC;
    private final int value;

    static {
    }

    private CDLWarningEventType(String s, int v, int v1) {
    }

    public static CDLWarningEventType fromValue(int v) {
        switch(v) {
            case 0: {
                return CDLWarningEventType.InLimitArea;
            }
            case 1: {
                return CDLWarningEventType.InLimitHeightArea;
            }
            case 2: {
                return CDLWarningEventType.InAuthAreaWithoutLicense;
            }
            case 3: {
                return CDLWarningEventType.InAuthAreaWithLicense;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static CDLWarningEventType valueOf(String s) {
        return (CDLWarningEventType)Enum.valueOf(CDLWarningEventType.class, s);
    }

    public static CDLWarningEventType[] values() {
    }
}

