package dji.common.flightcontroller.flightassistant;

import android.graphics.RectF;

public class SmartTrackBoundInfo {
    public static final class Builder {
        private float centerX;
        private float centerY;
        private float height;
        private float width;

        public static Builder aSmartTrackBoundInfo() {
        }

        public SmartTrackBoundInfo build() {
        }

        public Builder centerX(float f) {
        }

        public Builder centerY(float f) {
            this.centerY = f;
            return this;
        }

        public Builder height(float f) {
            this.height = f;
            return this;
        }

        public Builder width(float f) {
        }
    }

    private float centerX;
    private float centerY;
    private float height;
    private float width;

    private SmartTrackBoundInfo() {
    }

    SmartTrackBoundInfo(dji.common.flightcontroller.flightassistant.SmartTrackBoundInfo.1 smartTrackBoundInfo$10) {
    }

    static float access$102(SmartTrackBoundInfo smartTrackBoundInfo0, float f) {
    }

    static float access$202(SmartTrackBoundInfo smartTrackBoundInfo0, float f) {
    }

    static float access$302(SmartTrackBoundInfo smartTrackBoundInfo0, float f) {
    }

    static float access$402(SmartTrackBoundInfo smartTrackBoundInfo0, float f) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(Float.compare(((SmartTrackBoundInfo)object0).centerX, this.centerX) != 0) {
                return false;
            }
            if(Float.compare(((SmartTrackBoundInfo)object0).centerY, this.centerY) != 0) {
                return false;
            }
            return Float.compare(((SmartTrackBoundInfo)object0).width, this.width) != 0 ? false : Float.compare(((SmartTrackBoundInfo)object0).height, this.height) == 0;
        }
        return false;
    }

    public float getCenterX() {
        return this.centerX;
    }

    public float getCenterY() {
    }

    public float getHeight() {
    }

    public float getWidth() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.centerX == 0.0f ? 0 : Float.floatToIntBits(this.centerX);
        int v2 = this.centerY == 0.0f ? 0 : Float.floatToIntBits(this.centerY);
        int v3 = this.width == 0.0f ? 0 : Float.floatToIntBits(this.width);
        float f = this.height;
        if(f != 0.0f) {
            v = Float.floatToIntBits(f);
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    public RectF toRect() {
    }

    @Override
    public String toString() {
    }

    class dji.common.flightcontroller.flightassistant.SmartTrackBoundInfo.1 {
    }

}

