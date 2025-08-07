package dji.ui.utils;

import android.content.Context;
import dji.common.airlink.WiFiFrequencyBand;
import dji.common.camera.SettingsDefinitions.Aperture;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.common.camera.SettingsDefinitions.VideoFrameRate;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.common.error.DJIError;
import dji.keysdk.callback.ActionCallback;
import dji.ui.model.CameraSettingModel.Product;

public class CameraUtil {
    private static final String mSg;
    private static final String mSh;
    private static final String mSi;
    private static final String mSj;
    private static final String mSk;
    private static final String mSl;
    private static final String mSo;
    private static final String mSp;
    private static final String mSq;
    private static final String mSr;
    private static final String mSs;
    private static final String mSt;
    private static final String mSu;
    private static final String mSv;
    private static final String mSw;
    private static final String mSx;

    public static Product Il(int v, int v1, int v2) {
    }

    public static boolean Vl(int v) {
    }

    public static boolean Wwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Aperture settingsDefinitions$Aperture0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureCompensation settingsDefinitions$ExposureCompensation0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoResolution settingsDefinitions$VideoResolution0) {
        if(settingsDefinitions$VideoResolution0 != null) {
            switch(dji.ui.utils.CameraUtil.2.gQU[settingsDefinitions$VideoResolution0.ordinal()]) {
                case 1: {
                    return "480P";
                }
                case 2: {
                    return "512P";
                }
                case 3: {
                    return "720P";
                }
                case 4: {
                    return "1080P";
                }
                case 5: 
                case 6: {
                    return "2.7K";
                }
                case 7: 
                case 8: 
                case 9: {
                    return "4K";
                }
                case 10: 
                case 11: {
                    return "4.5K";
                }
                case 12: {
                    return "5K";
                }
                default: {
                    return "Unknown";
                }
            }
            return "5K";
        }
        return "Null";
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFrameRate settingsDefinitions$VideoFrameRate0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WiFiFrequencyBand wiFiFrequencyBand0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShutterSpeed settingsDefinitions$ShutterSpeed0) {
    }

    public static String dB(int v, int v1) {
    }

    public static void dj(Context context0) {

        final class dji.ui.utils.CameraUtil.1 implements ActionCallback {
            final Context val$context;

            dji.ui.utils.CameraUtil.1(Context context0) {
                this.val$context = context0;
                super();
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    class dji.ui.utils.CameraUtil.2 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;
        static final int[] gQU;

        static {
        }
    }

}

