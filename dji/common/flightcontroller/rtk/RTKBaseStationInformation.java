package dji.common.flightcontroller.rtk;

public class RTKBaseStationInformation {
    public static class Builder {
        private long baseStationID;
        private String baseStationName;
        private int signalLevel;

        static long access$000(Builder rTKBaseStationInformation$Builder0) {
            return rTKBaseStationInformation$Builder0.baseStationID;
        }

        static String access$100(Builder rTKBaseStationInformation$Builder0) {
        }

        static int access$200(Builder rTKBaseStationInformation$Builder0) {
        }

        public Builder baseStationID(long v) {
            this.baseStationID = v;
            return this;
        }

        public Builder baseStationName(String s) {
        }

        public RTKBaseStationInformation build() {
        }

        public Builder signalLevel(int v) {
        }
    }

    private final long baseStationID;
    private final String baseStationName;
    private final int signalLevel;

    private RTKBaseStationInformation(Builder rTKBaseStationInformation$Builder0) {
    }

    RTKBaseStationInformation(Builder rTKBaseStationInformation$Builder0, dji.common.flightcontroller.rtk.RTKBaseStationInformation.1 rTKBaseStationInformation$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public long getBaseStationID() {
        return this.baseStationID;
    }

    public String getBaseStationName() {
    }

    public int getSignalLevel() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    class dji.common.flightcontroller.rtk.RTKBaseStationInformation.1 {
    }

}

