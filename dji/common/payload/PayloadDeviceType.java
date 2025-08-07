package dji.common.payload;

import dji.midware.data.model.P3.DataGetPushPayloadStatus.InnerDeviceType;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PayloadDeviceType extends Enum {
    private static final PayloadDeviceType[] $VALUES;
    public static final enum PayloadDeviceType DJI_SKYPORT_1;
    public static final enum PayloadDeviceType DJI_SKYPORT_2;
    public static final enum PayloadDeviceType DJI_X_PORT;
    public static final enum PayloadDeviceType UNKNOWN;
    private int data;

    static {
    }

    private PayloadDeviceType(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
    }

    public static PayloadDeviceType find(int v) {
    }

    public static PayloadDeviceType getDeviceType(InnerDeviceType dataGetPushPayloadStatus$InnerDeviceType0) {
    }

    public int value() {
    }

    public static PayloadDeviceType valueOf(String s) {
    }

    public static PayloadDeviceType[] values() {
        return (PayloadDeviceType[])PayloadDeviceType.$VALUES.clone();
    }

    class dji.common.payload.PayloadDeviceType.1 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataGetPushPayloadStatus$InnerDeviceType;

        static {
            dji.common.payload.PayloadDeviceType.1.$SwitchMap$dji$midware$data$model$P3$DataGetPushPayloadStatus$InnerDeviceType = new int[InnerDeviceType.values().length];
            try {
                dji.common.payload.PayloadDeviceType.1.$SwitchMap$dji$midware$data$model$P3$DataGetPushPayloadStatus$InnerDeviceType[InnerDeviceType.SkyPort1.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.payload.PayloadDeviceType.1.$SwitchMap$dji$midware$data$model$P3$DataGetPushPayloadStatus$InnerDeviceType[InnerDeviceType.SkyPort2.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.common.payload.PayloadDeviceType.1.$SwitchMap$dji$midware$data$model$P3$DataGetPushPayloadStatus$InnerDeviceType[InnerDeviceType.GD620.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

