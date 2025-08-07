package dji.flysafe;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AppUnlockSpaceDataStatus extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum AppUnlockSpaceDataStatus Expired;
    public static final enum AppUnlockSpaceDataStatus Inactivate;
    public static final enum AppUnlockSpaceDataStatus Valid;
    private static final AppUnlockSpaceDataStatus[] jcB;
    private final int value;

    static {
    }

    private AppUnlockSpaceDataStatus(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static AppUnlockSpaceDataStatus fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static AppUnlockSpaceDataStatus valueOf(String s) {
    }

    public static AppUnlockSpaceDataStatus[] values() {
    }
}

