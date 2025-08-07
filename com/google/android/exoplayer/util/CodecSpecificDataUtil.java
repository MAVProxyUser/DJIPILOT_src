package com.google.android.exoplayer.util;

import android.util.Pair;

public final class CodecSpecificDataUtil {
    private static final int AUDIO_OBJECT_TYPE_AAC_LC;
    private static final int AUDIO_OBJECT_TYPE_ER_BSAC;
    private static final int AUDIO_OBJECT_TYPE_PS;
    private static final int AUDIO_OBJECT_TYPE_SBR;
    private static final int AUDIO_SPECIFIC_CONFIG_CHANNEL_CONFIGURATION_INVALID;
    private static final int[] AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE;
    private static final int AUDIO_SPECIFIC_CONFIG_FREQUENCY_INDEX_ARBITRARY;
    private static final int[] AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE;
    private static final byte[] NAL_START_CODE;

    static {
        CodecSpecificDataUtil.NAL_START_CODE = new byte[]{0, 0, 0, 1};
        CodecSpecificDataUtil.AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE = new int[]{96000, 88200, 0xFA00, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
        CodecSpecificDataUtil.AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    }

    public static byte[] buildAacAudioSpecificConfig(int v, int v1) {
    }

    public static byte[] buildAacAudioSpecificConfig(int v, int v1, int v2) {
    }

    public static byte[] buildNalUnit(byte[] arr_b, int v, int v1) {
    }

    private static int findNalStartCode(byte[] arr_b, int v) {
    }

    private static boolean isNalStartCode(byte[] arr_b, int v) {
    }

    public static Pair parseAacAudioSpecificConfig(byte[] arr_b) {
    }

    public static byte[][] splitNalUnits(byte[] arr_b) {
    }
}

