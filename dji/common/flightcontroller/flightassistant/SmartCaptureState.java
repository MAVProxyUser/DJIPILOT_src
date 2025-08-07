package dji.common.flightcontroller.flightassistant;

import android.graphics.RectF;

public class SmartCaptureState {
    public static final class Builder {
        private SmartCaptureAction action;
        private SmartCaptureFollowingMode followingMode;
        private float photoCountdown;
        private SmartCaptureSystemStatus systemStatus;
        private RectF targetRect;

        static RectF access$000(Builder smartCaptureState$Builder0) {
        }

        static SmartCaptureSystemStatus access$100(Builder smartCaptureState$Builder0) {
        }

        static SmartCaptureAction access$200(Builder smartCaptureState$Builder0) {
        }

        static SmartCaptureFollowingMode access$300(Builder smartCaptureState$Builder0) {
        }

        static float access$400(Builder smartCaptureState$Builder0) {
        }

        public Builder action(SmartCaptureAction smartCaptureAction0) {
            this.action = smartCaptureAction0;
            return this;
        }

        public SmartCaptureState build() {
        }

        public Builder followingMode(SmartCaptureFollowingMode smartCaptureFollowingMode0) {
        }

        public Builder photoCountdown(float f) {
        }

        public Builder systemStatus(SmartCaptureSystemStatus smartCaptureSystemStatus0) {
            this.systemStatus = smartCaptureSystemStatus0;
            return this;
        }

        public Builder targetRect(RectF rectF0) {
        }
    }

    public interface Callback {
        void onUpdate(SmartCaptureState arg1);
    }

    private final SmartCaptureAction action;
    private final SmartCaptureFollowingMode followingMode;
    private final float photoCountdown;
    private final SmartCaptureSystemStatus systemStatus;
    private final RectF targetRect;

    private SmartCaptureState(Builder smartCaptureState$Builder0) {
    }

    SmartCaptureState(Builder smartCaptureState$Builder0, dji.common.flightcontroller.flightassistant.SmartCaptureState.1 smartCaptureState$10) {
        this(smartCaptureState$Builder0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public SmartCaptureAction getAction() {
    }

    public SmartCaptureFollowingMode getFollowingMode() {
    }

    public float getPhotoCountdown() {
        return this.photoCountdown;
    }

    public SmartCaptureSystemStatus getSystemStatus() {
    }

    public RectF getTargetRect() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.getTargetRect() == null ? 0 : this.getTargetRect().hashCode();
        int v2 = this.getSystemStatus() == null ? 0 : this.getSystemStatus().hashCode();
        int v3 = this.getAction() == null ? 0 : this.getAction().hashCode();
        int v4 = this.getFollowingMode() == null ? 0 : this.getFollowingMode().hashCode();
        if(this.getPhotoCountdown() != 0.0f) {
            v = Float.floatToIntBits(this.getPhotoCountdown());
        }
        return (((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v;
    }

    class dji.common.flightcontroller.flightassistant.SmartCaptureState.1 {
    }

}

