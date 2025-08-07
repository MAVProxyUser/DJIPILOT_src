package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;

public class DataCameraGetPushTauParam extends DJICameraDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LenFocusLength extends Enum {
        private static final LenFocusLength[] $VALUES;
        public static final enum LenFocusLength LEL_500;
        public static final enum LenFocusLength LFL_130;
        public static final enum LenFocusLength LFL_190;
        public static final enum LenFocusLength LFL_250;
        public static final enum LenFocusLength LFL_68;
        public static final enum LenFocusLength LFL_75;
        public static final enum LenFocusLength LFL_90;
        public static final enum LenFocusLength UNKNOWN;
        private int data;

        static {
        }

        private LenFocusLength(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static LenFocusLength find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static LenFocusLength valueOf(String s) {
            return (LenFocusLength)Enum.valueOf(LenFocusLength.class, s);
        }

        public static LenFocusLength[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LenFps extends Enum {
        private static final LenFps[] $VALUES;
        public static final enum LenFps FPS_30;
        public static final enum LenFps FPS_LESS_9;
        public static final enum LenFps UNKNOWN;
        private int data;

        static {
            LenFps.FPS_LESS_9 = new LenFps("FPS_LESS_9", 0, 0);
            LenFps.FPS_30 = new LenFps("FPS_30", 1, 4);
            LenFps.UNKNOWN = new LenFps("UNKNOWN", 2, 0xFF);
            LenFps.$VALUES = new LenFps[]{LenFps.FPS_LESS_9, LenFps.FPS_30, LenFps.UNKNOWN};
        }

        private LenFps(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static LenFps find(int v) {
        }

        public int value() {
        }

        public static LenFps valueOf(String s) {
        }

        public static LenFps[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MeasuringStatus extends Enum {
        private static final MeasuringStatus[] $VALUES;
        public static final enum MeasuringStatus STATUS_FAIL;
        public static final enum MeasuringStatus STATUS_INITIALIZING;
        public static final enum MeasuringStatus STATUS_LOST_DATA;
        public static final enum MeasuringStatus STATUS_OK;
        public static final enum MeasuringStatus STATUS_SHIFT_SWITCHING;
        public static final enum MeasuringStatus STATUS_TEMP_HIGH;
        public static final enum MeasuringStatus STATUS_TEMP_LOW;
        public static final enum MeasuringStatus UNKNOWN;
        private int data;

        static {
        }

        private MeasuringStatus(String s, int v, int v1) {
            super(s, v);
            this.data = this.checkData(v1);
        }

        public boolean _equals(int v) {
        }

        private int checkData(int v) {
        }

        public static MeasuringStatus find(int v) {
        }

        public int value() {
        }

        public static MeasuringStatus valueOf(String s) {
        }

        public static MeasuringStatus[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoResolution extends Enum {
        private static final VideoResolution[] $VALUES;
        public static final enum VideoResolution UNKNOWN;
        public static final enum VideoResolution VR_1024;
        public static final enum VideoResolution VR_336;
        public static final enum VideoResolution VR_384;
        public static final enum VideoResolution VR_640;
        private int data;

        static {
        }

        private VideoResolution(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static VideoResolution find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static VideoResolution valueOf(String s) {
            return (VideoResolution)Enum.valueOf(VideoResolution.class, s);
        }

        public static VideoResolution[] values() {
        }
    }

    private static DataCameraGetPushTauParam instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getACE() {
    }

    public int getACE(int v) {
        return (short)(((Short)this.get(10, 2, Short.class, v)));
    }

    public AGCType getAGC() {
        return this.getAGC(-1);
    }

    public AGCType getAGC(int v) {
    }

    public float getAreaThermometricAverage() {
    }

    public int getAreaThermometricBottom() {
    }

    public int getAreaThermometricLeft() {
    }

    public float getAreaThermometricMax() {
        return (float)(((Float)this.get(82, 4, Float.class)));
    }

    public int getAreaThermometricMaxX() {
    }

    public int getAreaThermometricMaxY() {
        return (int)(((Integer)this.get(92, 2, Integer.class)));
    }

    public float getAreaThermometricMin() {
        return (float)(((Float)this.get(78, 4, Float.class)));
    }

    public int getAreaThermometricMinX() {
    }

    public int getAreaThermometricMinY() {
    }

    public int getAreaThermometricRight() {
    }

    public int getAreaThermometricTop() {
    }

    public short getAtmosphereTemperature() {
    }

    public short getAtmosphereTransmission() {
    }

    public short getBackgroundTemperature() {
    }

    public Integer getBlendingLevel() {
        return (Integer)this.get(0x60, 1, Integer.class);
    }

    public int getBrightness() {
    }

    public int getBrightness(int v) {
    }

    public int getContrast() {
        return this.getContrast(-1);
    }

    public int getContrast(int v) {
    }

    public int getDDE() {
        return this.getDDE(-1);
    }

    public int getDDE(int v) {
    }

    public int getDigitalFilter() {
        return (int)(((Integer)this.get(6, 1, Integer.class)));
    }

    public int getDisplayModeOfLiveStream() {
        return (int)(((Integer)this.get(94, 1, Integer.class)));
    }

    public ExterParamType getExterParamType() {
    }

    public FFCMode getFFCMode() {
    }

    public GainMode getGainMode() {
    }

    public float getGlobalMaxTemperature() {
    }

    public float getGlobalMinTemperature() {
    }

    public Integer getHorizontalPosition() {
    }

    public int getImageFormat() {
    }

    public static DataCameraGetPushTauParam getInstance() {
    }

    public short getIsothermLower() {
    }

    public short getIsothermLower(int v) {
    }

    public short getIsothermMiddle() {
        return this.getIsothermMiddle(-1);
    }

    public short getIsothermMiddle(int v) {
    }

    public int getIsothermUnit() {
    }

    public int getIsothermUnit(int v) {
    }

    public short getIsothermUpper() {
    }

    public short getIsothermUpper(int v) {
        return (short)(((Short)this.get(37, 2, Short.class, v)));
    }

    public LenFocusLength getLenFocusLength() {
        return LenFocusLength.find(((Integer)this.get(43, 1, Integer.class)).intValue());
    }

    public LenFps getLenFps() {
        return LenFps.find(((Integer)this.get(44, 1, Integer.class)).intValue());
    }

    public MeasuringStatus getMeasuringStatus() {
    }

    public int getObjectControl() {
    }

    public int getPhotoInterval() {
    }

    public int getPhotoInterval(int v) {
    }

    public int getPipModeOfLiveStream() {
    }

    public ROIType getROIType() {
    }

    public int getSSO() {
    }

    public int getSSO(int v) {
        return (int)(((Integer)this.get(12, 2, Integer.class, v)));
    }

    public int getShotCountDown() {
    }

    public int getSunburnDetectSwitch() {
    }

    public int getSunburnShutterState() {
    }

    public short getTargetEmissivity() {
    }

    public int getTemperatureMode() {
    }

    public float getThermometricTemp() {
    }

    public ThermometricType getThermometricType() {
    }

    public ThermometricType getThermometricType(int v) {
        return ThermometricType.find(((Integer)this.get(39, 1, Integer.class, v)).intValue());
    }

    public float getThermometricXAxis() {
    }

    public float getThermometricYAxis() {
    }

    public Integer getVerticalPosition() {
    }

    public int getVideoFileFormat() {
    }

    public int getVideoFormat() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    public int getVideoFps() {
    }

    public VideoResolution getVideoResolution() {
        return VideoResolution.find(((Integer)this.get(42, 1, Integer.class)).intValue());
    }

    public short getWindowReflectedTemperature() {
    }

    public short getWindowReflection() {
    }

    public short getWindowReflection(int v) {
    }

    public short getWindowTemperature() {
    }

    public short getWindowTransmission() {
    }

    public short getWindowTransmission(int v) {
    }

    public ZoomMode getZoomMode() {
    }

    public int getZoomScale() {
        ZoomMode dataCameraSetFocusParam$ZoomMode0 = this.getZoomMode();
        return dataCameraSetFocusParam$ZoomMode0 == ZoomMode.STEP || dataCameraSetFocusParam$ZoomMode0 == ZoomMode.CONTINUOUS ? ((int)(((Integer)this.get(4, 2, Integer.class)))) & 0xFF : ((int)(((Integer)this.get(4, 2, Integer.class))));
    }

    public boolean isIsothermEnable() {
    }

    public boolean isThermometricEnable() {
    }

    public boolean isThermometricValid() {
    }

    public boolean isThermometricValid(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }

    public boolean supportSpotThermometric() {
    }

    public boolean supportSpotThermometric(int v) {
    }
}

