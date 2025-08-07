package dji.waypointv2.common.waypointv1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FinishedAction extends Enum implements WireEnum {
    public static final ProtoAdapter ADAPTER;
    public static final enum FinishedAction AutoLand;
    public static final enum FinishedAction ContinueUntilStop;
    public static final enum FinishedAction GoFirstWaypoint;
    public static final enum FinishedAction GoHome;
    public static final enum FinishedAction NoAction;
    private static final FinishedAction[] nhe;
    private final int value;

    static {
        FinishedAction.NoAction = new FinishedAction("NoAction", 0, 0);
        FinishedAction.GoHome = new FinishedAction("GoHome", 1, 1);
        FinishedAction.AutoLand = new FinishedAction("AutoLand", 2, 2);
        FinishedAction.GoFirstWaypoint = new FinishedAction("GoFirstWaypoint", 3, 3);
        FinishedAction.ContinueUntilStop = new FinishedAction("ContinueUntilStop", 4, 4);
        FinishedAction.nhe = new FinishedAction[]{FinishedAction.NoAction, FinishedAction.GoHome, FinishedAction.AutoLand, FinishedAction.GoFirstWaypoint, FinishedAction.ContinueUntilStop};
        FinishedAction.ADAPTER = ProtoAdapter.Kkkkkkkkkkk(FinishedAction.class);
    }

    private FinishedAction(String s, int v, int v1) {
    }

    public static FinishedAction fromValue(int v) {
    }

    @Override  // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static FinishedAction valueOf(String s) {
        return (FinishedAction)Enum.valueOf(FinishedAction.class, s);
    }

    public static FinishedAction[] values() {
    }
}

