package com.google.android.exoplayer.util;

public final class MpegAudioHeader {
    private static final int[] BITRATE_V1_L1;
    private static final int[] BITRATE_V1_L2;
    private static final int[] BITRATE_V1_L3;
    private static final int[] BITRATE_V2;
    private static final int[] BITRATE_V2_L1;
    public static final int MAX_FRAME_SIZE_BYTES;
    private static final String[] MIME_TYPE_BY_LAYER;
    private static final int[] SAMPLING_RATE_V1;
    public int bitrate;
    public int channels;
    public int frameSize;
    public String mimeType;
    public int sampleRate;
    public int samplesPerFrame;
    public int version;

    static {
    }

    public static int getFrameSize(int v) {
        int v7;
        if((v & 0xFFE00000) != 0xFFE00000) {
            return -1;
        }
        int v1 = v >>> 19 & 3;
        if(v1 == 1) {
            return -1;
        }
        int v2 = v >>> 17 & 3;
        if(v2 == 0) {
            return -1;
        }
        int v3 = v >>> 12 & 15;
        switch(v3) {
            case 0: 
            case 15: {
                return -1;
            }
            default: {
                int v4 = v >>> 10 & 3;
                if(v4 == 3) {
                    return -1;
                }
                int v5 = MpegAudioHeader.SAMPLING_RATE_V1[v4];
                if(v1 == 2) {
                    v5 /= 2;
                }
                else if(v1 == 0) {
                    v5 /= 4;
                }
                int v6 = v >>> 9 & 1;
                if(v2 == 3) {
                    return v1 == 3 ? (MpegAudioHeader.BITRATE_V1_L1[v3 - 1] * 12000 / v5 + v6) * 4 : (MpegAudioHeader.BITRATE_V2_L1[v3 - 1] * 12000 / v5 + v6) * 4;
                }
                if(v1 != 3) {
                    v7 = MpegAudioHeader.BITRATE_V2[v3 - 1];
                }
                else if(v2 == 2) {
                    v7 = MpegAudioHeader.BITRATE_V1_L2[v3 - 1];
                }
                else {
                    v7 = MpegAudioHeader.BITRATE_V1_L3[v3 - 1];
                }
                int v8 = 144000;
                if(v1 == 3) {
                    return v7 * 144000 / v5 + v6;
                }
                if(v2 == 1) {
                    v8 = 72000;
                }
                return v8 * v7 / v5 + v6;
            }
        }
    }

    public static boolean populateHeader(int v, MpegAudioHeader mpegAudioHeader0) {
    }

    private void setValues(int v, String s, int v1, int v2, int v3, int v4, int v5) {
    }
}

