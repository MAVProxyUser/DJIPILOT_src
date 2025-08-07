package com.dji.industry.pilot.pano.util;

import android.opengl.GLES30;

public class GLUtils {
    private static final String TAG;
    public static final String gbf;

    public static int Wwwwwwwww(int v, String s) {
    }

    public static int Wwwwwwwwww(int v, String s) {
    }

    public static void kE(String s) {
        String s1;
        while(true) {
            int v = GLES30.glGetError();
            if(v == 0) {
                return;
            }
            switch(v) {
                case 0x500: {
                    s1 = "INVALID_ENUM";
                    break;
                }
                case 0x501: {
                    s1 = "INVALID_VALUE";
                    break;
                }
                case 0x502: {
                    s1 = "INVALID_OPERATION";
                    break;
                }
                case 0x505: {
                    s1 = "OUT_OF_MEMORY";
                    break;
                }
                case 0x506: {
                    s1 = "INVALID_FRAMEBUFFER_OPERATION";
                    break;
                }
                default: {
                    s1 = String.valueOf(v);
                }
            }
            GLUtils.loge((s + ": glError " + s1));
        }
    }

    public static void logd(String s) {
    }

    public static void loge(String s) {
    }

    public static void logw(String s) {
    }
}

