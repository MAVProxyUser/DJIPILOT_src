package com.google.android.exoplayer.util;

import com.google.android.exoplayer.MediaFormat;
import java.nio.ByteBuffer;

public final class Ac3Util {
    private static final int AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT;
    private static final int AUDIO_SAMPLES_PER_AUDIO_BLOCK;
    private static final int[] BITRATE_BY_HALF_FRMSIZECOD;
    private static final int[] BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD;
    private static final int[] CHANNEL_COUNT_BY_ACMOD;
    private static final int[] SAMPLE_RATE_BY_FSCOD;
    private static final int[] SAMPLE_RATE_BY_FSCOD2;
    private static final int[] SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1;

    static {
        Ac3Util.BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = new int[]{1, 2, 3, 6};
        Ac3Util.SAMPLE_RATE_BY_FSCOD = new int[]{48000, 44100, 32000};
        Ac3Util.SAMPLE_RATE_BY_FSCOD2 = new int[]{24000, 22050, 16000};
        Ac3Util.CHANNEL_COUNT_BY_ACMOD = new int[]{2, 1, 2, 3, 3, 4, 4, 5};
        Ac3Util.BITRATE_BY_HALF_FRMSIZECOD = new int[]{0x20, 40, 0x30, 56, 0x40, 80, 0x60, 0x70, 0x80, 0xA0, 0xC0, 0xE0, 0x100, 320, 0x180, 0x1C0, 0x200, 0x240, 640};
        Ac3Util.SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1 = new int[]{69, 87, 104, 0x79, 0x8B, 0xAE, 0xD0, 0xF3, 278, 348, 417, 487, 557, 696, 835, 0x3CF, 0x45A, 0x4E5, 0x571};
    }

    public static int getAc3SyncframeAudioSampleCount() {
    }

    private static int getAc3SyncframeSize(int v, int v1) {
    }

    public static MediaFormat parseAc3AnnexFFormat(ParsableByteArray parsableByteArray0, String s, long v, String s1) {
    }

    public static MediaFormat parseAc3SyncframeFormat(ParsableBitArray parsableBitArray0, String s, long v, String s1) {
    }

    public static int parseAc3SyncframeSize(byte[] arr_b) {
    }

    public static MediaFormat parseEAc3AnnexFFormat(ParsableByteArray parsableByteArray0, String s, long v, String s1) {
    }

    public static int parseEAc3SyncframeAudioSampleCount(ByteBuffer byteBuffer0) {
    }

    public static int parseEAc3SyncframeAudioSampleCount(byte[] arr_b) {
    }

    public static int parseEAc3SyncframeSize(byte[] arr_b) {
    }

    public static MediaFormat parseEac3SyncframeFormat(ParsableBitArray parsableBitArray0, String s, long v, String s1) {
    }
}

