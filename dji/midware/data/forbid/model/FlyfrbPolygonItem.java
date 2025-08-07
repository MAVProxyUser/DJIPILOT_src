package dji.midware.data.forbid.model;

import dji.flysafe.LimitAreaShape;
import java.util.List;

public class FlyfrbPolygonItem {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SubAreaShape extends Enum {
        private static final SubAreaShape[] $VALUES;
        public static final enum SubAreaShape CIRCLE;
        public static final enum SubAreaShape OTHER;
        public static final enum SubAreaShape SUB_POLYGON;
        private int data;

        static {
        }

        private SubAreaShape(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static SubAreaShape find(int v) {
        }

        public static SubAreaShape findByProtobufType(LimitAreaShape limitAreaShape0) {
        }

        public int value() {
        }

        public static SubAreaShape valueOf(String s) {
        }

        public static SubAreaShape[] values() {
        }
    }

    public int height;
    public int length;
    public List mConvertedPoints;
    public int point_num;
    public int radius;
    public int sub_area_id;
    public SubAreaShape type;

    public List getConvertedPoints() {
    }
}

