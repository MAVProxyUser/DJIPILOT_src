package dji.midware.data.forbid.model;

import dji.midware.data.forbid.DJISetFlyForbidAreaModel;
import java.util.List;

public class FlyForbidElement implements IFlyfrbAreaTable, IFlyfrbBaseDb {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AreaShape extends Enum {
        private static final AreaShape[] $VALUES;
        public static final enum AreaShape CIRCLE;
        public static final enum AreaShape MULTI_POLYGON;
        public static final enum AreaShape OTHER;
        public static final enum AreaShape SINGLE_POLYGON;
        private int data;

        static {
        }

        private AreaShape(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static AreaShape find(int v) {
            AreaShape flyForbidElement$AreaShape0 = AreaShape.OTHER;
            for(int v1 = 0; v1 < AreaShape.values().length; ++v1) {
                if(AreaShape.values()[v1]._equals(v)) {
                    return AreaShape.values()[v1];
                }
            }
            return flyForbidElement$AreaShape0;
        }

        public int value() {
        }

        public static AreaShape valueOf(String s) {
        }

        public static AreaShape[] values() {
        }
    }

    public int area_id;
    public long begin_at;
    public String city;
    public int country;
    public int disable;
    public long end_at;
    public int id;
    public boolean is_unlock;
    public double lat;
    public int level;
    public double lng;
    public String name;
    public String points;
    public int radius;
    public int shape;
    public int type;
    public long updated_at;
    public int warning;

    public FlyForbidElement copyOf() {
    }

    public DJISetFlyForbidAreaModel copyToSentModel() {
    }

    public List getFlyfrbPolygonItems() {
    }

    @Override  // dji.midware.data.forbid.model.IFlyfrbAreaTable
    public double getLat() {
    }

    @Override  // dji.midware.data.forbid.model.IFlyfrbAreaTable
    public double getLng() {
    }

    public int getSearchRadius() {
    }

    @Override  // dji.midware.data.forbid.model.IFlyfrbBaseDb
    public void handleNullField() {
    }
}

