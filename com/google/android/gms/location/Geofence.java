package com.google.android.gms.location;

public interface Geofence {
    public static final class Builder {
        private String zzad;
        private int zzae;
        private long zzaf;
        private short zzag;
        private double zzah;
        private double zzai;
        private float zzaj;
        private int zzak;
        private int zzal;

        public Builder() {
            this.zzad = null;
            this.zzae = 0;
            this.zzaf = 0x8000000000000000L;
            this.zzag = -1;
            this.zzak = 0;
            this.zzal = -1;
        }

        public final Geofence build() {
        }

        public final Builder setCircularRegion(double f, double f1, float f2) {
        }

        public final Builder setExpirationDuration(long v) {
        }

        public final Builder setLoiteringDelay(int v) {
        }

        public final Builder setNotificationResponsiveness(int v) {
        }

        public final Builder setRequestId(String s) {
        }

        public final Builder setTransitionTypes(int v) {
        }
    }

    public static final int GEOFENCE_TRANSITION_DWELL;
    public static final int GEOFENCE_TRANSITION_ENTER;
    public static final int GEOFENCE_TRANSITION_EXIT;
    public static final long NEVER_EXPIRE;

    String getRequestId();
}

