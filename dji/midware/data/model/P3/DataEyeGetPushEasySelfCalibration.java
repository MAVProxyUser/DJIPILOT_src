package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;

public class DataEyeGetPushEasySelfCalibration extends DJICameraDataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CaliStatusCode extends Enum {
        private static final CaliStatusCode[] $VALUES;
        public static final enum CaliStatusCode AlreadyCali;
        public static final enum CaliStatusCode Caculating;
        public static final enum CaliStatusCode CalulateTimeOut;
        public static final enum CaliStatusCode CollectImage;
        public static final enum CaliStatusCode DiffLarge;
        public static final enum CaliStatusCode FeatureLess;
        public static final enum CaliStatusCode GroundDetailTooLess;
        public static final enum CaliStatusCode LightEnviromentInvalid;
        public static final enum CaliStatusCode MoveTooFast;
        public static final enum CaliStatusCode MoveWrong;
        public static final enum CaliStatusCode NotCalibrating;
        public static final enum CaliStatusCode OTHER;
        public static final enum CaliStatusCode ParamDiffSerious;
        public static final enum CaliStatusCode Success;
        public static final enum CaliStatusCode WaitingMove;
        public static final enum CaliStatusCode WaitingNext;
        private final int data;

        static {
            CaliStatusCode.NotCalibrating = new CaliStatusCode("NotCalibrating", 0, 0);
            CaliStatusCode.WaitingMove = new CaliStatusCode("WaitingMove", 1, 1);
            CaliStatusCode.CollectImage = new CaliStatusCode("CollectImage", 2, 2);
            CaliStatusCode.Caculating = new CaliStatusCode("Caculating", 3, 3);
            CaliStatusCode.WaitingNext = new CaliStatusCode("WaitingNext", 4, 99);
            CaliStatusCode.Success = new CaliStatusCode("Success", 5, 100);
            CaliStatusCode.MoveWrong = new CaliStatusCode("MoveWrong", 6, -1);
            CaliStatusCode.MoveTooFast = new CaliStatusCode("MoveTooFast", 7, -2);
            CaliStatusCode.GroundDetailTooLess = new CaliStatusCode("GroundDetailTooLess", 8, -3);
            CaliStatusCode.LightEnviromentInvalid = new CaliStatusCode("LightEnviromentInvalid", 9, -4);
            CaliStatusCode.FeatureLess = new CaliStatusCode("FeatureLess", 10, -5);
            CaliStatusCode.DiffLarge = new CaliStatusCode("DiffLarge", 11, -6);
            CaliStatusCode.AlreadyCali = new CaliStatusCode("AlreadyCali", 12, -10);
            CaliStatusCode.CalulateTimeOut = new CaliStatusCode("CalulateTimeOut", 13, -100);
            CaliStatusCode.ParamDiffSerious = new CaliStatusCode("ParamDiffSerious", 14, -101);
            CaliStatusCode.OTHER = new CaliStatusCode("OTHER", 15, 100);
            CaliStatusCode.$VALUES = new CaliStatusCode[]{CaliStatusCode.NotCalibrating, CaliStatusCode.WaitingMove, CaliStatusCode.CollectImage, CaliStatusCode.Caculating, CaliStatusCode.WaitingNext, CaliStatusCode.Success, CaliStatusCode.MoveWrong, CaliStatusCode.MoveTooFast, CaliStatusCode.GroundDetailTooLess, CaliStatusCode.LightEnviromentInvalid, CaliStatusCode.FeatureLess, CaliStatusCode.DiffLarge, CaliStatusCode.AlreadyCali, CaliStatusCode.CalulateTimeOut, CaliStatusCode.ParamDiffSerious, CaliStatusCode.OTHER};
        }

        private CaliStatusCode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CaliStatusCode find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static CaliStatusCode valueOf(String s) {
        }

        public static CaliStatusCode[] values() {
            return (CaliStatusCode[])CaliStatusCode.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VisionSensorType extends Enum {
        private static final VisionSensorType[] $VALUES;
        public static final enum VisionSensorType Backward;
        public static final enum VisionSensorType Bottom;
        public static final enum VisionSensorType Forward;
        public static final enum VisionSensorType Left;
        public static final enum VisionSensorType None;
        public static final enum VisionSensorType OTHER;
        public static final enum VisionSensorType Right;
        public static final enum VisionSensorType Top;
        private final int data;

        static {
            VisionSensorType.None = new VisionSensorType("None", 0, 0);
            VisionSensorType.Bottom = new VisionSensorType("Bottom", 1, 1);
            VisionSensorType.Forward = new VisionSensorType("Forward", 2, 2);
            VisionSensorType.Right = new VisionSensorType("Right", 3, 3);
            VisionSensorType.Backward = new VisionSensorType("Backward", 4, 4);
            VisionSensorType.Left = new VisionSensorType("Left", 5, 5);
            VisionSensorType.Top = new VisionSensorType("Top", 6, 6);
            VisionSensorType.OTHER = new VisionSensorType("OTHER", 7, 100);
            VisionSensorType.$VALUES = new VisionSensorType[]{VisionSensorType.None, VisionSensorType.Bottom, VisionSensorType.Forward, VisionSensorType.Right, VisionSensorType.Backward, VisionSensorType.Left, VisionSensorType.Top, VisionSensorType.OTHER};
        }

        private VisionSensorType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static VisionSensorType find(int v) {
        }

        public int value() {
        }

        public static VisionSensorType valueOf(String s) {
        }

        public static VisionSensorType[] values() {
        }
    }

    private static DataEyeGetPushEasySelfCalibration instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public CaliStatusCode getCaliStatusCode() {
    }

    public static DataEyeGetPushEasySelfCalibration getInstance() {
    }

    public int getProgress() {
    }

    public VisionSensorType getSensorType() {
    }

    public int getTinkCount() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

