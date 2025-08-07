package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;

public class DataCameraGetPushShotParams extends DJICameraDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FusionType extends Enum {
        private static final FusionType[] $VALUES;
        public static final enum FusionType HYPERLAPSE;
        public static final enum FusionType NONE;
        public static final enum FusionType PANO;
        private int mValue;

        static {
            FusionType.NONE = new FusionType("NONE", 0, 0);
            FusionType.HYPERLAPSE = new FusionType("HYPERLAPSE", 1, 1);
            FusionType.PANO = new FusionType("PANO", 2, 2);
            FusionType.$VALUES = new FusionType[]{FusionType.NONE, FusionType.HYPERLAPSE, FusionType.PANO};
        }

        private FusionType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.mValue == v;
        }

        public static FusionType find(int v) {
            FusionType dataCameraGetPushShotParams$FusionType0 = FusionType.NONE;
            for(int v1 = 0; v1 < FusionType.values().length; ++v1) {
                if(FusionType.values()[v1]._equals(v)) {
                    return FusionType.values()[v1];
                }
            }
            return dataCameraGetPushShotParams$FusionType0;
        }

        public int value() {
        }

        public static FusionType valueOf(String s) {
        }

        public static FusionType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PanoMode extends Enum {
        private static final PanoMode[] $VALUES;
        public static final enum PanoMode Auto180;
        public static final enum PanoMode Auto360;
        public static final enum PanoMode Ball;
        public static final enum PanoMode Manual;
        public static final enum PanoMode OTHER;
        public static final enum PanoMode SECTORIAL;
        public static final enum PanoMode Self;
        public static final enum PanoMode VERTICAL;
        private int data;

        static {
        }

        private PanoMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static PanoMode find(int v) {
        }

        public int value() {
        }

        public static PanoMode valueOf(String s) {
        }

        public static PanoMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RcWheelMode extends Enum {
        private static final RcWheelMode[] $VALUES;
        public static final enum RcWheelMode EV;
        public static final enum RcWheelMode ISO;
        public static final enum RcWheelMode OTHER;
        public static final enum RcWheelMode PALETTE;
        public static final enum RcWheelMode SHUTTER;
        public static final enum RcWheelMode ZOOM;
        private int data;

        static {
        }

        private RcWheelMode(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static RcWheelMode find(int v) {
        }

        public int value() {
        }

        public static RcWheelMode valueOf(String s) {
        }

        public static RcWheelMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoType extends Enum {
        private static final VideoType[] $VALUES;
        public static final enum VideoType HyperLapse;
        public static final enum VideoType Normal;
        public static final enum VideoType OTHER;
        public static final enum VideoType Slow;
        public static final enum VideoType TimeLapse;
        private int data;

        static {
            VideoType.Normal = new VideoType("Normal", 0, 0);
            VideoType.TimeLapse = new VideoType("TimeLapse", 1, 1);
            VideoType.Slow = new VideoType("Slow", 2, 2);
            VideoType.HyperLapse = new VideoType("HyperLapse", 3, 9);
            VideoType.OTHER = new VideoType("OTHER", 4, 0xFF);
            VideoType.$VALUES = new VideoType[]{VideoType.Normal, VideoType.TimeLapse, VideoType.Slow, VideoType.HyperLapse, VideoType.OTHER};
        }

        private VideoType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static VideoType find(int v) {
            VideoType dataCameraGetPushShotParams$VideoType0 = VideoType.OTHER;
            for(int v1 = 0; v1 < VideoType.values().length; ++v1) {
                if(VideoType.values()[v1]._equals(v)) {
                    return VideoType.values()[v1];
                }
            }
            return dataCameraGetPushShotParams$VideoType0;
        }

        public int value() {
        }

        public static VideoType valueOf(String s) {
            return (VideoType)Enum.valueOf(VideoType.class, s);
        }

        public static VideoType[] values() {
            return (VideoType[])VideoType.$VALUES.clone();
        }
    }

    private static DataCameraGetPushShotParams instance;

    static {
    }

    public boolean autoAEUnlock() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAEBNumber() {
    }

    public int getAntiFlicker() {
        return (int)(((Integer)this.get(0x20, 1, Integer.class)));
    }

    public int getApertureSize() {
        return (int)(((Integer)this.get(0, 2, Integer.class)));
    }

    public int getAutoTurnOffLeds() {
    }

    public boolean getBeaconLedAutoTurnOffEnabled() {
    }

    public int getCapMaxAperture() {
    }

    public int getCapMaxShutter() {
    }

    public int getCapMaxShutterDecimal() {
    }

    public String getCapMaxShutterStr() {
    }

    public int getCapMinAperture() {
    }

    public int getCapMinShutter() {
    }

    public int getCapMinShutterDecimal() {
    }

    public String getCapMinShutterStr() {
        int v = this.getCapMinShutter();
        int v1 = this.getCapMinShutterDecimal();
        String s = v1 == 0 ? v + "" : v + "." + v1;
        return this.isCapMinShutterReciprocal() ? "1/" + s : s;
    }

    public int getColorTemp() {
    }

    public int getColorTemp(int v) {
    }

    public int getConstrastEhance() {
    }

    public int getContinuous() {
    }

    public int getContrast() {
    }

    public int getCtrObjectForOne() {
        return (int)(((Integer)this.get(7, 1, Integer.class)));
    }

    public int getCtrObjectForTwo() {
    }

    public int getDigitalFilter() {
    }

    public int getDigitalZoomScale() {
        return this.getDigitalZoomScale(-1);
    }

    public int getDigitalZoomScale(int v) {
        return (int)(((Integer)this.get(89, 2, Integer.class, v)));
    }

    public int getExposureCompensation() {
    }

    public int getExposureCompensation(int v) {
    }

    public ExposureMode getExposureMode() {
    }

    public ExposureMode getExposureMode(int v) {
    }

    public int getExposureStatus() {
        return (int)(((Integer)this.get(67, 1, Integer.class)));
    }

    public boolean getForeArmLedAutoTurnOffEnabled() {
    }

    public int getFusionStorageFormat() {
    }

    public int getISO() {
    }

    public int getImageFormat() {
    }

    public int getImageFormat(int v) {
    }

    public int getImageQuality() {
        return (int)(((Integer)this.get(11, 1, Integer.class)));
    }

    public RatioType getImageRatio() {
    }

    public RatioType getImageRatio(int v) {
    }

    public SizeType getImageSize() {
    }

    public SizeType getImageSize(int v) {
    }

    public static DataCameraGetPushShotParams getInstance() {
    }

    public int getLedArmControl() {
    }

    public int getMCTFStrength() {
    }

    public int getMaxIso() {
    }

    public int getMetering() {
    }

    public int getMinIso() {
    }

    public int getOpticsScale() {
    }

    public PanoMode getPanoMode() {
        return PanoMode.find(((Integer)this.get(61, 1, Integer.class)).intValue());
    }

    public TYPE getPhotoType() {
    }

    public TYPE getPhotoType(int v) {
        return TYPE.find(((Integer)this.get(57, 1, Integer.class, v)).intValue());
    }

    public VideoEncodeType getPrimaryVideoEncodeType() {
    }

    public VideoEncodeType getPrimaryVideoEncodeType(int v) {
    }

    public int getRawBurstCount() {
    }

    public int getRawBurstNumber() {
    }

    public int getRawCapMaxShutter() {
        return (int)(((Integer)this.get(52, 3, Integer.class)));
    }

    public int getRawCapMinShutter() {
        return (int)(((Integer)this.get(49, 3, Integer.class)));
    }

    public int getRealApertureSize() {
        return (int)(((Integer)this.get(38, 2, Integer.class)));
    }

    public int getRealRawShutter() {
    }

    public int getRelExposureCompensation() {
    }

    public int getRelISO() {
    }

    public int getRelShutter() {
        return ((int)(((Integer)this.get(40, 2, Integer.class)))) & 0xFFFF7FFF;
    }

    public float getRelShutterSpeed() {
    }

    public int getRelShutterSpeedDecimal() {
    }

    public String getRelShutterString() {
    }

    public String getRelShutterStringForShow() {
    }

    public RotationAngleType getRotationAngleType() {
    }

    public int getSaturation() {
    }

    public int getSceneMode() {
    }

    public VideoEncodeType getSecondaryVideoEncodeType() {
    }

    public VideoEncodeType getSecondaryVideoEncodeType(int v) {
    }

    public int getSharpe() {
    }

    public int getShutter() {
        return ((int)(((Integer)this.get(2, 2, Integer.class)))) & 0xFFFF7FFF;
    }

    public int getShutterSpeedDecimal() {
    }

    public String getShutterString() {
    }

    public int getSpotAreaBottomRightPos() {
    }

    public int getTimeCountdown() {
    }

    public int getTimeParamsNum() {
    }

    public int getTimeParamsNum(int v) {
    }

    public int getTimeParamsPeriod() {
    }

    public int getTimeParamsPeriod(int v) {
    }

    public int getTimeParamsType() {
    }

    public int getTimeParamsType(int v) {
    }

    public int getTimelapseDuration() {
    }

    public int getTimelapseDuration(int v) {
    }

    public int getTimelapseRecordedFrame() {
    }

    public int getTimelapseSaveType() {
    }

    public int getTimelapseSaveType(int v) {
        return (int)(((Integer)this.get(74, 1, Integer.class, v)));
    }

    public int getTimelapseTimeCountDown() {
    }

    public int getTonal() {
    }

    public int getUserRawShutter() {
    }

    public int getVideoContastEnhance() {
    }

    public int getVideoFormat(int[] arr_v) {
    }

    public int getVideoFov() {
    }

    public int getVideoFov(int v) {
    }

    public int getVideoFps() {
    }

    public int getVideoFps(int v) {
    }

    public int getVideoQuality() {
    }

    public int getVideoRecordIntervalTime() {
    }

    public int getVideoRecordIntervalTime(int v) {
    }

    public VideoType getVideoRecordMode() {
        return this.getVideoRecordMode(-1);
    }

    public VideoType getVideoRecordMode(int v) {
    }

    public int getVideoSecondOpen() {
    }

    public int getVideoSecondOpen(int v) {
    }

    public int getVideoSecondRatio() {
    }

    public int getVideoSecondRatio(int v) {
    }

    public int getVideoStandard() {
    }

    public int getVideoStandard(int v) {
    }

    public int getVideoStoreFormat() {
    }

    public int getWhiteBalance() {
    }

    public int getWhiteBalance(int v) {
    }

    public boolean isAELock() {
        return this.isAELock(-1);
    }

    public boolean isAELock(int v) {
    }

    public boolean isCapMaxShutterReciprocal() {
    }

    public boolean isCapMinShutterReciprocal() {
        return ((int)(((Integer)this.get(49, 2, Integer.class)))) >> 15 == 1;
    }

    public boolean isHyperlapseSaveOrigin() {
    }

    public boolean isLockedGimbalWhenShot() {
    }

    public boolean isMCTFEnable() {
        return ((int)(((Integer)this.get(25, 1, Integer.class)))) != 0;
    }

    public boolean isMechanicShutterEnable() {
        return this.isMechanicShutterEnable(-1);
    }

    public boolean isMechanicShutterEnable(int v) {
        return (((int)(((Integer)this.get(93, 1, Integer.class, v)))) & 1) != 0;
    }

    public boolean isPanoSaveOrigin() {
    }

    public boolean isReciprocal() {
    }

    public boolean isRelReciprocal() {
    }

    public boolean isVideoCaptionEnable() {
        return (((int)(((Integer)this.get(71, 1, Integer.class)))) & 0x80) != 0;
    }
}

