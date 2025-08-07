package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOnBoardSdkSetIOState extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CtrlAction extends Enum {
        public static final enum CtrlAction Initiate;
        public static final enum CtrlAction OTHER;
        public static final enum CtrlAction SetParams;
        private int data;
        private static final CtrlAction[] kze;

        static {
        }

        private CtrlAction(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CtrlAction find(int v) {
            CtrlAction dataOnBoardSdkSetIOState$CtrlAction0 = CtrlAction.OTHER;
            for(int v1 = 0; v1 < CtrlAction.values().length; ++v1) {
                if(CtrlAction.values()[v1]._equals(v)) {
                    return CtrlAction.values()[v1];
                }
            }
            return dataOnBoardSdkSetIOState$CtrlAction0;
        }

        public int value() {
        }

        public static CtrlAction valueOf(String s) {
        }

        public static CtrlAction[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GPIOMode extends Enum {
        public static final enum GPIOMode FloatInput;
        public static final enum GPIOMode OTHER;
        public static final enum GPIOMode PullDownInput;
        public static final enum GPIOMode PullUpInput;
        public static final enum GPIOMode PushPullOutput;
        private int data;
        private static final GPIOMode[] kzf;

        static {
            GPIOMode.FloatInput = new GPIOMode("FloatInput", 0, 0);
            GPIOMode.PullUpInput = new GPIOMode("PullUpInput", 1, 1);
            GPIOMode.PullDownInput = new GPIOMode("PullDownInput", 2, 2);
            GPIOMode.PushPullOutput = new GPIOMode("PushPullOutput", 3, 3);
            GPIOMode.OTHER = new GPIOMode("OTHER", 4, 0xFF);
            GPIOMode.kzf = new GPIOMode[]{GPIOMode.FloatInput, GPIOMode.PullUpInput, GPIOMode.PullDownInput, GPIOMode.PushPullOutput, GPIOMode.OTHER};
        }

        private GPIOMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static GPIOMode find(int v) {
        }

        public int value() {
        }

        public static GPIOMode valueOf(String s) {
        }

        public static GPIOMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class IOProperty extends Enum {
        public static final enum IOProperty GPIO;
        public static final enum IOProperty OTHER;
        public static final enum IOProperty PWM;
        private int data;
        private static final IOProperty[] kzg;

        static {
        }

        private IOProperty(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static IOProperty find(int v) {
        }

        public int value() {
        }

        public static IOProperty valueOf(String s) {
            return (IOProperty)Enum.valueOf(IOProperty.class, s);
        }

        public static IOProperty[] values() {
        }
    }

    private int frequency;
    private int iOIndex;
    private CtrlAction kyY;
    private IOProperty kyZ;
    private GPIOMode kza;
    private int kzb;
    private int kzc;
    private boolean kzd;

    public DataOnBoardSdkSetIOState Ol(int v) {
    }

    public DataOnBoardSdkSetIOState Om(int v) {
    }

    public void On(int v) {
    }

    public void Oo(int v) {
        this.kzc = v;
    }

    public DataOnBoardSdkSetIOState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CtrlAction dataOnBoardSdkSetIOState$CtrlAction0) {
    }

    public DataOnBoardSdkSetIOState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPIOMode dataOnBoardSdkSetIOState$GPIOMode0) {
    }

    public DataOnBoardSdkSetIOState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOProperty dataOnBoardSdkSetIOState$IOProperty0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataOnBoardSdkSetIOState sQ(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

