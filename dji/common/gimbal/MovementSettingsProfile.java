package dji.common.gimbal;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MovementSettingsProfile extends Enum {
    private static final MovementSettingsProfile[] $VALUES;
    public static final enum MovementSettingsProfile CUSTOM_1;
    public static final enum MovementSettingsProfile CUSTOM_2;
    public static final enum MovementSettingsProfile FAST;
    public static final enum MovementSettingsProfile MEDIUM;
    public static final enum MovementSettingsProfile SLOW;
    public static final enum MovementSettingsProfile UNKNOWN;
    private int value;

    static {
    }

    private MovementSettingsProfile(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public boolean _equals(int v) {
    }

    public static MovementSettingsProfile find(int v) {
    }

    public int value() {
    }

    public static MovementSettingsProfile valueOf(String s) {
        return (MovementSettingsProfile)Enum.valueOf(MovementSettingsProfile.class, s);
    }

    public static MovementSettingsProfile[] values() {
    }
}

