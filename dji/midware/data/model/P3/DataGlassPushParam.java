package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGlassPushParam extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GlassType extends Enum {
        public static final enum GlassType OTHER;
        public static final enum GlassType Unknown;
        public static final enum GlassType ZV810;
        public static final enum GlassType ZV810Adv;
        public static final enum GlassType ZV820;
        private int data;
        private static volatile GlassType[] kxi;
        private static final GlassType[] kxj;
        public String names;

        static {
        }

        private GlassType(String s, int v, int v1, String s1) {
        }

        public boolean _equals(int v) {
        }

        public static GlassType find(int v) {
        }

        public int value() {
        }

        public static GlassType valueOf(String s) {
            return (GlassType)Enum.valueOf(GlassType.class, s);
        }

        public static GlassType[] values() {
            return (GlassType[])GlassType.kxj.clone();
        }
    }

    private static DataGlassPushParam kxh;

    static {
    }

    public GlassType cQZ() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGlassPushParam getInstance() {
    }
}

