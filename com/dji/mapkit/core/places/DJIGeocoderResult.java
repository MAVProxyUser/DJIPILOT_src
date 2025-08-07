package com.dji.mapkit.core.places;

public class DJIGeocoderResult {
    public class Data {
        private String country_code;
        private String country_name;
        private String gWn;
        private String gWo;
        final DJIGeocoderResult gWp;
        private double latitude;
        private double longitude;
        private String name;

        public Data(DJIGeocoderResult dJIGeocoderResult0) {
        }

        public String bSS() {
        }

        public String bST() {
        }

        public String bSU() {
        }

        public String bSV() {
        }

        public double getLatitude() {
        }

        public double getLongitude() {
        }

        public String getName() {
        }

        public void mX(String s) {
        }

        public void mY(String s) {
        }

        public void mZ(String s) {
        }

        public void setCountry_code(String s) {
        }

        public void setLatitude(double f) {
        }

        public void setLongitude(double f) {
        }

        public void setName(String s) {
        }
    }

    public class Result {
        private int code;
        final DJIGeocoderResult gWp;
        private String message;

        public Result(DJIGeocoderResult dJIGeocoderResult0) {
        }

        public int getCode() {
        }

        public String getMessage() {
        }

        public void setCode(int v) {
        }

        public void setMessage(String s) {
        }
    }

    private Result gWl;
    private Data gWm;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Data dJIGeocoderResult$Data0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Result dJIGeocoderResult$Result0) {
    }

    public Result bSQ() {
        return this.gWl;
    }

    public Data bSR() {
        return this.gWm;
    }
}

