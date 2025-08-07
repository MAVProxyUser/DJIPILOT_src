package com.google.android.exoplayer;

import com.google.android.exoplayer.util.Util;
import java.util.Arrays;
import java.util.List;

public final class MediaFormat {
    public static final int NO_VALUE;
    public static final long OFFSET_SAMPLE_RELATIVE;
    public final boolean adaptive;
    public final int bitrate;
    public final int channelCount;
    public final long durationUs;
    public final int encoderDelay;
    public final int encoderPadding;
    private android.media.MediaFormat frameworkMediaFormat;
    private int hashCode;
    public final int height;
    public final List initializationData;
    public final String language;
    public final int maxHeight;
    public final int maxInputSize;
    public final int maxWidth;
    public final String mimeType;
    public final float pixelWidthHeightRatio;
    public final int rotationDegrees;
    public final int sampleRate;
    public final long subsampleOffsetUs;
    public final String trackId;
    public final int width;

    MediaFormat(String s, String s1, int v, int v1, long v2, int v3, int v4, int v5, float f, int v6, int v7, String s2, long v8, List list0, boolean z, int v9, int v10, int v11, int v12) {
    }

    public MediaFormat copyAsAdaptive(String s) {
    }

    public MediaFormat copyWithDurationUs(long v) {
    }

    public MediaFormat copyWithFixedTrackInfo(String s, int v, int v1, int v2, String s1) {
    }

    public MediaFormat copyWithGaplessInfo(int v, int v1) {
    }

    public MediaFormat copyWithLanguage(String s) {
    }

    public MediaFormat copyWithMaxInputSize(int v) {
    }

    public MediaFormat copyWithMaxVideoDimensions(int v, int v1) {
    }

    public MediaFormat copyWithSubsampleOffsetUs(long v) {
        return new MediaFormat(this.trackId, this.mimeType, this.bitrate, this.maxInputSize, this.durationUs, this.width, this.height, this.rotationDegrees, this.pixelWidthHeightRatio, this.channelCount, this.sampleRate, this.language, v, this.initializationData, this.adaptive, this.maxWidth, this.maxHeight, this.encoderDelay, this.encoderPadding);
    }

    public static MediaFormat createAudioFormat(String s, String s1, int v, int v1, long v2, int v3, int v4, List list0, String s2) {
        return new MediaFormat(s, s1, v, v1, v2, -1, -1, -1, -1.0f, v3, v4, s2, 0x7FFFFFFFFFFFFFFFL, list0, false, -1, -1, -1, -1);
    }

    public static MediaFormat createFormatForMimeType(String s, String s1, int v, long v1) {
    }

    public static MediaFormat createId3Format() {
    }

    public static MediaFormat createImageFormat(String s, String s1, int v, long v1, List list0, String s2) {
    }

    public static MediaFormat createTextFormat(String s, String s1, int v, long v1, String s2) {
    }

    public static MediaFormat createTextFormat(String s, String s1, int v, long v1, String s2, long v2) {
    }

    public static MediaFormat createVideoFormat(String s, String s1, int v, int v1, long v2, int v3, int v4, List list0) {
        return MediaFormat.createVideoFormat(s, s1, v, v1, v2, v3, v4, list0, -1, -1.0f);
    }

    public static MediaFormat createVideoFormat(String s, String s1, int v, int v1, long v2, int v3, int v4, List list0, int v5, float f) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass() && this.adaptive == ((MediaFormat)object0).adaptive && this.bitrate == ((MediaFormat)object0).bitrate && this.maxInputSize == ((MediaFormat)object0).maxInputSize && this.width == ((MediaFormat)object0).width && this.height == ((MediaFormat)object0).height && this.rotationDegrees == ((MediaFormat)object0).rotationDegrees && this.pixelWidthHeightRatio == ((MediaFormat)object0).pixelWidthHeightRatio && this.maxWidth == ((MediaFormat)object0).maxWidth && this.maxHeight == ((MediaFormat)object0).maxHeight && this.encoderDelay == ((MediaFormat)object0).encoderDelay && this.encoderPadding == ((MediaFormat)object0).encoderPadding && this.channelCount == ((MediaFormat)object0).channelCount && this.sampleRate == ((MediaFormat)object0).sampleRate && (Util.areEqual(this.trackId, ((MediaFormat)object0).trackId)) && (Util.areEqual(this.language, ((MediaFormat)object0).language)) && (Util.areEqual(this.mimeType, ((MediaFormat)object0).mimeType)) && this.initializationData.size() == ((MediaFormat)object0).initializationData.size()) {
            for(int v = 0; v < this.initializationData.size(); ++v) {
                if(!Arrays.equals(((byte[])this.initializationData.get(v)), ((byte[])((MediaFormat)object0).initializationData.get(v)))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final android.media.MediaFormat getFrameworkMediaFormatV16() {
    }

    @Override
    public int hashCode() {
    }

    private static final void maybeSetIntegerV16(android.media.MediaFormat mediaFormat0, String s, int v) {
        if(v != -1) {
            mediaFormat0.setInteger(s, v);
        }
    }

    private static final void maybeSetStringV16(android.media.MediaFormat mediaFormat0, String s, String s1) {
    }

    final void setFrameworkFormatV16(android.media.MediaFormat mediaFormat0) {
    }

    @Override
    public String toString() {
    }
}

