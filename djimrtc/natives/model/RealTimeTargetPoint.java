package djimrtc.natives.model;

import java.util.Objects;

public class RealTimeTargetPoint {
    public static final class Builder {
        private float ellipsoidAltitude;
        private int index;
        private double latitude;
        private double longitude;
        private float relativeAltitude;
        private int type;
        private float videoStreamWindowX;
        private float videoStreamWindowY;

        static int access$100(Builder realTimeTargetPoint$Builder0) {
        }

        static double access$200(Builder realTimeTargetPoint$Builder0) {
        }

        static double access$300(Builder realTimeTargetPoint$Builder0) {
        }

        static float access$500(Builder realTimeTargetPoint$Builder0) {
        }

        static float access$600(Builder realTimeTargetPoint$Builder0) {
        }

        static float access$700(Builder realTimeTargetPoint$Builder0) {
        }

        public RealTimeTargetPoint build() {
        }

        public Builder setEllipsoidAltitude(float f) {
        }

        public Builder setIndex(int v) {
            this.index = v;
            return this;
        }

        public Builder setLatitude(double f) {
        }

        public Builder setLongitude(double f) {
        }

        public Builder setRelativeAltitude(float f) {
        }

        public Builder setType(int v) {
        }

        public Builder setVideoStreamWindowX(float f) {
        }

        public Builder setVideoStreamWindowY(float f) {
        }
    }

    private final float ellipsoidAltitude;
    private final int index;
    private final double latitude;
    private final double longitude;
    private final float relativeAltitude;
    private final int type;
    private final float videoStreamWindowX;
    private final float videoStreamWindowY;

    private RealTimeTargetPoint(Builder realTimeTargetPoint$Builder0) {
        this.type = realTimeTargetPoint$Builder0.type;
        this.index = Builder.access$100(realTimeTargetPoint$Builder0);
        this.latitude = Builder.access$200(realTimeTargetPoint$Builder0);
        this.longitude = Builder.access$300(realTimeTargetPoint$Builder0);
        this.ellipsoidAltitude = realTimeTargetPoint$Builder0.ellipsoidAltitude;
        this.relativeAltitude = Builder.access$500(realTimeTargetPoint$Builder0);
        this.videoStreamWindowX = Builder.access$600(realTimeTargetPoint$Builder0);
        this.videoStreamWindowY = Builder.access$700(realTimeTargetPoint$Builder0);
    }

    RealTimeTargetPoint(Builder realTimeTargetPoint$Builder0, djimrtc.natives.model.RealTimeTargetPoint.1 realTimeTargetPoint$10) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return !(object0 instanceof RealTimeTargetPoint) ? false : this.getType() == ((RealTimeTargetPoint)object0).getType() && this.getIndex() == ((RealTimeTargetPoint)object0).getIndex() && Double.compare(((RealTimeTargetPoint)object0).getLatitude(), this.getLatitude()) == 0 && Double.compare(((RealTimeTargetPoint)object0).getLongitude(), this.getLongitude()) == 0 && Float.compare(((RealTimeTargetPoint)object0).getEllipsoidAltitude(), this.getEllipsoidAltitude()) == 0 && Float.compare(((RealTimeTargetPoint)object0).getRelativeAltitude(), this.getRelativeAltitude()) == 0 && Float.compare(((RealTimeTargetPoint)object0).getVideoStreamWindowX(), this.getVideoStreamWindowX()) == 0 && Float.compare(((RealTimeTargetPoint)object0).getVideoStreamWindowY(), this.getVideoStreamWindowY()) == 0;
    }

    public float getEllipsoidAltitude() {
    }

    public int getIndex() {
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
    }

    public float getRelativeAltitude() {
        return this.relativeAltitude;
    }

    public int getType() {
    }

    public float getVideoStreamWindowX() {
    }

    public float getVideoStreamWindowY() {
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.getType(), this.getIndex(), this.getLatitude(), this.getLongitude(), this.getEllipsoidAltitude(), this.getRelativeAltitude(), this.getVideoStreamWindowX(), this.getVideoStreamWindowY()});
    }

    @Override
    public String toString() {
    }

    class djimrtc.natives.model.RealTimeTargetPoint.1 {
    }

}

