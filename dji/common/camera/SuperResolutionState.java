package dji.common.camera;

import android.graphics.RectF;

public class SuperResolutionState {
    public static class Builder {
        private RectF captureArea;
        private int captureColNum;
        private int captureRemainingTime;
        private int captureRowNum;
        private boolean isStorageOverFlow;
        private RectF maxArea;
        private int progress;
        private int sessionId;
        private SuperResolutionStatus status;
        private int wideCapturedCount;
        private int wideTotalCount;
        private int zoomCapturedCount;
        private int zoomTotalCount;

        static int access$000(Builder superResolutionState$Builder0) {
        }

        static int access$100(Builder superResolutionState$Builder0) {
        }

        static RectF access$1000(Builder superResolutionState$Builder0) {
        }

        static RectF access$1100(Builder superResolutionState$Builder0) {
            return superResolutionState$Builder0.maxArea;
        }

        static SuperResolutionStatus access$1200(Builder superResolutionState$Builder0) {
        }

        static int access$200(Builder superResolutionState$Builder0) {
        }

        static boolean access$300(Builder superResolutionState$Builder0) {
        }

        static int access$400(Builder superResolutionState$Builder0) {
        }

        static int access$600(Builder superResolutionState$Builder0) {
        }

        static int access$700(Builder superResolutionState$Builder0) {
        }

        static int access$800(Builder superResolutionState$Builder0) {
            return superResolutionState$Builder0.wideCapturedCount;
        }

        static int access$900(Builder superResolutionState$Builder0) {
        }

        public SuperResolutionState build() {
        }

        public Builder captureArea(RectF rectF0) {
            this.captureArea = rectF0;
            return this;
        }

        public Builder captureColNum(int v) {
            this.captureColNum = v;
            return this;
        }

        public Builder captureRemainingTime(int v) {
            this.captureRemainingTime = v;
            return this;
        }

        public Builder captureRowNum(int v) {
        }

        public Builder isStorageOverFlow(boolean z) {
        }

        public Builder maxArea(RectF rectF0) {
        }

        public Builder progress(int v) {
            this.progress = v;
            return this;
        }

        public Builder sessionId(int v) {
        }

        public Builder status(SuperResolutionStatus settingsDefinitions$SuperResolutionStatus0) {
        }

        public Builder wideCapturedCount(int v) {
        }

        public Builder wideTotalCount(int v) {
        }

        public Builder zoomCapturedCount(int v) {
        }

        public Builder zoomTotalCount(int v) {
        }
    }

    public interface Callback {
        void onUpdate(SuperResolutionState arg1);
    }

    private final RectF captureArea;
    private final int captureColNum;
    private final int captureRemainingTime;
    private final int captureRowNum;
    private final boolean isStorageOverFlow;
    private final RectF maxArea;
    private final int progress;
    private final int sessionId;
    private final SuperResolutionStatus status;
    private final int wideCapturedCount;
    private final int wideTotalCount;
    private final int zoomCapturedCount;
    private final int zoomTotalCount;

    private SuperResolutionState(Builder superResolutionState$Builder0) {
        this.sessionId = Builder.access$000(superResolutionState$Builder0);
        this.captureColNum = Builder.access$100(superResolutionState$Builder0);
        this.captureRowNum = Builder.access$200(superResolutionState$Builder0);
        this.isStorageOverFlow = Builder.access$300(superResolutionState$Builder0);
        this.captureRemainingTime = Builder.access$400(superResolutionState$Builder0);
        this.progress = superResolutionState$Builder0.progress;
        this.zoomCapturedCount = Builder.access$600(superResolutionState$Builder0);
        this.zoomTotalCount = Builder.access$700(superResolutionState$Builder0);
        this.wideCapturedCount = Builder.access$800(superResolutionState$Builder0);
        this.wideTotalCount = Builder.access$900(superResolutionState$Builder0);
        this.captureArea = Builder.access$1000(superResolutionState$Builder0);
        this.maxArea = Builder.access$1100(superResolutionState$Builder0);
        this.status = Builder.access$1200(superResolutionState$Builder0);
    }

    SuperResolutionState(Builder superResolutionState$Builder0, dji.common.camera.SuperResolutionState.1 superResolutionState$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public RectF getCaptureArea() {
    }

    public int getCaptureColNum() {
        return this.captureColNum;
    }

    public int getCaptureRemainingTime() {
        return this.captureRemainingTime;
    }

    public int getCaptureRowNum() {
    }

    public RectF getMaxArea() {
    }

    public int getProgress() {
    }

    public int getSessionId() {
    }

    public SuperResolutionStatus getStatus() {
    }

    public int getWideCapturedCount() {
    }

    public int getWideTotalCount() {
        return this.wideTotalCount;
    }

    public int getZoomCapturedCount() {
    }

    public int getZoomTotalCount() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isStorageOverFlow() {
    }

    class dji.common.camera.SuperResolutionState.1 {
    }

}

