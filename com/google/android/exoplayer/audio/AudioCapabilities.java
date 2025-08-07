package com.google.android.exoplayer.audio;

import android.content.Context;
import android.content.Intent;
import java.util.Arrays;

public final class AudioCapabilities {
    public static final AudioCapabilities DEFAULT_AUDIO_CAPABILITIES;
    private final int maxChannelCount;
    private final int[] supportedEncodings;

    static {
        AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES = new AudioCapabilities(new int[]{2}, 2);
    }

    AudioCapabilities(int[] arr_v, int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static AudioCapabilities getCapabilities(Context context0) {
    }

    static AudioCapabilities getCapabilities(Intent intent0) {
    }

    public int getMaxChannelCount() {
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.supportedEncodings) * 0x1F;
        return this.maxChannelCount + v;
    }

    public boolean supportsEncoding(int v) {
        return Arrays.binarySearch(this.supportedEncodings, v) >= 0;
    }

    @Override
    public String toString() {
    }
}

