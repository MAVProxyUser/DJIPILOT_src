package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;

public class DataCameraGetPushShotInfo extends DJICameraDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DustReductionStage extends Enum {
        private static final DustReductionStage[] $VALUES;
        public static final enum DustReductionStage CONNECT_LENS_STAGE;
        public static final enum DustReductionStage DEFAULT_STATUS;
        public static final enum DustReductionStage DONE_DUST_REDUCTION_STAGE;
        public static final enum DustReductionStage INIT_STAGE;
        public static final enum DustReductionStage LENS_REMOVED;
        public static final enum DustReductionStage OTHER;
        public static final enum DustReductionStage REMOVE_LENS_STAGE;
        public static final enum DustReductionStage START_DUST_REDUCTION_STAGE;
        private int data;

        static {
            DustReductionStage.DEFAULT_STATUS = new DustReductionStage("DEFAULT_STATUS", 0, 0);
            DustReductionStage.INIT_STAGE = new DustReductionStage("INIT_STAGE", 1, 1);
            DustReductionStage.REMOVE_LENS_STAGE = new DustReductionStage("REMOVE_LENS_STAGE", 2, 2);
            DustReductionStage.LENS_REMOVED = new DustReductionStage("LENS_REMOVED", 3, 3);
            DustReductionStage.START_DUST_REDUCTION_STAGE = new DustReductionStage("START_DUST_REDUCTION_STAGE", 4, 4);
            DustReductionStage.DONE_DUST_REDUCTION_STAGE = new DustReductionStage("DONE_DUST_REDUCTION_STAGE", 5, 5);
            DustReductionStage.CONNECT_LENS_STAGE = new DustReductionStage("CONNECT_LENS_STAGE", 6, 6);
            DustReductionStage.OTHER = new DustReductionStage("OTHER", 7, 7);
            DustReductionStage.$VALUES = new DustReductionStage[]{DustReductionStage.DEFAULT_STATUS, DustReductionStage.INIT_STAGE, DustReductionStage.REMOVE_LENS_STAGE, DustReductionStage.LENS_REMOVED, DustReductionStage.START_DUST_REDUCTION_STAGE, DustReductionStage.DONE_DUST_REDUCTION_STAGE, DustReductionStage.CONNECT_LENS_STAGE, DustReductionStage.OTHER};
        }

