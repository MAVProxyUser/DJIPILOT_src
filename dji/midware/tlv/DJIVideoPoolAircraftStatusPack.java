package dji.midware.tlv;

public class DJIVideoPoolAircraftStatusPack extends DJISTLVBasePack {
    public static class DJIVideoPoolAircraftStatusPackData extends DJISTLVBasePackData {
        public float alt;
        public float fSN;
        public float fSO;
        public double lat;
        public int ljM;
        public float ljN;
        public float ljO;
        public byte ljP;
        public double lng;
        public float pitch;
        public float yaw;

        public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISTLVBasePackData dJISTLVBasePack$DJISTLVBasePackData0) {
            DJIVideoPoolAircraftStatusPackData dJIVideoPoolAircraftStatusPack$DJIVideoPoolAircraftStatusPackData0 = (DJIVideoPoolAircraftStatusPackData)dJISTLVBasePack$DJISTLVBasePackData0;
            dJIVideoPoolAircraftStatusPack$DJIVideoPoolAircraftStatusPackData0.ljM = (int)System.currentTimeMillis();
            dJIVideoPoolAircraftStatusPack$DJIVideoPoolAircraftStatusPackData0.lat = 23.16;
            dJIVideoPoolAircraftStatusPack$DJIVideoPoolAircraftStatusPackData0.lng = 113.23;
            dJIVideoPoolAircraftStatusPack$DJIVideoPoolAircraftStatusPackData0.alt = 100.0f;
            dJIVideoPoolAircraftStatusPack$DJIVideoPoolAircraftStatusPackData0.pitch = 0.56f;
            dJIVideoPoolAircraftStatusPack$DJIVideoPoolAircraftStatusPackData0.ljN = 0.04f;
            dJIVideoPoolAircraftStatusPack$DJIVideoPoolAircraftStatusPackData0.yaw = 0.32f;
            dJIVideoPoolAircraftStatusPack$DJIVideoPoolAircraftStatusPackData0.fSN = 70.300003f;
            dJIVideoPoolAircraftStatusPack$DJIVideoPoolAircraftStatusPackData0.fSO = 20.5f;
            dJIVideoPoolAircraftStatusPack$DJIVideoPoolAircraftStatusPackData0.ljO = 10.2f;
            dJIVideoPoolAircraftStatusPack$DJIVideoPoolAircraftStatusPackData0.ljP = 2;
        }

        @Override  // dji.midware.tlv.DJISTLVBasePack$DJISTLVBasePackData
        public int length() {
        }

        @Override  // dji.midware.tlv.DJISTLVBasePack$DJISTLVBasePackData
        public String toString() {
        }
    }

    public DJIVideoPoolAircraftStatusPack() {
        this.type = 1;
    }

    @Override  // dji.midware.tlv.DJISTLVBasePack
    protected DJISTLVBasePackData dHe() {
    }

    @Override  // dji.midware.tlv.DJISTLVBasePack
    public static DJISTLVBasePack dHf() {
    }
}

