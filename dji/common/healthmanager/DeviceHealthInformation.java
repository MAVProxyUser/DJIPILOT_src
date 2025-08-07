package dji.common.healthmanager;

public class DeviceHealthInformation {
    public static final class Builder {
        private long alarmID;
        private int componentId;
        private WarningLevel faultLevel;
        private int sensorIndex;

        static long access$000(Builder deviceHealthInformation$Builder0) {
        }

        static int access$100(Builder deviceHealthInformation$Builder0) {
        }

        static int access$200(Builder deviceHealthInformation$Builder0) {
        }

        static WarningLevel access$300(Builder deviceHealthInformation$Builder0) {
        }

        public Builder alarmID(long v) {
        }

        public DeviceHealthInformation build() {
            return new DeviceHealthInformation(this, null);
        }

        public Builder componentId(int v) {
        }

        public Builder faultLevel(WarningLevel warningLevel0) {
        }

        public Builder sensorIndex(int v) {
            this.sensorIndex = v;
            return this;
        }
    }

    private int componentId;
    private long informationId;
    private int sensorIndex;
    private WarningLevel warningLevel;

    private DeviceHealthInformation(Builder deviceHealthInformation$Builder0) {
    }

    DeviceHealthInformation(Builder deviceHealthInformation$Builder0, dji.common.healthmanager.DeviceHealthInformation.1 deviceHealthInformation$10) {
    }

    public int componentId() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public WarningLevel getWarningLevel() {
    }

    @Override
    public int hashCode() {
    }

    public long informationId() {
    }

    public int sdkErrorCode() {
    }

    public int sensorIndex() {
    }

    @Override
    public String toString() {
    }

    class dji.common.healthmanager.DeviceHealthInformation.1 {
    }

}

