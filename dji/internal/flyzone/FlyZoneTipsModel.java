package dji.internal.flyzone;

import java.util.List;

public class FlyZoneTipsModel {
    public interface Callback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneTipsModel arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TipsType extends Enum {
        public static final enum TipsType COLLISION_WITH_AUTH_AREA_WITHOUT_LICENSE;
        public static final enum TipsType COLLISION_WITH_GO_HOME_MODE;
        public static final enum TipsType COLLISION_WITH_LIMIT_AREA;
        public static final enum TipsType COLLISION_WITH_LIMIT_HEIGHT_AREA;
        public static final enum TipsType COLLISION_WITH_SMART_MODE;
        public static final enum TipsType COLLISION_WITH_SPECIAL_UNLOCK_AREA;
        public static final enum TipsType OTHER;
        public static final enum TipsType TAKE_OFF_UNDER_LIMIT_HEIGHT_AREA;
        public static final enum TipsType TAKE_OFF_UNDER_WARNING_AREA;
        public static final enum TipsType TAKE_OFF_WITH_LIMIT_HEIGHT_WITHOUT_GPS;
        private static volatile TipsType[] jxH;
        private static final TipsType[] jxI;
        private final int value;

        static {
        }

        private TipsType(String s, int v, int v1) {
        }

        public static TipsType fromValue(int v) {
        }

        public static TipsType valueOf(String s) {
            return (TipsType)Enum.valueOf(TipsType.class, s);
        }

        public static TipsType[] values() {
        }
    }

    private int heightLimit;
    private List jxC;
    private TipsType jxG;

    public FlyZoneTipsModel(TipsType flyZoneTipsModel$TipsType0, List list0, int v) {
    }

    public TipsType cZM() {
    }

    public List getFlyZoneInformationList() {
    }

    public int getHeightLimit() {
    }
}