        private DustReductionStage(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DustReductionStage find(int v) {
        }

        public int value() {
        }

        public static DustReductionStage valueOf(String s) {
        }

        public static DustReductionStage[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FocusMotorState extends Enum {
        private static final FocusMotorState[] $VALUES;
        public static final enum FocusMotorState BROKEN;
        public static final enum FocusMotorState INIT_FAIL;
        public static final enum FocusMotorState NORMAL;
        public static final enum FocusMotorState OTHER;
        public static final enum FocusMotorState STUCK;
        private final int data;

        static {
        }

        private FocusMotorState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FocusMotorState find(int v) {
        }

        public int value() {
        }

        public static FocusMotorState valueOf(String s) {
            return (FocusMotorState)Enum.valueOf(FocusMotorState.class, s);
        }

        public static FocusMotorState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FuselageFocusMode extends Enum {
        private static final FuselageFocusMode[] $VALUES;
        public static final enum FuselageFocusMode AutoFocusTracking;
        public static final enum FuselageFocusMode ContinuousAuto;
        public static final enum FuselageFocusMode Manual;
        public static final enum FuselageFocusMode OTHER;
        public static final enum FuselageFocusMode OneAuto;
        private int data;

        static {
        }

        private FuselageFocusMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FuselageFocusMode find(int v) {
        }

        public int value() {
        }

        public static FuselageFocusMode valueOf(String s) {
        }

        public static FuselageFocusMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MFDemarcateResult extends Enum {
        private static final MFDemarcateResult[] $VALUES;
        public static final enum MFDemarcateResult COMPLETED;
        public static final enum MFDemarcateResult FAIL;
        public static final enum MFDemarcateResult IDLE;
        public static final enum MFDemarcateResult OTHER;
        private final int data;

        static {
        }

        private MFDemarcateResult(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static MFDemarcateResult find(int v) {
        }

        public int value() {
        }

        public static MFDemarcateResult valueOf(String s) {
            return (MFDemarcateResult)Enum.valueOf(MFDemarcateResult.class, s);
        }

        public static MFDemarcateResult[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MFDemarcateState extends Enum {
        private static final MFDemarcateState[] $VALUES;
        public static final enum MFDemarcateState DEMARCATED;
        public static final enum MFDemarcateState DEMARCATING;
        public static final enum MFDemarcateState NOT_DEMARCATE;
        public static final enum MFDemarcateState OTHER;
        private final int data;

        static {
        }

        private MFDemarcateState(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static MFDemarcateState find(int v) {
        }

        public int value() {
        }

        public static MFDemarcateState valueOf(String s) {
        }

        public static MFDemarcateState[] values() {
            return (MFDemarcateState[])MFDemarcateState.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ShotFDType extends Enum {
        private static final ShotFDType[] $VALUES;
        public static final enum ShotFDType FixedShotFD;
        public static final enum ShotFDType OTHER;
        public static final enum ShotFDType ZoomShotFD;
        private int data;

        static {
        }

        private ShotFDType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ShotFDType find(int v) {
        }

        public int value() {
        }

        public static ShotFDType valueOf(String s) {
            return (ShotFDType)Enum.valueOf(ShotFDType.class, s);
        }

        public static ShotFDType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ShotFocusMode extends Enum {
        private static final ShotFocusMode[] $VALUES;
        public static final enum ShotFocusMode Auto;
        public static final enum ShotFocusMode Manual;
        public static final enum ShotFocusMode OTHER;
        private int data;

        static {
        }

        private ShotFocusMode(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static ShotFocusMode find(int v) {
        }

        public int value() {
        }

        public static ShotFocusMode valueOf(String s) {
        }

        public static ShotFocusMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ShotType extends Enum {
        private static final ShotType[] $VALUES;
        public static final enum ShotType AF;
        public static final enum ShotType MF;
        public static final enum ShotType OTHER;
        private int data;

        static {
        }

        private ShotType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static ShotType find(int v) {
            ShotType dataCameraGetPushShotInfo$ShotType0 = ShotType.OTHER;
            for(int v1 = 0; v1 < ShotType.values().length; ++v1) {
                if(ShotType.values()[v1]._equals(v)) {
                    return ShotType.values()[v1];
                }
            }
            return dataCameraGetPushShotInfo$ShotType0;
        }

        public int value() {
        }

        public static ShotType valueOf(String s) {
            return (ShotType)Enum.valueOf(ShotType.class, s);
        }

        public static ShotType[] values() {
            return (ShotType[])ShotType.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ZoomFocusType extends Enum {
        private static final ZoomFocusType[] $VALUES;
        public static final enum ZoomFocusType AutoZoomFocus;
        public static final enum ZoomFocusType ManualZoomFocus;
        public static final enum ZoomFocusType OTHER;
        private int data;

        static {
        }

        private ZoomFocusType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ZoomFocusType find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static ZoomFocusType valueOf(String s) {
        }

        public static ZoomFocusType[] values() {
            return (ZoomFocusType[])ZoomFocusType.$VALUES.clone();
        }
    }

    private static DataCameraGetPushShotInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCurFocusDistance() {
    }

    public int getDemarcateValue() {
    }

    public int getDigitalZoomStartFocusLength() {
    }

    public int getDigitalZoomStartFocusLength(int v) {
    }

    public DustReductionStage getDustReductionStage() {
    }

    public FocusMotorState getFocusMotorState() {
        return FocusMotorState.find(((Integer)this.get(40, 1, Integer.class)).intValue());
    }

    public int getFocusStatus() {
    }

    public int getFocusWindowRealNumX() {
    }

    public int getFocusWindowRealNumY() {
    }

    public int getFocusWindowStartX() {
    }

    public int getFocusWindowStartY() {
    }

    public FuselageFocusMode getFuselageFocusMode() {
    }

    public FuselageFocusMode getFuselageFocusMode(int v) {
    }

    public static DataCameraGetPushShotInfo getInstance() {
        DataCameraGetPushShotInfo dataCameraGetPushShotInfo0;
        Class class0 = DataCameraGetPushShotInfo.class;
        synchronized(class0) {
            if(DataCameraGetPushShotInfo.instance == null) {
                DataCameraGetPushShotInfo.instance = new DataCameraGetPushShotInfo();
            }
            dataCameraGetPushShotInfo0 = DataCameraGetPushShotInfo.instance;
        }
        return dataCameraGetPushShotInfo0;
    }

    public MFDemarcateResult getMFDemarcateResult() {
    }

    public MFDemarcateState getMFDemarcateState() {
    }

    public float getMFFocusProbability() {
        return ((float)(((int)(((Integer)this.get(22, 1, Integer.class)))))) * 1.0f / 255.0f;
    }

    public int getMFFocusStatus() {
    }

    public int getMaxAperture() {
    }

    public int getMaxAperture(int v) {
    }

    public int getMaxFocusDistance() {
    }

    public int getMaxFocusDistance(int v) {
    }

    public int getMinAperture() {
    }

    public int getMinAperture(int v) {
        return (int)(((Integer)this.get(9, 2, Integer.class, v)));
    }

    public int getMinFocusDistance() {
    }

    public int getMinFocusDistance(int v) {
    }

    public int getMinFocusDistanceStep() {
    }

    public int getMinFocusDistanceStep(int v) {
    }

    public float getObjDistance() {
    }

    public ShotFDType getShotFDType() {
    }

    public ShotFDType getShotFDType(int v) {
    }

    public int getShotFocusCurStroke() {
    }

    public int getShotFocusMaxStroke() {
    }

    public int getShotFocusMaxStroke(int v) {
    }

    public ShotFocusMode getShotFocusMode() {
    }

    public ShotType getShotType() {
    }

    public float getSpotAFAxisX() {
    }

    public float getSpotAFAxisY() {
        return (float)(((Float)this.get(17, 4, Float.class)));
    }

    public int getSupportType() {
    }

    public int getTargetFocusLength(int v) {
    }

    public int getXAxisFocusWindowNum() {
    }

    public int getYAxisFocusWindowNum() {
    }

    public ZoomFocusType getZoomFocusType() {
    }

    public ZoomFocusType getZoomFocusType(int v) {
        return this.getShotFDType(v) == ShotFDType.ZoomShotFD ? ZoomFocusType.find(((int)(((Integer)this.get(0, 1, Integer.class, v)))) >>> 4 & 1) : ZoomFocusType.ManualZoomFocus;
    }

    public boolean isDigitalFocusAEnable() {
    }

    public boolean isDigitalFocusEnable() {
    }

    public boolean isDigitalFocusMEnable() {
    }

    public boolean isShotConnected() {
    }

    public boolean isSupportContinuousDigitalZoom(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
        super.setPushRecData(arr_b);
    }
}

