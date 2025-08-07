package com.dji.mapkit.lbs.configuration;

public class DefaultProviderConfiguration {
    public static class Builder {
        private long gWX;
        private long gWY;
        private float gWZ;
        private long gXa;
        private long gXb;
        private long gXc;

        public Builder Uuuu(long v) {
        }

        public Builder Uuuuu(long v) {
        }

        public Builder Uuuuuu(long v) {
            if(v >= 0L) {
                this.gWX = v;
                return this;
            }
            throw new IllegalArgumentException("requiredTimeInterval cannot be set to negative value.");
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder defaultProviderConfiguration$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder defaultProviderConfiguration$Builder0) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder defaultProviderConfiguration$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder defaultProviderConfiguration$Builder0) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder defaultProviderConfiguration$Builder0) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder defaultProviderConfiguration$Builder0) {
            return defaultProviderConfiguration$Builder0.gWX;
        }

        public Builder aH(float f) {
        }

        public DefaultProviderConfiguration bTt() {
        }
    }

    private final long gWX;
    private final long gWY;
    private final float gWZ;
    private final long gXa;
    private final long gXb;
    private final long gXc;

    public DefaultProviderConfiguration(Builder defaultProviderConfiguration$Builder0) {
    }

    public long bTn() {
    }

    public long bTo() {
        return this.gWY;
    }

    public float bTp() {
        return this.gWZ;
    }

    public long bTq() {
    }

    public long bTr() {
        return this.gXb;
    }

    public long bTs() {
    }
}

