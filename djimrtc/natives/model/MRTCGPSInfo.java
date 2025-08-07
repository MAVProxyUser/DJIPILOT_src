package djimrtc.natives.model;

public class MRTCGPSInfo {
    public static final class Builder {
        private float altitude;
        private int altitudeType;
        private int coordinateType;
        private String identify;
        private double latitude;
        private double longitude;
        private int status;
        private UtcTime utcTime;

        static int access$000(Builder mRTCGPSInfo$Builder0) {
            return mRTCGPSInfo$Builder0.status;
        }

        static int access$100(Builder mRTCGPSInfo$Builder0) {
        }

        static String access$200(Builder mRTCGPSInfo$Builder0) {
        }

        static double access$300(Builder mRTCGPSInfo$Builder0) {
        }

        static double access$400(Builder mRTCGPSInfo$Builder0) {
        }

        static int access$500(Builder mRTCGPSInfo$Builder0) {
        }

        static UtcTime access$600(Builder mRTCGPSInfo$Builder0) {
        }

        static float access$700(Builder mRTCGPSInfo$Builder0) {
        }

        public MRTCGPSInfo build() {
            return new MRTCGPSInfo(this);
        }

        public Builder setAltitude(float f) {
        }

        public Builder setAltitudeType(int v) {
        }

        public Builder setCoordinateType(int v) {
            this.coordinateType = v;
            return this;
        }

        public Builder setIdentify(String s) {
        }

        public Builder setLatitude(double f) {
        }

        public Builder setLongitude(double f) {
        }

        public Builder setStatus(int v) {
        }

        public Builder setUtcTime(UtcTime utcTime0) {
            this.utcTime = utcTime0;
            return this;
        }
    }

    private final float altitude;
    private final int altitudeType;
    private final int coordinateType;
    private final String identify;
    private final double latitude;
    private final double longitude;
    private final int status;
    private final UtcTime utcTime;

    public MRTCGPSInfo(Builder mRTCGPSInfo$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return !(object0 instanceof MRTCGPSInfo) ? false : Double.compare(((MRTCGPSInfo)object0).getLatitude(), this.getLatitude()) == 0 && Double.compare(((MRTCGPSInfo)object0).getLongitude(), this.getLongitude()) == 0 && Float.compare(((MRTCGPSInfo)object0).getAltitude(), this.getAltitude()) == 0 && this.getStatus() == ((MRTCGPSInfo)object0).getStatus() && this.getAltitudeType() == ((MRTCGPSInfo)object0).getAltitudeType() && this.getCoordinateType() == ((MRTCGPSInfo)object0).getCoordinateType() && (this.getUtcTime().equals(((MRTCGPSInfo)object0).getUtcTime())) && (this.getIdentify().equals(((MRTCGPSInfo)object0).getIdentify()));
    }

    public float getAltitude() {
    }

    public int getAltitudeType() {
    }

    public int getCoordinateType() {
    }

    public String getIdentify() {
        return this.identify;
    }

    public double getLatitude() {
    }

    public double getLongitude() {
        return this.longitude;
    }

    public int getStatus() {
    }

    public UtcTime getUtcTime() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

