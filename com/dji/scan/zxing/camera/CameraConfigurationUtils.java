package com.dji.scan.zxing.camera;

import android.hardware.Camera.Parameters;
import android.util.Log;
import com.dji.scan.qr.camera.CameraSettings.FocusMode;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;

public final class CameraConfigurationUtils {
    private static final Pattern SEMICOLON;
    private static final String TAG;
    private static final float hnq;
    private static final float hnr;
    private static final int hns;
    private static final int hnt;
    private static final int hnu;

    static {
        CameraConfigurationUtils.SEMICOLON = Pattern.compile(";");
    }

    public static String Illllllllllllllllll(CharSequence charSequence0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0) {
        if(camera$Parameters0.isVideoStabilizationSupported()) {
            if(camera$Parameters0.getVideoStabilization()) {
                Log.i("CameraConfiguration", "Video stabilization already enabled");
                return;
            }
            Log.i("CameraConfiguration", "Enabling video stabilization...");
            camera$Parameters0.setVideoStabilization(true);
            return;
        }
        Log.i("CameraConfiguration", "This device does not support video stabilization");
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0) {
        if(camera$Parameters0.getMaxNumMeteringAreas() > 0) {
            Log.i("CameraConfiguration", "Old metering areas: " + camera$Parameters0.getMeteringAreas());
            List list0 = CameraConfigurationUtils.zh(400);
            Log.i("CameraConfiguration", "Setting metering area to : " + CameraConfigurationUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0));
            camera$Parameters0.setMeteringAreas(list0);
            return;
        }
        Log.i("CameraConfiguration", "Device does not support metering areas");
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0) {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0, double f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0, boolean z) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Collection collection0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0, double f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0, int v, int v1) {
        List list0 = camera$Parameters0.getSupportedPreviewFpsRange();
        Log.i("CameraConfiguration", "Supported FPS ranges: " + CameraConfigurationUtils.Wwwwwwwwwwwwwwwwwwwwwwwww(list0));
        if(list0 != null && !list0.isEmpty()) {
            int[] arr_v = null;
            for(Object object0: list0) {
                int[] arr_v1 = (int[])object0;
                if(arr_v1[0] < v * 1000 || arr_v1[1] > v1 * 1000) {
                    continue;
                }
                arr_v = arr_v1;
                break;
            }
            if(arr_v == null) {
                Log.i("CameraConfiguration", "No suitable FPS range?");
                return;
            }
            int[] arr_v2 = new int[2];
            camera$Parameters0.getPreviewFpsRange(arr_v2);
            if(Arrays.equals(arr_v2, arr_v)) {
                Log.i("CameraConfiguration", "FPS range already set to " + Arrays.toString(arr_v));
                return;
            }
            Log.i("CameraConfiguration", "Setting FPS range to " + Arrays.toString(arr_v));
            camera$Parameters0.setPreviewFpsRange(arr_v[0], arr_v[1]);
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0, FocusMode cameraSettings$FocusMode0, boolean z) {
        String s;
        List list0 = camera$Parameters0.getSupportedFocusModes();
        if((z) || cameraSettings$FocusMode0 == FocusMode.AUTO) {
            s = CameraConfigurationUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("focus mode", list0, new String[]{"auto"});
        }
        else if(cameraSettings$FocusMode0 == FocusMode.CONTINUOUS) {
            s = CameraConfigurationUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("focus mode", list0, new String[]{"continuous-picture", "continuous-video", "auto"});
        }
        else if(cameraSettings$FocusMode0 == FocusMode.INFINITY) {
            s = CameraConfigurationUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("focus mode", list0, new String[]{"infinity"});
        }
        else if(cameraSettings$FocusMode0 == FocusMode.MACRO) {
            s = CameraConfigurationUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("focus mode", list0, new String[]{"macro"});
        }
        else {
            s = null;
        }
        if(!z && s == null) {
            s = CameraConfigurationUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("focus mode", list0, new String[]{"macro", "edof"});
        }
        if(s != null) {
            if(s.equals(camera$Parameters0.getFocusMode())) {
                Log.i("CameraConfiguration", "Focus mode already set to " + s);
                return;
            }
            camera$Parameters0.setFocusMode(s);
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0, boolean z) {
    }

    private static List zh(int v) {
    }
}

