package com.dji.industry.pilot.utils;

import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.LensIndex;
import dji.common.camera.CameraVideoStreamSource;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.KeyManager;

public class CameraUtils {
    private static String gCW;

    static {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
        return settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610DualLight || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610TripleLight;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
        return settingsDefinitions$CameraType0 != CameraType.DJICameraTypeTau336 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeTau640 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC1705 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC2403 && settingsDefinitions$CameraType0 != CameraType.DJIPayloadCamera && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeTP1810;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0) {
    }

    public static CameraIndex ae(CameraIndex cameraIndex0) {
        if(cameraIndex0 != null && (CommonUtil.isGD610Camera(cameraIndex0.value())) && KeyManager.getInstance() != null && cameraIndex0 != CameraIndex.CAMERA_2 && cameraIndex0 != CameraIndex.FPV && cameraIndex0 != CameraIndex.CAMERA_3 && cameraIndex0 != CameraIndex.UNKNOWN) {
            CameraKey cameraKey0 = CameraKey.create("CameraVideoStreamSource", 3);
            CameraVideoStreamSource cameraVideoStreamSource0 = (CameraVideoStreamSource)KeyManager.getInstance().getValue(cameraKey0);
            if(cameraVideoStreamSource0 == CameraVideoStreamSource.WIDE) {
                return CameraIndex.CAMERA_SLAVE;
            }
            if(cameraVideoStreamSource0 == CameraVideoStreamSource.ZOOM) {
                return CameraIndex.CAMERA_1;
            }
            return cameraVideoStreamSource0 == CameraVideoStreamSource.INFRARED_THERMAL ? CameraIndex.CAMERA_XT2 : cameraIndex0;
        }
        return cameraIndex0;
    }

    public static String aq(int v, int v1) {
    }

    public static float ar(int v, int v1) {
    }

    public static boolean isDualLightCamera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isXT2Camera(CameraType settingsDefinitions$CameraType0) {
    }

    public static void lV(String s) {
        CameraUtils.gCW = s;
    }

    public static String wM(int v) {
    }

    public static boolean wN(int v) {
    }

    public static boolean wO(int v) {
    }

    public static boolean wP(int v) {
    }

    public static boolean wQ(int v) {
    }

    public static boolean wR(int v) {
        return (CommonUtil.isGD610Camera(v)) && CommonUtil.getCurrentLensIndex(v) == CommonUtil.getIrLensIndex(v);
    }

    public static boolean wS(int v) {
    }

    public static boolean wT(int v) {
    }

    public static int wU(int v) {
    }

    public static LensIndex wV(int v) {
    }

    public static boolean wW(int v) {
    }

    public static boolean wX(int v) {
    }

    public static boolean wY(int v) {
    }

    public static boolean wZ(int v) {
    }

    public static boolean xa(int v) {
    }

    public static boolean xb(int v) {
    }

    public static boolean xc(int v) {
    }

    public static String xd(int v) {
        switch(v) {
            case 0: {
                return "Ⅰ";
            }
            case 1: {
                return "Ⅱ";
            }
            default: {
                return "Ⅲ";
            }
        }
    }

    class com.dji.industry.pilot.utils.CameraUtils.1 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;
        static final int[] gCX;

        static {
        }
    }

}

