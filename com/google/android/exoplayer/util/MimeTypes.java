package com.google.android.exoplayer.util;

public final class MimeTypes {
    public static final String APPLICATION_EIA608;
    public static final String APPLICATION_ID3;
    public static final String APPLICATION_M3U8;
    public static final String APPLICATION_MP4;
    public static final String APPLICATION_MP4VTT;
    public static final String APPLICATION_PGS;
    public static final String APPLICATION_SUBRIP;
    public static final String APPLICATION_TTML;
    public static final String APPLICATION_TX3G;
    public static final String APPLICATION_VOBSUB;
    public static final String APPLICATION_WEBM;
    public static final String AUDIO_AAC;
    public static final String AUDIO_AC3;
    public static final String AUDIO_AMR_NB;
    public static final String AUDIO_AMR_WB;
    public static final String AUDIO_DTS;
    public static final String AUDIO_DTS_EXPRESS;
    public static final String AUDIO_DTS_HD;
    public static final String AUDIO_E_AC3;
    public static final String AUDIO_FLAC;
    public static final String AUDIO_MP4;
    public static final String AUDIO_MPEG;
    public static final String AUDIO_MPEG_L1;
    public static final String AUDIO_MPEG_L2;
    public static final String AUDIO_OPUS;
    public static final String AUDIO_RAW;
    public static final String AUDIO_TRUEHD;
    public static final String AUDIO_UNKNOWN;
    public static final String AUDIO_VORBIS;
    public static final String AUDIO_WEBM;
    public static final String BASE_TYPE_APPLICATION;
    public static final String BASE_TYPE_AUDIO;
    public static final String BASE_TYPE_TEXT;
    public static final String BASE_TYPE_VIDEO;
    public static final String TEXT_UNKNOWN;
    public static final String TEXT_VTT;
    public static final String VIDEO_H263;
    public static final String VIDEO_H264;
    public static final String VIDEO_H265;
    public static final String VIDEO_MP4;
    public static final String VIDEO_MP4V;
    public static final String VIDEO_MPEG2;
    public static final String VIDEO_UNKNOWN;
    public static final String VIDEO_VC1;
    public static final String VIDEO_VP8;
    public static final String VIDEO_VP9;
    public static final String VIDEO_WEBM;

    public static String getAudioMediaMimeType(String s) {
    }

    private static String getTopLevelType(String s) {
    }

    public static String getVideoMediaMimeType(String s) {
        if(s == null) {
            return "video/x-unknown";
        }
        String[] arr_s = s.split(",");
        int v = 0;
        while(v < arr_s.length) {
            String s1 = arr_s[v].trim();
            if(!s1.startsWith("avc1") && !s1.startsWith("avc3")) {
                if(!s1.startsWith("hev1") && !s1.startsWith("hvc1")) {
                    if(s1.startsWith("vp9")) {
                        return "video/x-vnd.on2.vp9";
                    }
                    if(s1.startsWith("vp8")) {
                        return "video/x-vnd.on2.vp8";
                    }
                    ++v;
                    continue;
                }
                return "video/hevc";
            }
            return "video/avc";
        }
        return "video/x-unknown";
    }

    public static boolean isApplication(String s) {
    }

    public static boolean isAudio(String s) {
    }

    public static boolean isText(String s) {
    }

    public static boolean isVideo(String s) {
    }
}

