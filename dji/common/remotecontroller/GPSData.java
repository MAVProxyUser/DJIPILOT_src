package dji.common.remotecontroller;

public class GPSData {
    public static final class Builder {
        private float eastSpeed;
        private boolean isValid;
        private GPSLocation location;
        private float locationAccuracy;
        private float northSpeed;
        private int satelliteCount;
        private Time time;

        public GPSData build() {
        }

        public Builder eastSpeed(float f) {
        }

        public Builder isValid(boolean z) {
        }

        public Builder location(GPSLocation gPSData$GPSLocation0) {
        }

        public Builder locationAccuracy(float f) {
        }

        public Builder northSpeed(float f) {
        }

        public Builder satelliteCount(int v) {
            this.satelliteCount = v;
            return this;
        }

        public Builder time(Time gPSData$Time0) {
        }
    }

    public interface Callback {
        void onUpdate(GPSData arg1);
    }

    public static class GPSLocation {
        private final double latitude;
        private final double longitude;

        public GPSLocation(double f, double f1) {
            this.longitude = f;
            this.latitude = f1;
        }

        public double getLatitude() {
        }

        public double getLongitude() {
        }
    }

    public static class Time {
        public static final class dji.common.remotecontroller.GPSData.Time.Builder {
            private byte day;
            private byte hour;
            private byte minute;
            private byte month;
            private byte second;
            private int year;

            static byte access$1000(dji.common.remotecontroller.GPSData.Time.Builder gPSData$Time$Builder0) {
            }

            static byte access$1100(dji.common.remotecontroller.GPSData.Time.Builder gPSData$Time$Builder0) {
            }

            static int access$1200(dji.common.remotecontroller.GPSData.Time.Builder gPSData$Time$Builder0) {
            }

            static byte access$1300(dji.common.remotecontroller.GPSData.Time.Builder gPSData$Time$Builder0) {
                return gPSData$Time$Builder0.month;
            }

            static byte access$1400(dji.common.remotecontroller.GPSData.Time.Builder gPSData$Time$Builder0) {
            }

            static byte access$900(dji.common.remotecontroller.GPSData.Time.Builder gPSData$Time$Builder0) {
                return gPSData$Time$Builder0.hour;
            }

            public Time build() {
            }

            public dji.common.remotecontroller.GPSData.Time.Builder day(byte b) {
            }

            public dji.common.remotecontroller.GPSData.Time.Builder hour(byte b) {
            }

            public dji.common.remotecontroller.GPSData.Time.Builder minute(byte b) {
            }

            public dji.common.remotecontroller.GPSData.Time.Builder month(byte b) {
            }

            public dji.common.remotecontroller.GPSData.Time.Builder second(byte b) {
            }

            public dji.common.remotecontroller.GPSData.Time.Builder year(int v) {
            }
        }

        private byte day;
        private byte hour;
        private byte minute;
        private byte month;
        private byte second;
        private int year;

        private Time(dji.common.remotecontroller.GPSData.Time.Builder gPSData$Time$Builder0) {
        }

        Time(dji.common.remotecontroller.GPSData.Time.Builder gPSData$Time$Builder0, dji.common.remotecontroller.GPSData.1 gPSData$10) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public byte getDay() {
        }

        public byte getHour() {
        }

        public byte getMinute() {
        }

        public byte getMonth() {
        }

        public byte getSecond() {
        }

        public int getYear() {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    private float eastSpeed;
    private boolean isValid;
    private GPSLocation location;
    private float locationAccuracy;
    private float northSpeed;
    private int satelliteCount;
    private Time time;

    private GPSData(Builder gPSData$Builder0) {
        this.time = gPSData$Builder0.time;
        this.eastSpeed = gPSData$Builder0.eastSpeed;
        this.northSpeed = gPSData$Builder0.northSpeed;
        this.location = gPSData$Builder0.location;
        this.isValid = gPSData$Builder0.isValid;
        this.locationAccuracy = gPSData$Builder0.locationAccuracy;
        this.satelliteCount = gPSData$Builder0.satelliteCount;
    }

    GPSData(Builder gPSData$Builder0, dji.common.remotecontroller.GPSData.1 gPSData$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getEastSpeed() {
    }

    public GPSLocation getLocation() {
    }

    public float getLocationAccuracy() {
    }

    public float getNorthSpeed() {
    }

    public int getSatelliteCount() {
    }

    public Time getTime() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isValid() {
    }

    class dji.common.remotecontroller.GPSData.1 {
    }

}

