package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdCamera extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType CameraTopMode;
        public static final enum CmdIdType ControlTransCode;
        public static final enum CmdIdType DeletePhoto;
        public static final enum CmdIdType DragGesture;
        public static final enum CmdIdType ERROR;
        public static final enum CmdIdType ExpansionCmd;
        public static final enum CmdIdType FormatRawSSD;
        public static final enum CmdIdType FormatSDCard;
        public static final enum CmdIdType FormatSSD;
        public static final enum CmdIdType GetAEBParams;
        public static final enum CmdIdType GetAELock;
        public static final enum CmdIdType GetAEUnlockMode;
        public static final enum CmdIdType GetAntiFlicker;
        public static final enum CmdIdType GetAperture;
        public static final enum CmdIdType GetAudioParam;
        public static final enum CmdIdType GetCalibrationControl;
        public static final enum CmdIdType GetCameraRotationMode;
        public static final enum CmdIdType GetCapabilityRange;
        public static final enum CmdIdType GetCaptureRecordingStreams;
        public static final enum CmdIdType GetContinuous;
        public static final enum CmdIdType GetContrast;
        public static final enum CmdIdType GetDefogEnabled;
        public static final enum CmdIdType GetDigitalFilter;
        public static final enum CmdIdType GetExposureCompensation;
        public static final enum CmdIdType GetExposureMode;
        public static final enum CmdIdType GetFileIndexMode;
        public static final enum CmdIdType GetFileParams;
        public static final enum CmdIdType GetFocusInfinite;
        public static final enum CmdIdType GetFocusMode;
        public static final enum CmdIdType GetForeArmLed;
        public static final enum CmdIdType GetImageFormat;
        public static final enum CmdIdType GetImageQuality;
        public static final enum CmdIdType GetImageSize;
        public static final enum CmdIdType GetIso;
        public static final enum CmdIdType GetMCTF;
        public static final enum CmdIdType GetMechanicalShutter;
        public static final enum CmdIdType GetMetering;
        public static final enum CmdIdType GetMeteringArea;
        public static final enum CmdIdType GetMode;
        public static final enum CmdIdType GetPanoFileParams;
        public static final enum CmdIdType GetParamName;
        public static final enum CmdIdType GetPhotoMode;
        public static final enum CmdIdType GetPushChart;
        public static final enum CmdIdType GetPushChartParams;
        public static final enum CmdIdType GetPushCurPanoFileName;
        public static final enum CmdIdType GetPushDFCInfo;
        public static final enum CmdIdType GetPushExpansionInfo;
        public static final enum CmdIdType GetPushFovParam;
        public static final enum CmdIdType GetPushPlayBackParams;
        public static final enum CmdIdType GetPushPrepareOpenFan;
        public static final enum CmdIdType GetPushRawNewParam;
        public static final enum CmdIdType GetPushRawParams;
        public static final enum CmdIdType GetPushRecordingName;
        public static final enum CmdIdType GetPushShotInfo;
        public static final enum CmdIdType GetPushShotParams;
        public static final enum CmdIdType GetPushStateInfo;
        public static final enum CmdIdType GetPushStorageInfo;
        public static final enum CmdIdType GetPushTapZoom;
        public static final enum CmdIdType GetPushTauParam;
        public static final enum CmdIdType GetPushTimelapseParms;
        public static final enum CmdIdType GetPushTrackingStatus;
        public static final enum CmdIdType GetQuickPlayBack;
        public static final enum CmdIdType GetRawVideoFormat;
        public static final enum CmdIdType GetRecordFan;
        public static final enum CmdIdType GetSDCardParams;
        public static final enum CmdIdType GetSSDVideoFormat;
        public static final enum CmdIdType GetSSensorId;
        public static final enum CmdIdType GetSaturation;
        public static final enum CmdIdType GetSaveOrigPhoto;
        public static final enum CmdIdType GetSceneMode;
        public static final enum CmdIdType GetSharpe;
        public static final enum CmdIdType GetShotInfo;
        public static final enum CmdIdType GetShutterSpeed;
        public static final enum CmdIdType GetStandard;
        public static final enum CmdIdType GetStateInfo;
        public static final enum CmdIdType GetSuperResolutionStateInfo;
        public static final enum CmdIdType GetTapZoom;
        public static final enum CmdIdType GetTimeParams;
        public static final enum CmdIdType GetTonal;
        public static final enum CmdIdType GetTrackingParms;
        public static final enum CmdIdType GetUSB;
        public static final enum CmdIdType GetUserCustomInfo;
        public static final enum CmdIdType GetVOutParams;
        public static final enum CmdIdType GetVideoCaption;
        public static final enum CmdIdType GetVideoContrastEnhance;
        public static final enum CmdIdType GetVideoEncode;
        public static final enum CmdIdType GetVideoFormat;
        public static final enum CmdIdType GetVideoParams;
        public static final enum CmdIdType GetVideoQuality;
        public static final enum CmdIdType GetVideoRecordMode;
        public static final enum CmdIdType GetVideoStoreFormat;
        public static final enum CmdIdType GetWhiteBalance;
        public static final enum CmdIdType GetWhiteBalanceArea;
        public static final enum CmdIdType IRCEnable;
        public static final enum CmdIdType LoadParams;
        public static final enum CmdIdType MFDemarcate;
        public static final enum CmdIdType NDVIInformation;
        public static final enum CmdIdType OptStorageCfg;
        public static final enum CmdIdType ParamsOption;
        public static final enum CmdIdType RequestIFrame;
        public static final enum CmdIdType ResponseRc;
        public static final enum CmdIdType SaveParams;
        public static final enum CmdIdType ScaleGesture;
        public static final enum CmdIdType SetAEBParms;
        public static final enum CmdIdType SetAELock;
        public static final enum CmdIdType SetAEUnlockMode;
        public static final enum CmdIdType SetAntiFlicker;
        public static final enum CmdIdType SetAperture;
        public static final enum CmdIdType SetAudioParma;
        public static final enum CmdIdType SetCalibrationControl;
        public static final enum CmdIdType SetCameraRotationMode;
        public static final enum CmdIdType SetCameraVideoStreamSource;
        public static final enum CmdIdType SetCaptureRecordingStreams;
        public static final enum CmdIdType SetContinuous;
        public static final enum CmdIdType SetContrast;
        public static final enum CmdIdType SetDate;
        public static final enum CmdIdType SetDefogEnabled;
        public static final enum CmdIdType SetDigitalFilter;
        public static final enum CmdIdType SetDustReductionState;
        public static final enum CmdIdType SetExposureCompensation;
        public static final enum CmdIdType SetExposureMode;
        public static final enum CmdIdType SetFileIndexMode;
        public static final enum CmdIdType SetFileStar;
        public static final enum CmdIdType SetFocusAid;
        public static final enum CmdIdType SetFocusArea;
        public static final enum CmdIdType SetFocusDistance;
        public static final enum CmdIdType SetFocusInfinite;
        public static final enum CmdIdType SetFocusMode;
        public static final enum CmdIdType SetFocusParam;
        public static final enum CmdIdType SetFocusStroke;
        public static final enum CmdIdType SetFocusWindow;
        public static final enum CmdIdType SetForeArmLed;
        public static final enum CmdIdType SetGetLiveViewType;
        public static final enum CmdIdType SetGetStoragePhotoCameras;
        public static final enum CmdIdType SetHeart;
        public static final enum CmdIdType SetImageFormat;
        public static final enum CmdIdType SetImageQuality;
        public static final enum CmdIdType SetImageSize;
        public static final enum CmdIdType SetIris;
        public static final enum CmdIdType SetIso;
        public static final enum CmdIdType SetLockGimbalWhenShot;
        public static final enum CmdIdType SetLogMode;
        public static final enum CmdIdType SetMCTF;
        public static final enum CmdIdType SetMechanicalShutter;
        public static final enum CmdIdType SetMetering;
        public static final enum CmdIdType SetMeteringArea;
        public static final enum CmdIdType SetMode;
        public static final enum CmdIdType SetNDFilter;
        public static final enum CmdIdType SetOpticsZoom;
        public static final enum CmdIdType SetPanoMode;
        public static final enum CmdIdType SetParamName;
        public static final enum CmdIdType SetPhoto;
        public static final enum CmdIdType SetPhotoMode;
        public static final enum CmdIdType SetPushChart;
        public static final enum CmdIdType SetQuickPlayBack;
        public static final enum CmdIdType SetRawEquipInfo;
        public static final enum CmdIdType SetRawNewParam;
        public static final enum CmdIdType SetRawVideoFormat;
        public static final enum CmdIdType SetRecord;
        public static final enum CmdIdType SetRecordFan;
        public static final enum CmdIdType SetSSDRawVideoDigitalFilter;
        public static final enum CmdIdType SetSSDVideoFormat;
        public static final enum CmdIdType SetSaturation;
        public static final enum CmdIdType SetSaveOrigPhoto;
        public static final enum CmdIdType SetSceneMode;
        public static final enum CmdIdType SetSharpe;
        public static final enum CmdIdType SetShutterSpeed;
        public static final enum CmdIdType SetStandard;
        public static final enum CmdIdType SetSuperResolutionArea;
        public static final enum CmdIdType SetTapZoom;
        public static final enum CmdIdType SetTapZoomTarget;
        public static final enum CmdIdType SetTimeParams;
        public static final enum CmdIdType SetTonal;
        public static final enum CmdIdType SetTrackingParms;
        public static final enum CmdIdType SetUserCustomInfo;
        public static final enum CmdIdType SetVOutParams;
        public static final enum CmdIdType SetVideoCaption;
        public static final enum CmdIdType SetVideoContrastEnhance;
        public static final enum CmdIdType SetVideoEncode;
        public static final enum CmdIdType SetVideoFormat;
        public static final enum CmdIdType SetVideoQuality;
        public static final enum CmdIdType SetVideoRecordMode;
        public static final enum CmdIdType SetVideoStoreFormat;
        public static final enum CmdIdType SetVideoSync;
        public static final enum CmdIdType SetWhiteBalance;
        public static final enum CmdIdType SetWhiteBalanceArea;
        public static final enum CmdIdType SetZoomParams;
        public static final enum CmdIdType SingleChoice;
        public static final enum CmdIdType SwitchUSB;
        public static final enum CmdIdType TauParam;
        public static final enum CmdIdType VideoControl;
        public static final enum CmdIdType VirtualKey;
        public static final enum CmdIdType Watermark;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isMix;
        private static CmdIdType[] kcW;
        private static final CmdIdType[] kcX;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, boolean z1, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public DataBase getDataBase() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public Class getDataModel() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isBlock() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
        }

        public static CmdIdType valueOf(String s) {
        }

        public static CmdIdType[] values() {
            return (CmdIdType[])CmdIdType.kcX.clone();
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
    }

    public String cr(int v, int v1) {
        return DataUtil.getDataModelName(DeviceType.find(v).toString(), CmdIdType.find(v1).toString());
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
        return CmdIdType.values();
    }
}

