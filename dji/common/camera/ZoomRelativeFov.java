package dji.common.camera;

import android.graphics.RectF;

public class ZoomRelativeFov {
    public static class Builder {
        private RectF currentFovRectF;
        private RectF targetFovRectF;

        static RectF access$000(Builder zoomRelativeFov$Builder0) {
            return zoomRelativeFov$Builder0.currentFovRectF;
        }

        static RectF access$100(Builder zoomRelativeFov$Builder0) {
        }

        public ZoomRelativeFov build() {
            return new ZoomRelativeFov(this);
        }

        public Builder setCurrentFovRectF(RectF rectF0) {
        }

        public Builder setTargetFovRectF(RectF rectF0) {
        }
    }

    private RectF currentFovRectF;
    private RectF targetFovRectF;

    public ZoomRelativeFov(Builder zoomRelativeFov$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public RectF getCurrentFovRectF() {
    }

    public RectF getTargetFovRectF() {
        return this.targetFovRectF;
    }

    @Override
    public int hashCode() {
    }
}

