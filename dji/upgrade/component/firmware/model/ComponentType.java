package dji.upgrade.component.firmware.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ComponentType extends Enum {
    public static final enum ComponentType ADAPTERS;
    public static final enum ComponentType AIRCRAFT;
    public static final enum ComponentType BATTERY_BOX;
    public static final enum ComponentType CAMERA;
    public static final enum ComponentType DRTK;
    public static final enum ComponentType GIMBAL;
    public static final enum ComponentType REMOTE_CONTROLLER;
    public static final enum ComponentType UNKNOWN;
    private static final ComponentType[] ncF;

    static {
    }

    private ComponentType(String s, int v) {
    }

    public static ComponentType valueOf(String s) {
        return (ComponentType)Enum.valueOf(ComponentType.class, s);
    }

    public static ComponentType[] values() {
    }
}

