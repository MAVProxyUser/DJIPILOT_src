package com.google.android.exoplayer.text.webvtt;

import android.text.Layout.Alignment;
import com.google.android.exoplayer.text.Cue;

final class WebvttCue extends Cue {
    public static final class Builder {
        private static final String TAG;
        private long endTime;
        private float line;
        private int lineAnchor;
        private int lineType;
        private float position;
        private int positionAnchor;
        private long startTime;
        private CharSequence text;
        private Layout.Alignment textAlignment;
        private float width;

        public Builder() {
            this.reset();
        }

        public WebvttCue build() {
        }

        private Builder derivePositionAnchorFromAlignment() {
        }

        public void reset() {
        }

        public Builder setEndTime(long v) {
        }

        public Builder setLine(float f) {
        }

        public Builder setLineAnchor(int v) {
        }

        public Builder setLineType(int v) {
        }

        public Builder setPosition(float f) {
        }

        public Builder setPositionAnchor(int v) {
        }

        public Builder setStartTime(long v) {
            this.startTime = v;
            return this;
        }

        public Builder setText(CharSequence charSequence0) {
        }

        public Builder setTextAlignment(Layout.Alignment layout$Alignment0) {
            this.textAlignment = layout$Alignment0;
            return this;
        }

        public Builder setWidth(float f) {
        }
    }

    public final long endTime;
    public final long startTime;

    public WebvttCue(long v, long v1, CharSequence charSequence0) {
    }

    public WebvttCue(long v, long v1, CharSequence charSequence0, Layout.Alignment layout$Alignment0, float f, int v2, int v3, float f1, int v4, float f2) {
    }

    public WebvttCue(CharSequence charSequence0) {
    }

    public boolean isNormalCue() {
    }

    class com.google.android.exoplayer.text.webvtt.WebvttCue.1 {
        static final int[] $SwitchMap$android$text$Layout$Alignment;

        static {
        }
    }

}

