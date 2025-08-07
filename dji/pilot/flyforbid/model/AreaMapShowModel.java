package dji.pilot.flyforbid.model;

import java.io.Serializable;
import java.util.List;

public class AreaMapShowModel implements Serializable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AreaType extends Enum {
        public static final enum AreaType CIRCLE;
        public static final enum AreaType POLYGON;
        private static final AreaType[] lxB;

        static {
            AreaType.CIRCLE = new AreaType("CIRCLE", 0);
            AreaType.POLYGON = new AreaType("POLYGON", 1);
            AreaType.lxB = new AreaType[]{AreaType.CIRCLE, AreaType.POLYGON};
        }

        private AreaType(String s, int v) {
            super(s, v);
        }

        public static AreaType valueOf(String s) {
        }

        public static AreaType[] values() {
        }
    }

    public static final String KEY_AREA_MAP_MODEL;
    public int mActivityOrient;
    public int mAreaRadius;
    public AreaType mAreaType;
    public List mLatitudes;
    public List mLongitudes;
    private static final long serialVersionUID;

}

