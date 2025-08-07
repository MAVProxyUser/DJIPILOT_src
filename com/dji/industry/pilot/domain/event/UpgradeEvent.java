package com.dji.industry.pilot.domain.event;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class UpgradeEvent extends Enum {
    public static final enum UpgradeEvent CheckComplete;
    public static final enum UpgradeEvent CollectComplete;
    private static final UpgradeEvent[] dkb;

    static {
        UpgradeEvent.CheckComplete = new UpgradeEvent("CheckComplete", 0);
        UpgradeEvent.CollectComplete = new UpgradeEvent("CollectComplete", 1);
        UpgradeEvent.dkb = new UpgradeEvent[]{UpgradeEvent.CheckComplete, UpgradeEvent.CollectComplete};
    }

    private UpgradeEvent(String s, int v) {
    }

    public static UpgradeEvent valueOf(String s) {
    }

    public static UpgradeEvent[] values() {
        return (UpgradeEvent[])UpgradeEvent.dkb.clone();
    }
}

