package dji.common.camera;

public class CustomExpandNameSettings {
    public static class Builder {
        private String customContent;
        private EnCodingType enCodingType;
        private RelativePosition relativePosition;

        public Builder() {
            this.relativePosition = RelativePosition.POSITION_END;
            this.enCodingType = EnCodingType.UTF8;
        }

        static EnCodingType access$000(Builder customExpandNameSettings$Builder0) {
            return customExpandNameSettings$Builder0.enCodingType;
        }

        static RelativePosition access$100(Builder customExpandNameSettings$Builder0) {
        }

        static String access$200(Builder customExpandNameSettings$Builder0) {
        }

        public CustomExpandNameSettings build() {
        }

        public Builder setCustomContent(String s) {
            this.customContent = s;
            return this;
        }

        public Builder setEnCodingType(EnCodingType customExpandNameSettings$EnCodingType0) {
        }

        public Builder setRelativePosition(RelativePosition customExpandNameSettings$RelativePosition0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EnCodingType extends Enum {
        private static final EnCodingType[] $VALUES;
        public static final enum EnCodingType UNKNOWN;
        public static final enum EnCodingType UTF8;
        private int value;

        static {
            EnCodingType.UTF8 = new EnCodingType("UTF8", 0, 0);
            EnCodingType.UNKNOWN = new EnCodingType("UNKNOWN", 1, 0xFF);
            EnCodingType.$VALUES = new EnCodingType[]{EnCodingType.UTF8, EnCodingType.UNKNOWN};
        }

        private EnCodingType(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static EnCodingType find(int v) {
        }

        public int value() {
            return this.value;
        }

        public static EnCodingType valueOf(String s) {
        }

        public static EnCodingType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RelativePosition extends Enum {
        private static final RelativePosition[] $VALUES;
        public static final enum RelativePosition POSITION_END;
        public static final enum RelativePosition UNKNOWN;
        private int value;

        static {
        }

        private RelativePosition(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static RelativePosition find(int v) {
            RelativePosition customExpandNameSettings$RelativePosition0 = RelativePosition.UNKNOWN;
            for(int v1 = 0; v1 < RelativePosition.values().length; ++v1) {
                if(RelativePosition.values()[v1]._equals(v)) {
                    return RelativePosition.values()[v1];
                }
            }
            return customExpandNameSettings$RelativePosition0;
        }

        public int value() {
        }

        public static RelativePosition valueOf(String s) {
            return (RelativePosition)Enum.valueOf(RelativePosition.class, s);
        }

        public static RelativePosition[] values() {
        }
    }

    private final String customContent;
    private final EnCodingType enCodingType;
    private final RelativePosition relativePosition;

    public CustomExpandNameSettings(Builder customExpandNameSettings$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getCustomContent() {
        return this.customContent;
    }

    public EnCodingType getEnCodingType() {
        return this.enCodingType;
    }

    public RelativePosition getRelativePosition() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

