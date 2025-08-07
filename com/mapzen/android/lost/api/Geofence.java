package com.mapzen.android.lost.api;

public interface Geofence {
    public static final class Builder {
        private long durationMillis;
        private int iqu;
        private int iqv;
        private double latitude;
        private double longitude;
        private float radius;
        private String requestId;

        public Builder Cccccccccc(long v) {
        }

        public Builder Cp(int v) {
            this.iqv = v;
            return this;
        }

        public Builder Cq(int v) {
        }

        public Builder Cr(int v) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, float f2) {
        }

        public Geofence cBK() {
        }

        public Builder sr(String s) {
        }
    }

    public static final int GEOFENCE_TRANSITION_DWELL;
    public static final int GEOFENCE_TRANSITION_ENTER;
    public static final int GEOFENCE_TRANSITION_EXIT;
    public static final long NEVER_EXPIRE;
    public static final int iqt;

    String getRequestId();
}

