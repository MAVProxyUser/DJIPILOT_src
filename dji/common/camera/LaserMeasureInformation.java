package dji.common.camera;

import android.graphics.PointF;
import dji.common.flightcontroller.LocationCoordinate3D;

public class LaserMeasureInformation {
    public static class Builder {
        private LaserError laserError;
        private float targetDistance;
        private LocationCoordinate3D targetLocation;
        private PointF targetPoint;

        static LocationCoordinate3D access$000(Builder laserMeasureInformation$Builder0) {
        }

        static float access$100(Builder laserMeasureInformation$Builder0) {
            return laserMeasureInformation$Builder0.targetDistance;
        }

        static PointF access$200(Builder laserMeasureInformation$Builder0) {
            return laserMeasureInformation$Builder0.targetPoint;
        }

        static LaserError access$300(Builder laserMeasureInformation$Builder0) {
            return laserMeasureInformation$Builder0.laserError;
        }

        public LaserMeasureInformation build() {
        }

        public Builder setLaserError(LaserError laserError0) {
        }

        public Builder setTargetDistance(float f) {
        }

        public Builder setTargetLocation(LocationCoordinate3D locationCoordinate3D0) {
        }

        public Builder setTargetPoint(PointF pointF0) {
        }
    }

    public interface Callback {
        void onUpdate(LaserMeasureInformation arg1);
    }

    private final LaserError laserError;
    private final float targetDistance;
    private final LocationCoordinate3D targetLocation;
    private final PointF targetPoint;

    private LaserMeasureInformation(Builder laserMeasureInformation$Builder0) {
    }

    LaserMeasureInformation(Builder laserMeasureInformation$Builder0, dji.common.camera.LaserMeasureInformation.1 laserMeasureInformation$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public LaserError getLaserError() {
    }

    public float getTargetDistance() {
    }

    public LocationCoordinate3D getTargetLocation() {
    }

    public PointF getTargetPoint() {
    }

    @Override
    public int hashCode() {
        int v = Float.floatToIntBits(this.targetDistance) * 0x1F;
        int v1 = 0;
        int v2 = this.targetLocation == null ? 0 : this.targetLocation.hashCode();
        int v3 = this.targetPoint == null ? 0 : this.targetPoint.hashCode();
        LaserError laserError0 = this.laserError;
        if(laserError0 != null) {
            v1 = laserError0.hashCode();
        }
        return ((v + v2) * 0x1F + v3) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "LaserMeasureInformation{ targetLocation=" + this.targetLocation + ", targetDistance=" + this.targetDistance + ", targetPoint=" + this.targetPoint + ", laserError=" + this.laserError + '}';
    }

    class dji.common.camera.LaserMeasureInformation.1 {
    }

}

