package dji.common.payload;

import dji.midware.data.model.P3.DataGetPushPayloadStatus.InnerPayloadModel;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PayloadProductPhase extends Enum {
    private static final PayloadProductPhase[] $VALUES;
    public static final enum PayloadProductPhase DEVELOPMENT;
    public static final enum PayloadProductPhase RELEASE;
    public static final enum PayloadProductPhase UNKNOWN;
    private int data;

    static {
    }

    private PayloadProductPhase(String s, int v, int v1) {
        super(s, v);
        this.data = v1;
    }

    public boolean _equals(int v) {
    }

    public static PayloadProductPhase find(int v) {
        PayloadProductPhase payloadProductPhase0 = PayloadProductPhase.UNKNOWN;
        for(int v1 = 0; v1 < PayloadProductPhase.values().length; ++v1) {
            if(PayloadProductPhase.values()[v1]._equals(v)) {
                return PayloadProductPhase.values()[v1];
            }
        }
        return payloadProductPhase0;
    }

    public static PayloadProductPhase getModel(InnerPayloadModel dataGetPushPayloadStatus$InnerPayloadModel0) {
    }

    public int value() {
    }

    public static PayloadProductPhase valueOf(String s) {
        return (PayloadProductPhase)Enum.valueOf(PayloadProductPhase.class, s);
    }

    public static PayloadProductPhase[] values() {
    }

    class dji.common.payload.PayloadProductPhase.1 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataGetPushPayloadStatus$InnerPayloadModel;

        static {
        }
    }

}

