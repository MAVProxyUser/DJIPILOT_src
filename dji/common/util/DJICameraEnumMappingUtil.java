package dji.common.util;

import dji.common.camera.CameraSSDVideoLicense;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.VideoFrameRate;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.midware.data.model.P3.DataCameraGetPushRawParams.RawMode;
import dji.midware.data.model.P3.DataCameraSetVOutParams.LCDFormat;

public class DJICameraEnumMappingUtil {
    public static VideoResolution getAvailableSDResolutionFromSSD(ResolutionAndFrameRate resolutionAndFrameRate0, ResolutionAndFrameRate[] arr_resolutionAndFrameRate) {
        if(arr_resolutionAndFrameRate != null && arr_resolutionAndFrameRate.length != 0) {
            VideoResolution settingsDefinitions$VideoResolution0 = null;
            for(int v = 0; v < arr_resolutionAndFrameRate.length; ++v) {
                ResolutionAndFrameRate resolutionAndFrameRate1 = arr_resolutionAndFrameRate[v];
                if(resolutionAndFrameRate1.equals(resolutionAndFrameRate0)) {
                    return resolutionAndFrameRate0.getResolution();
                }
                if((resolutionAndFrameRate1.getFrameRate().equals(resolutionAndFrameRate0.getFrameRate())) && resolutionAndFrameRate1.getResolution().ratio() == resolutionAndFrameRate0.getResolution().ratio()) {
                    if(settingsDefinitions$VideoResolution0 == null) {
                        settingsDefinitions$VideoResolution0 = resolutionAndFrameRate1.getResolution();
                    }
                    else if(settingsDefinitions$VideoResolution0.cmdValue() < resolutionAndFrameRate1.getResolution().cmdValue()) {
                        settingsDefinitions$VideoResolution0 = resolutionAndFrameRate1.getResolution();
                    }
                }
            }
            return settingsDefinitions$VideoResolution0;
        }
        return resolutionAndFrameRate0.getResolution();
    }

    public static int getFrameRateProtocolValue(VideoFrameRate settingsDefinitions$VideoFrameRate0) {
    }

    public static RawMode getRAWModeFromSDKLicense(CameraSSDVideoLicense cameraSSDVideoLicense0) {
    }

    public static int getResolutionProtocolValue(VideoResolution settingsDefinitions$VideoResolution0) {
    }

    public static CameraSSDVideoLicense getSDKLicenseFromRAWMode(RawMode dataCameraGetPushRawParams$RawMode0) {
    }

    public static VideoFrameRate mapProtocolToFrameRate(int v) {
    }

    public static VideoResolution mapProtocolToResolution(int v) {
    }

    public static LCDFormat mapProtocolToSecondOutputFormat(int v) {
        switch(v) {
            case 2: {
                return LCDFormat.HD_FORMAT;
            }
            case 3: {
                return LCDFormat.AUTO_GLASS_CONNECTED;
            }
            default: {
                return LCDFormat.AUTO_NO_GLASS_CONNECTED;
            }
        }
    }

    public static int mapSecondOutputFormatToProtocol(LCDFormat dataCameraSetVOutParams$LCDFormat0) {
    }

    public static ResolutionAndFrameRate wrapResolutionAndFrameRate(int v, int v1) {
    }

    public static ResolutionAndFrameRate wrapResolutionAndFrameRate(int v, int v1, int v2) {
    }

    class dji.common.util.DJICameraEnumMappingUtil.1 {
        static final int[] $SwitchMap$dji$common$camera$CameraSSDVideoLicense;
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataCameraGetPushRawParams$RawMode;
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataCameraSetVOutParams$LCDFormat;

        static {
        }
    }

}

