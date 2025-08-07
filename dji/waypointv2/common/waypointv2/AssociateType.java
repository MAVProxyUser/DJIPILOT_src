package dji.waypointv2.common.waypointv2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AssociateType extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum AssociateType AssociateTypeUnknown;
    public static final enum AssociateType ExecuteAfterAssoiate;
    public static final enum AssociateType ExecuteSynchronousAssoiate;
    private static final AssociateType[] nhr;
    private final int value;

    static {
    }

    private AssociateType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static AssociateType fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
    }

    public static AssociateType valueOf(String s) {
    }

    public static AssociateType[] values() {
        return (AssociateType[])AssociateType.nhr.clone();
    }
}

