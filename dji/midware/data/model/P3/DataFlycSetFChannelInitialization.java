package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetFChannelInitialization extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FChannelMode extends Enum {
        public static final enum FChannelMode ADC_INPUT;
        public static final enum FChannelMode GPIO_INPUT;
        public static final enum FChannelMode GPIO_OUTPUT;
        public static final enum FChannelMode PWM_INPUT;
        public static final enum FChannelMode PWM_OUTPUT;
        public static final enum FChannelMode UNKNOWN;
        private final int data;
        private static final FChannelMode[] kuH;

        static {
            FChannelMode.PWM_OUTPUT = new FChannelMode("PWM_OUTPUT", 0, 0);
            FChannelMode.PWM_INPUT = new FChannelMode("PWM_INPUT", 1, 1);
            FChannelMode.GPIO_OUTPUT = new FChannelMode("GPIO_OUTPUT", 2, 2);
            FChannelMode.GPIO_INPUT = new FChannelMode("GPIO_INPUT", 3, 3);
            FChannelMode.ADC_INPUT = new FChannelMode("ADC_INPUT", 4, 4);
            FChannelMode.UNKNOWN = new FChannelMode("UNKNOWN", 5, 0xFF);
            FChannelMode.kuH = new FChannelMode[]{FChannelMode.PWM_OUTPUT, FChannelMode.PWM_INPUT, FChannelMode.GPIO_OUTPUT, FChannelMode.GPIO_INPUT, FChannelMode.ADC_INPUT, FChannelMode.UNKNOWN};
        }

        private FChannelMode(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static FChannelMode find(int v) {
        }

        public int value() {
        }

        public static FChannelMode valueOf(String s) {
        }

        public static FChannelMode[] values() {
        }
    }

    private FChannelMode kuE;
    private int kuF;
    private short kuG;
    private int portIndex;

    public DataFlycSetFChannelInitialization() {
        this.portIndex = 0;
    }

    public DataFlycSetFChannelInitialization ME(int v) {
    }

    public DataFlycSetFChannelInitialization MF(int v) {
    }

    public DataFlycSetFChannelInitialization Wwwwwwwwwwwwww(short v) {
    }

    public DataFlycSetFChannelInitialization Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FChannelMode dataFlycSetFChannelInitialization$FChannelMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getResult() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

