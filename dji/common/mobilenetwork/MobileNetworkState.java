package dji.common.mobilenetwork;

import dji.midware.data.model.P3.DataModule4GGetPushOperator;
import dji.midware.data.model.P3.DataModule4GGetPushSignal;

public class MobileNetworkState {
    public interface Callback {
        void onUpdate(MobileNetworkState arg1);
    }

    public static final MobileNetworkState NONE;
    private int mcc;
    private int mnc;
    private MobileNetworkGeneration networkGeneration;
    private int signalStrength;

    static {
    }

    @Override
    public Object clone() {
    }

    private MobileNetworkGeneration convertToNetworkGeneration(DataModule4GGetPushSignal dataModule4GGetPushSignal0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getMcc() {
    }

    public int getMnc() {
    }

    public MobileNetworkGeneration getNetworkGeneration() {
    }

    public int getSignalStrength() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    public void updateNetworkOperatorInformation(DataModule4GGetPushOperator dataModule4GGetPushOperator0) {
    }

    public void updateNetworkSignalInformation(DataModule4GGetPushSignal dataModule4GGetPushSignal0) {
    }

    class dji.common.mobilenetwork.MobileNetworkState.1 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataModule4GCardType;
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataModule4GGetPushSignal$NetworkType;

        static {
        }
    }

}

