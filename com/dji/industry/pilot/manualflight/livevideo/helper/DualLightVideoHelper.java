package com.dji.industry.pilot.manualflight.livevideo.helper;

import android.graphics.Point;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalLensFocalLength;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalProfile;
import com.dji.industry.pilot.domain.model.CameraSetting.ThermalResolution;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;

public class DualLightVideoHelper {
    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalProfile cameraSetting$ThermalProfile0) {
    }

    public static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CameraType settingsDefinitions$CameraType0) {
    }

    public static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalProfile cameraSetting$ThermalProfile0, int v, CameraType settingsDefinitions$CameraType0) {
        ThermalResolution cameraSetting$ThermalResolution0 = ThermalResolution.UNKNOWN;
        ThermalLensFocalLength cameraSetting$ThermalLensFocalLength0 = ThermalLensFocalLength.UNKNOWN;
        if(cameraSetting$ThermalProfile0 != null) {
            cameraSetting$ThermalResolution0 = cameraSetting$ThermalProfile0.aoX();
            cameraSetting$ThermalLensFocalLength0 = cameraSetting$ThermalProfile0.aoZ();
        }
        LogUtil.d(("resolution: " + cameraSetting$ThermalResolution0 + " lensFocalLength: " + cameraSetting$ThermalLensFocalLength0), new Object[0]);
        if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610TripleLight) {
            if(v == CameraMode.SHOOT_PHOTO.value()) {
                return new Point(0x5A0, 0x240);
            }
            return v == CameraMode.RECORD_VIDEO.value() ? new Point(0x780, 0x300) : new Point(0, 0);
        }
        if(cameraSetting$ThermalResolution0 == ThermalResolution.RESOLUTION_336x256 && cameraSetting$ThermalLensFocalLength0 == ThermalLensFocalLength.LENGTH_9_MM) {
            if(v == CameraMode.SHOOT_PHOTO.value()) {
                return new Point(0x40C, 720);
            }
            return v == CameraMode.RECORD_VIDEO.value() ? new Point(0x3E0, 720) : new Point(0, 0);
        }
        if(cameraSetting$ThermalResolution0 == ThermalResolution.RESOLUTION_640x512 && cameraSetting$ThermalLensFocalLength0 == ThermalLensFocalLength.LENGTH_19_MM) {
            if(v == CameraMode.SHOOT_PHOTO.value()) {
                return new Point(0x460, 720);
            }
            return v == CameraMode.RECORD_VIDEO.value() ? new Point(1076, 604) : new Point(0, 0);
        }
        if(cameraSetting$ThermalResolution0 == ThermalResolution.RESOLUTION_640x512 && cameraSetting$ThermalLensFocalLength0 == ThermalLensFocalLength.LENGTH_13_MM) {
            if(v == CameraMode.SHOOT_PHOTO.value()) {
                return new Point(0x300, 0x240);
            }
            return v == CameraMode.RECORD_VIDEO.value() ? new Point(0x2E0, 412) : new Point(0, 0);
        }
        if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeWM247) {
            if(v == CameraMode.RECORD_VIDEO.value()) {
                return new Point(0x500, 0x200);
            }
            return v == CameraMode.SHOOT_PHOTO.value() ? new Point(960, 0x180) : new Point(0, 0);
        }
        return new Point(0, 0);
    }
}

