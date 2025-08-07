package dji.midware.tlv;

public class DJIVideoPoolFlightAnalyticsPack extends DJISTLVBasePack {
    public static class DJIVideoPoolFlightAnalyticsPackData extends DJISTLVBasePackData {
        public int ljM;
        public float ljQ;
        public float ljR;
        public float ljS;
        public float ljT;
        public float ljU;
        public float ljV;

        public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISTLVBasePackData dJISTLVBasePack$DJISTLVBasePackData0) {
        }

        @Override  // dji.midware.tlv.DJISTLVBasePack$DJISTLVBasePackData
        public int length() {
            return 28;
        }

        @Override  // dji.midware.tlv.DJISTLVBasePack$DJISTLVBasePackData
        public String toString() {
        }
    }

    @Override  // dji.midware.tlv.DJISTLVBasePack
    protected DJISTLVBasePackData dHe() {
    }

    @Override  // dji.midware.tlv.DJISTLVBasePack
    public static DJISTLVBasePack dHf() {
    }
}

