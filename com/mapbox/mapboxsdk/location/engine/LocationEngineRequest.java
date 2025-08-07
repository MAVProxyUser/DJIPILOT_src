package com.mapbox.mapboxsdk.location.engine;

public class LocationEngineRequest {
    public static final class Builder {
        private long ict;
        private float ifQ;
        private long ifR;
        private final long interval;
        private int priority;

        public Builder(long v) {
        }

        public Builder Bt(int v) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationEngineRequest$Builder0) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationEngineRequest$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationEngineRequest$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationEngineRequest$Builder0) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder locationEngineRequest$Builder0) {
        }

        public Builder Zzzzzz(long v) {
        }

        public Builder Zzzzzzz(long v) {
        }

        public Builder bv(float f) {
        }

        public LocationEngineRequest ctj() {
        }
    }

    public static final int PRIORITY_BALANCED_POWER_ACCURACY;
    public static final int PRIORITY_HIGH_ACCURACY;
    public static final int PRIORITY_LOW_POWER;
    public static final int PRIORITY_NO_POWER;
    private final long ict;
    private final float ifQ;
    private final long ifR;
    private final long interval;
    private final int priority;

    private LocationEngineRequest(Builder locationEngineRequest$Builder0) {
        this.interval = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationEngineRequest$Builder0);
        this.priority = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationEngineRequest$Builder0);
        this.ifQ = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationEngineRequest$Builder0);
        this.ifR = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationEngineRequest$Builder0);
        this.ict = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(locationEngineRequest$Builder0);
    }

    LocationEngineRequest(Builder locationEngineRequest$Builder0, com.mapbox.mapboxsdk.location.engine.LocationEngineRequest.1 locationEngineRequest$10) {
    }

    public float cti() {
        return this.ifQ;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(this.interval != ((LocationEngineRequest)object0).interval) {
                return false;
            }
            if(this.priority != ((LocationEngineRequest)object0).priority) {
                return false;
            }
            if(Float.compare(((LocationEngineRequest)object0).ifQ, this.ifQ) != 0) {
                return false;
            }
            return this.ifR != ((LocationEngineRequest)object0).ifR ? false : this.ict == ((LocationEngineRequest)object0).ict;
        }
        return false;
    }

    public long getFastestInterval() {
    }

    public long getInterval() {
        return this.interval;
    }

    public long getMaxWaitTime() {
    }

    public int getPriority() {
    }

    @Override
    public int hashCode() {
        int v = (((int)(this.interval ^ this.interval >>> 0x20)) * 0x1F + this.priority) * 0x1F;
        return this.ifQ == 0.0f ? (v * 0x1F + ((int)(this.ifR ^ this.ifR >>> 0x20))) * 0x1F + ((int)(this.ict ^ this.ict >>> 0x20)) : ((v + Float.floatToIntBits(this.ifQ)) * 0x1F + ((int)(this.ifR ^ this.ifR >>> 0x20))) * 0x1F + ((int)(this.ict ^ this.ict >>> 0x20));
    }

    class com.mapbox.mapboxsdk.location.engine.LocationEngineRequest.1 {
    }

}

