package com.google.android.exoplayer.chunk;

import com.google.android.exoplayer.upstream.BandwidthMeter;
import java.util.List;
import java.util.Random;

public interface FormatEvaluator {
    public static final class AdaptiveEvaluator implements FormatEvaluator {
        public static final float DEFAULT_BANDWIDTH_FRACTION;
        public static final int DEFAULT_MAX_DURATION_FOR_QUALITY_DECREASE_MS;
        public static final int DEFAULT_MAX_INITIAL_BITRATE;
        public static final int DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS;
        public static final int DEFAULT_MIN_DURATION_TO_RETAIN_AFTER_DISCARD_MS;
        private final float bandwidthFraction;
        private final BandwidthMeter bandwidthMeter;
        private final long maxDurationForQualityDecreaseUs;
        private final int maxInitialBitrate;
        private final long minDurationForQualityIncreaseUs;
        private final long minDurationToRetainAfterDiscardUs;

        public AdaptiveEvaluator(BandwidthMeter bandwidthMeter0) {
            this(bandwidthMeter0, 800000, 10000, 25000, 25000, 0.75f);
        }

        public AdaptiveEvaluator(BandwidthMeter bandwidthMeter0, int v, int v1, int v2, int v3, float f) {
        }

        private Format determineIdealFormat(Format[] arr_format, long v) {
        }

        @Override  // com.google.android.exoplayer.chunk.FormatEvaluator
        public void disable() {
        }

        @Override  // com.google.android.exoplayer.chunk.FormatEvaluator
        public void enable() {
        }

        @Override  // com.google.android.exoplayer.chunk.FormatEvaluator
        public void evaluate(List list0, long v, Format[] arr_format, Evaluation formatEvaluator$Evaluation0) {
        }
    }

    public static final class Evaluation {
        public Format format;
        public int queueSize;
        public int trigger;

        public Evaluation() {
            this.trigger = 1;
        }
    }

    public static final class FixedEvaluator implements FormatEvaluator {
        @Override  // com.google.android.exoplayer.chunk.FormatEvaluator
        public void disable() {
        }

        @Override  // com.google.android.exoplayer.chunk.FormatEvaluator
        public void enable() {
        }

        @Override  // com.google.android.exoplayer.chunk.FormatEvaluator
        public void evaluate(List list0, long v, Format[] arr_format, Evaluation formatEvaluator$Evaluation0) {
        }
    }

    public static final class RandomEvaluator implements FormatEvaluator {
        private final Random random;

        public RandomEvaluator() {
        }

        public RandomEvaluator(int v) {
            this.random = new Random(((long)v));
        }

        @Override  // com.google.android.exoplayer.chunk.FormatEvaluator
        public void disable() {
        }

        @Override  // com.google.android.exoplayer.chunk.FormatEvaluator
        public void enable() {
        }

        @Override  // com.google.android.exoplayer.chunk.FormatEvaluator
        public void evaluate(List list0, long v, Format[] arr_format, Evaluation formatEvaluator$Evaluation0) {
            Format format0 = arr_format[this.random.nextInt(arr_format.length)];
            if(formatEvaluator$Evaluation0.format != null && !formatEvaluator$Evaluation0.format.equals(format0)) {
                formatEvaluator$Evaluation0.trigger = 3;
            }
            formatEvaluator$Evaluation0.format = format0;
        }
    }

    void disable();

    void enable();

    void evaluate(List arg1, long arg2, Format[] arg3, Evaluation arg4);
}

