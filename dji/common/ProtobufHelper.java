package dji.common;

public class ProtobufHelper {
    public static String getString(Object object0) {
        return object0 == null || !(object0 instanceof String) ? "" : ((String)object0);
    }

    public static boolean toBool(Object object0) {
        return object0 == null || !(object0 instanceof Boolean) ? false : ((Boolean)object0).booleanValue();
    }

    public static boolean toBool(Object object0, boolean z) {
    }

    public static double toDouble(Object object0) {
    }

    public static float toFloat(Object object0) {
    }

    public static float toFloat(Object object0, float f) {
        return object0 == null || !(object0 instanceof Float) ? f : ((float)(((Float)object0)));
    }

    public static int toInt(Object object0) {
    }

    public static long toLong(Object object0) {
    }

    public static short toShort(Object object0) {
    }
}

