package dji.midware.tlv;

public class DJIVideoPoolRemoteTimeTagPack extends DJISTLVBasePack {
    public static class DJIVideoPoolRemoteTimeTagPackData extends DJISTLVBasePackData {
        public int ljW;
        public int ljX;
        public int ljY;

        public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISTLVBasePackData dJISTLVBasePack$DJISTLVBasePackData0) {
            DJIVideoPoolRemoteTimeTagPackData dJIVideoPoolRemoteTimeTagPack$DJIVideoPoolRemoteTimeTagPackData0 = (DJIVideoPoolRemoteTimeTagPackData)dJISTLVBasePack$DJISTLVBasePackData0;
            dJIVideoPoolRemoteTimeTagPack$DJIVideoPoolRemoteTimeTagPackData0.ljW = (int)System.currentTimeMillis();
            dJIVideoPoolRemoteTimeTagPack$DJIVideoPoolRemoteTimeTagPackData0.ljX = ((int)System.currentTimeMillis()) + 1000;
            dJIVideoPoolRemoteTimeTagPack$DJIVideoPoolRemoteTimeTagPackData0.ljY = ((int)System.currentTimeMillis()) + 2000;
        }

        @Override  // dji.midware.tlv.DJISTLVBasePack$DJISTLVBasePackData
        public int length() {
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
        DJISTLVBasePack dJISTLVBasePack0 = new DJIVideoPoolRemoteTimeTagPack();
        dJISTLVBasePack0.index = 1;
        dJISTLVBasePack0.ljH = 1;
        DJIVideoPoolRemoteTimeTagPackData.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISTLVBasePack0.ljI);
        return dJISTLVBasePack0;
    }
}

