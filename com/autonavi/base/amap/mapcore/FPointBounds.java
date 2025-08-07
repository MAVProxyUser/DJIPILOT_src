package com.autonavi.base.amap.mapcore;

public class FPointBounds {
    public static final class Builder {
        private float mEast;
        private float mNorth;
        private float mSouth;
        private float mWest;

        public FPointBounds build() {
        }

        private boolean containsx(double f) {
            float f1 = this.mWest;
            float f2 = this.mEast;
            return (f1 <= f2) ? ((((double)f1) <= f)) && ((f <= ((double)f2))) : ((((double)f1) <= f)) || ((f <= ((double)f2)));
        }

        public Builder include(FPoint fPoint0) {
            this.mSouth = Math.min(this.mSouth, fPoint0.y);
            this.mNorth = Math.max(this.mNorth, fPoint0.y);
            this.mWest = Math.min(this.mWest, fPoint0.x);
            this.mEast = Math.max(this.mEast, fPoint0.x);
            return this;
        }
    }

    private final int mVersionCode;
    public final FPoint northeast;
    public final FPoint southwest;

    FPointBounds(int v, FPoint fPoint0, FPoint fPoint1) {
    }

    public FPointBounds(FPoint fPoint0, FPoint fPoint1) {
    }

    public static Builder builder() {
    }

    public boolean contains(FPoint fPoint0) {
        return (this.containsy(((double)fPoint0.y))) && (this.containsx(((double)fPoint0.x)));
    }

    public boolean contains(FPointBounds fPointBounds0) {
    }

    private boolean containsx(double f) {
    }

    private boolean containsy(double f) {
        return ((((double)this.southwest.y) <= f)) && ((f <= ((double)this.northeast.y)));
    }

    @Override
    public boolean equals(Object object0) {
    }

    int getVersionCode() {
    }

    @Override
    public int hashCode() {
    }

    private boolean intersect(FPointBounds fPointBounds0) {
        return fPointBounds0 != null && (fPointBounds0.northeast != null && fPointBounds0.southwest != null && this.northeast != null && this.southwest != null && (((Math.abs(fPointBounds0.northeast.x + fPointBounds0.southwest.x - this.northeast.x - this.southwest.x) < ((double)(this.northeast.x - this.southwest.x + fPointBounds0.northeast.x - this.southwest.x)))) && ((Math.abs(fPointBounds0.northeast.y + fPointBounds0.southwest.y - this.northeast.y - this.southwest.y) < ((double)(this.northeast.y - this.southwest.y + fPointBounds0.northeast.y - fPointBounds0.southwest.y))))));
    }

    public boolean intersects(FPointBounds fPointBounds0) {
    }

    @Override
    public String toString() {
    }
}

