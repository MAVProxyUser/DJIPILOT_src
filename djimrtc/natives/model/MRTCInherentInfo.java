package djimrtc.natives.model;

public class MRTCInherentInfo {
    public static final class Builder {
        private String customName;
        private String firmwareVersion;
        private String manufacture;
        private String modelName;
        private String serialNumber;

        static String access$000(Builder mRTCInherentInfo$Builder0) {
        }

        static String access$100(Builder mRTCInherentInfo$Builder0) {
        }

        static String access$200(Builder mRTCInherentInfo$Builder0) {
        }

        static String access$300(Builder mRTCInherentInfo$Builder0) {
            return mRTCInherentInfo$Builder0.manufacture;
        }

        static String access$400(Builder mRTCInherentInfo$Builder0) {
            return mRTCInherentInfo$Builder0.modelName;
        }

        public MRTCInherentInfo build() {
        }

        public Builder setCustomName(String s) {
        }

        public Builder setFirmwareVersion(String s) {
        }

        public Builder setManufacture(String s) {
        }

        public Builder setModelName(String s) {
        }

        public Builder setSerialNumber(String s) {
        }
    }

    private final String customName;
    private final String firmwareVersion;
    private final String manufacture;
    private final String modelName;
    private final String serialNumber;

    public MRTCInherentInfo(Builder mRTCInherentInfo$Builder0) {
        this.serialNumber = Builder.access$000(mRTCInherentInfo$Builder0);
        this.firmwareVersion = Builder.access$100(mRTCInherentInfo$Builder0);
        this.customName = Builder.access$200(mRTCInherentInfo$Builder0);
        this.manufacture = Builder.access$300(mRTCInherentInfo$Builder0);
        this.modelName = Builder.access$400(mRTCInherentInfo$Builder0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getCustomName() {
    }

    public String getFirmwareVersion() {
    }

    public String getManufacture() {
    }

    public String getModelName() {
    }

    public String getSerialNumber() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

