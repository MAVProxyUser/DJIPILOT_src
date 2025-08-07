package dji.midware.data.model.common;

import dji.midware.util.DJIEventBusUtil;

public class DataPushPayLoadStatusUtils {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PayloadNeedReloadEvent extends Enum {
        public static final enum PayloadNeedReloadEvent ConnectChanged;
        private static final PayloadNeedReloadEvent[] kHE;

        static {
        }

        private PayloadNeedReloadEvent(String s, int v) {
        }

        public static PayloadNeedReloadEvent valueOf(String s) {
        }

        public static PayloadNeedReloadEvent[] values() {
        }
    }

    public static class Sender {
        public int kHF;
        public int kHG;

        public Sender(int v, int v1) {
            this.kHF = v;
            this.kHG = v1;
        }
    }

    private static DataPushPayLoadStatusUtils kHA;
    private Sender kHB;
    private Sender kHC;
    private Sender kHD;
    public static final int kHu;
    public static final int kHv;
    public static final int kHw;
    public static final int kHx;
    public static final int kHy;
    public static final int kHz;

    static {
    }

    public Sender Qu(int v) {
        switch(v) {
            case 0: {
                return this.kHB;
            }
            case 1: {
                return this.kHC;
            }
            case 2: 
            case 4: {
                return this.kHD;
            }
            default: {
                return null;
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sender dataPushPayLoadStatusUtils$Sender0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sender dataPushPayLoadStatusUtils$Sender0) {
        this.kHC = dataPushPayLoadStatusUtils$Sender0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sender dataPushPayLoadStatusUtils$Sender0) {
    }

    public void dya() {
        DJIEventBusUtil.getDefault().post(PayloadNeedReloadEvent.ConnectChanged);
    }

    public static DataPushPayLoadStatusUtils getInstance() {
    }

    public static boolean isValidSender(Sender dataPushPayLoadStatusUtils$Sender0, int v, int v1) {
    }
}

