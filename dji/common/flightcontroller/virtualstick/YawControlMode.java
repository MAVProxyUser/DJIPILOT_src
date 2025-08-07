package dji.common.flightcontroller.virtualstick;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class YawControlMode extends Enum {
    private static final YawControlMode[] $VALUES;
    public static final enum YawControlMode ANGLE;
    public static final enum YawControlMode ANGULAR_VELOCITY;
    private int data;

    static {
    }

    private YawControlMode(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static YawControlMode find(int v) {
    }

    public int value() {
    }

    public static YawControlMode valueOf(String s) {
        return (YawControlMode)Enum.valueOf(YawControlMode.class, s);
    }

    public static YawControlMode[] values() {
    }
}

