package dji.internal.mobilenetwork;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MobileNetworkLinkType extends Enum {
    public static final enum MobileNetworkLinkType LINK_AUTO;
    public static final enum MobileNetworkLinkType LINK_LTE;
    public static final enum MobileNetworkLinkType LINK_SDR;
    private static final MobileNetworkLinkType[] jFc;

    static {
        MobileNetworkLinkType.LINK_LTE = new MobileNetworkLinkType("LINK_LTE", 0);
        MobileNetworkLinkType.LINK_SDR = new MobileNetworkLinkType("LINK_SDR", 1);
        MobileNetworkLinkType.LINK_AUTO = new MobileNetworkLinkType("LINK_AUTO", 2);
        MobileNetworkLinkType.jFc = new MobileNetworkLinkType[]{MobileNetworkLinkType.LINK_LTE, MobileNetworkLinkType.LINK_SDR, MobileNetworkLinkType.LINK_AUTO};
    }

    private MobileNetworkLinkType(String s, int v) {
    }

    public static MobileNetworkLinkType valueOf(String s) {
        return (MobileNetworkLinkType)Enum.valueOf(MobileNetworkLinkType.class, s);
    }

    public static MobileNetworkLinkType[] values() {
    }
}

