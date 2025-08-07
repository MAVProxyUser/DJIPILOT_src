package dji.ui.utils;

import android.content.Context;
import dji.common.camera.LengthUnit;
import java.util.Locale;

public class DJIUnitUtil {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UnitType extends Enum {
        public static final enum UnitType IMPERIAL;
        public static final enum UnitType METRIC;
        private int intValue;
        private static final UnitType[] mSM;
        private String stringValue;

        static {
        }

        private UnitType(String s, int v, String s1, int v1) {
        }

        @Override
        public String toString() {
        }

        public static UnitType valueOf(String s) {
            return (UnitType)Enum.valueOf(UnitType.class, s);
        }

        public static UnitType[] values() {
        }
    }

    public static final float gFd;
    public static final float gFe;
    public static final float gFg;
    public static final float gFh;
    public static final String mSJ;

    public static int Illllllllllll(Context context0, int v) {
    }

    public static int Vq(int v) {
    }

    public static String Wwwwwwwwwwwwwwwwww(float f, int v) {
        return dji.ui.utils.DJIUnitUtil.1.mSL[LengthUnit.find(v).ordinal()] == 1 ? String.format(Locale.US, "%.3f%s", ((float)(f * 3.2808f)), "ft") : String.format(Locale.US, "%.3f%s", f, "m");
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, int v) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, UnitType dJIUnitUtil$UnitType0) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, UnitType dJIUnitUtil$UnitType0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnitType dJIUnitUtil$UnitType0) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, UnitType dJIUnitUtil$UnitType0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnitType dJIUnitUtil$UnitType0) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, UnitType dJIUnitUtil$UnitType0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnitType dJIUnitUtil$UnitType0) {
    }

    public static final float Y(float f) {
    }

    public static final float Z(float f) {
    }

    public static final float aa(float f) {
    }

    public static final float ab(float f) {
    }

    public static float ac(float f) {
    }

    public static float ad(float f) {
    }

    public static float ae(float f) {
        return f * 2.2369f;
    }

    public static float af(float f) {
        return f / 2.2369f;
    }

    public static final float dG(float f) {
    }

    public static final float dH(float f) {
    }

    class dji.ui.utils.DJIUnitUtil.1 {
        static final int[] mSK;
        static final int[] mSL;

        static {
        }
    }

}

