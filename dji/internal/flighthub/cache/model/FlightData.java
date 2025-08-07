package dji.internal.flighthub.cache.model;

import dji.common.product.Model;

public class FlightData {
    public static final class Builder {
        private float altitude;
        private long date;
        private double dmC;
        private double latitude;
        private double longitude;
        private Model model;
        private String orderId;
        private String sn;
        private long timestamp;
        private float yaw;

        public Builder() {
            this.orderId = "";
            this.sn = "";
            this.model = Model.UNKNOWN_AIRCRAFT;
        }

        public Builder Illllll(Model model0) {
        }

        public Builder OO00000(double f) {
        }

        public Builder OO000000(double f) {
            this.latitude = f;
            return this;
        }

        public Builder OO0000000(double f) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwww(Builder flightData$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwww(Builder flightData$Builder0) {
        }

        static double Wwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flightData$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flightData$Builder0) {
        }

        static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flightData$Builder0) {
        }

        static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flightData$Builder0) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flightData$Builder0) {
        }

        static Model Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flightData$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flightData$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flightData$Builder0) {
        }

        public FlightData cZH() {
        }

        public Builder ct(float f) {
        }

        public Builder cu(float f) {
        }

        public Builder l(long v) {
        }

        public Builder m(long v) {
        }

        public Builder vU(String s) {
        }

        public Builder vV(String s) {
            this.sn = s;
            return this;
        }
    }

    private float altitude;
    private long date;
    private double dmC;
    private double latitude;
    private double longitude;
    private Model model;
    private String orderId;
    private String sn;
    private long timestamp;
    private float yaw;

    private FlightData(Builder flightData$Builder0) {
        this.orderId = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightData$Builder0);
        this.sn = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightData$Builder0);
        this.model = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightData$Builder0);
        this.date = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightData$Builder0);
        this.longitude = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightData$Builder0);
        this.latitude = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightData$Builder0);
        this.altitude = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(flightData$Builder0);
        this.dmC = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwww(flightData$Builder0);
        this.yaw = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwww(flightData$Builder0);
        this.timestamp = Builder.Wwwwwwwwwwwwwwwwwwwwwwwww(flightData$Builder0);
    }

    FlightData(Builder flightData$Builder0, dji.internal.flighthub.cache.model.FlightData.1 flightData$10) {
    }

    public double apK() {
        return this.dmC;
    }

    public float getAltitude() {
    }

    public long getDate() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public Model getModel() {
    }

    public String getOrderId() {
    }

    public String getSn() {
        return this.sn;
    }

    public float getYaw() {
    }

    class dji.internal.flighthub.cache.model.FlightData.1 {
    }

}

