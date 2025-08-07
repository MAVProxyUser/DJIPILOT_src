package dji.dbox.upgrade.p4.statemachine;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UpgradeReDoEvent extends Enum {
    public static final enum UpgradeReDoEvent ReDo;
    public static final enum UpgradeReDoEvent RedoFromSetting;
    private static final UpgradeReDoEvent[] jat;

    static {
    }

    private UpgradeReDoEvent(String s, int v) {
    }

    public static UpgradeReDoEvent valueOf(String s) {
        return (UpgradeReDoEvent)Enum.valueOf(UpgradeReDoEvent.class, s);
    }

    public static UpgradeReDoEvent[] values() {
    }
}

