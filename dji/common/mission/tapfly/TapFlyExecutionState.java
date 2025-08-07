package dji.common.mission.tapfly;

import android.graphics.PointF;

public class TapFlyExecutionState {
    public static class Builder {
        private BypassDirection bypassDirection;
        private Vector direction;
        private PointF imageLocation;
        private float relativeHeading;
        private float speed;

        public TapFlyExecutionState build() {
        }

        public Builder bypassDirection(BypassDirection bypassDirection0) {
        }

        public Builder direction(Vector vector0) {
        }

        public Builder imageLocation(PointF pointF0) {
            this.imageLocation = pointF0;
            return this;
        }

        public Builder relativeHeading(float f) {
        }

        public Builder speed(float f) {
        }
    }

    private final BypassDirection bypassDirection;
    private final Vector direction;
    private final PointF imageLocation;
    private final float relativeHeading;
    private final float speed;

    private TapFlyExecutionState(Vector vector0, BypassDirection bypassDirection0, float f, float f1) {
    }

    TapFlyExecutionState(Vector vector0, BypassDirection bypassDirection0, float f, float f1, dji.common.mission.tapfly.TapFlyExecutionState.1 tapFlyExecutionState$10) {
        this(vector0, bypassDirection0, f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if((object0 instanceof TapFlyExecutionState)) {
            Vector vector0 = ((TapFlyExecutionState)object0).direction;
            Vector vector1 = this.direction;
            if(vector0 == null) {
                if(null != vector1) {
                    return false;
                }
                goto label_11;
            }
            else {
                if(!vector0.equals(vector1)) {
                    return false;
                }
            label_11:
                PointF pointF0 = ((TapFlyExecutionState)object0).imageLocation;
                PointF pointF1 = this.imageLocation;
                if(pointF0 == null) {
                    if(null == pointF1) {
                        return ((TapFlyExecutionState)object0).bypassDirection == this.bypassDirection && ((TapFlyExecutionState)object0).relativeHeading == this.relativeHeading && ((TapFlyExecutionState)object0).speed == this.speed;
                    }
                }
                else if(pointF0.equals(pointF1)) {
                    return ((TapFlyExecutionState)object0).bypassDirection == this.bypassDirection && ((TapFlyExecutionState)object0).relativeHeading == this.relativeHeading && ((TapFlyExecutionState)object0).speed == this.speed;
                }
            }
        }
        return false;
    }

    public BypassDirection getBypassDirection() {
        return this.bypassDirection;
    }

    public Vector getDirection() {
    }

    public PointF getImageLocation() {
    }

    public float getRelativeHeading() {
        return this.relativeHeading;
    }

    public float getSpeed() {
    }

    private PointF getTapFlyPointFromTapFlyDirection(Vector vector0) {
    }

    @Override
    public int hashCode() {
    }

    class dji.common.mission.tapfly.TapFlyExecutionState.1 {
    }

}

