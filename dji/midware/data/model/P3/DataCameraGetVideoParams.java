package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetVideoParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FPS_Drone extends Enum {
        private static final FPS_Drone[] $VALUES;
        public static final enum FPS_Drone FPS0;
        public static final enum FPS_Drone FPS1;
        public static final enum FPS_Drone FPS2;
        public static final enum FPS_Drone FPS3;
        public static final enum FPS_Drone FPS4;
        public static final enum FPS_Drone FPS5;
        public static final enum FPS_Drone FPS6;
        public static final enum FPS_Drone FPS7;
        public static final enum FPS_Drone FPS8;
        public static final enum FPS_Drone FPS9;
        public static final enum FPS_Drone OTHER;
        private int fps;
        private int type;

        static {
        }

        private FPS_Drone(String s, int v, int v1, int v2) {
        }

        public boolean _equals(int v) {
        }

        public static FPS_Drone find(int v) {
            FPS_Drone dataCameraGetVideoParams$FPS_Drone0 = FPS_Drone.OTHER;
            for(int v1 = 0; v1 < FPS_Drone.values().length; ++v1) {
                if(FPS_Drone.values()[v1]._equals(v)) {
                    return FPS_Drone.values()[v1];
                }
            }
            return dataCameraGetVideoParams$FPS_Drone0;
        }

        public int fps() {
        }

        public int type() {
        }

        public static FPS_Drone valueOf(String s) {
        }

        public static FPS_Drone[] values() {
            return (FPS_Drone[])FPS_Drone.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Resolution_Drone extends Enum {
        private static final Resolution_Drone[] $VALUES;
        public static final enum Resolution_Drone OTHER;
        public static final enum Resolution_Drone R0;
        public static final enum Resolution_Drone R1;
        public static final enum Resolution_Drone R10;
        public static final enum Resolution_Drone R11;
        public static final enum Resolution_Drone R12;
        public static final enum Resolution_Drone R13;
        public static final enum Resolution_Drone R14;
        public static final enum Resolution_Drone R15;
        public static final enum Resolution_Drone R16;
        public static final enum Resolution_Drone R17;
        public static final enum Resolution_Drone R18;
        public static final enum Resolution_Drone R19;
        public static final enum Resolution_Drone R2;
        public static final enum Resolution_Drone R20;
        public static final enum Resolution_Drone R21;
        public static final enum Resolution_Drone R22;
        public static final enum Resolution_Drone R23;
        public static final enum Resolution_Drone R3;
        public static final enum Resolution_Drone R4;
        public static final enum Resolution_Drone R5;
        public static final enum Resolution_Drone R6;
        public static final enum Resolution_Drone R7;
        public static final enum Resolution_Drone R8;
        public static final enum Resolution_Drone R9;
        private int height;
        private String suffix;
        private int type;
        private int width;

        static {
            Resolution_Drone.R0 = new Resolution_Drone("R0", 0, 0, 640, 480, "p");
            Resolution_Drone.R1 = new Resolution_Drone("R1", 1, 1, 640, 480, "i");
            Resolution_Drone.R2 = new Resolution_Drone("R2", 2, 2, 0x500, 640, "p");
            Resolution_Drone.R3 = new Resolution_Drone("R3", 3, 3, 0x500, 640, "i");
            Resolution_Drone.R4 = new Resolution_Drone("R4", 4, 4, 0x500, 720, "p");
            Resolution_Drone.R5 = new Resolution_Drone("R5", 5, 5, 0x500, 720, "i");
            Resolution_Drone.R6 = new Resolution_Drone("R6", 6, 6, 0x500, 960, "p");
            Resolution_Drone.R7 = new Resolution_Drone("R7", 7, 7, 0x500, 960, "i");
            Resolution_Drone.R8 = new Resolution_Drone("R8", 8, 8, 0x780, 960, "p");
            Resolution_Drone.R9 = new Resolution_Drone("R9", 9, 9, 0x780, 960, "i");
            Resolution_Drone.R10 = new Resolution_Drone("R10", 10, 10, 0x780, 1080, "p");
            Resolution_Drone.R11 = new Resolution_Drone("R11", 11, 11, 0x780, 1080, "i");
            Resolution_Drone.R12 = new Resolution_Drone("R12", 12, 12, 0x780, 0x5A0, "p");
            Resolution_Drone.R13 = new Resolution_Drone("R13", 13, 13, 0x780, 0x5A0, "i");
            Resolution_Drone.R14 = new Resolution_Drone("R14", 14, 14, 0xF00, 0x780, "p");
            Resolution_Drone.R15 = new Resolution_Drone("R15", 15, 15, 0xF00, 0x780, "i");
            Resolution_Drone.R16 = new Resolution_Drone("R16", 16, 16, 0xF00, 0x870, "p");
            Resolution_Drone.R17 = new Resolution_Drone("R17", 17, 17, 0xF00, 0x870, "i");
            Resolution_Drone.R18 = new Resolution_Drone("R18", 18, 18, 0xF00, 0xB40, "p");
            Resolution_Drone.R19 = new Resolution_Drone("R19", 19, 19, 0xF00, 0xB40, "i");
            Resolution_Drone.R20 = new Resolution_Drone("R20", 20, 20, 0x1000, 0x800, "p");
            Resolution_Drone.R21 = new Resolution_Drone("R21", 21, 21, 0x1000, 0x800, "i");
            Resolution_Drone.R22 = new Resolution_Drone("R22", 22, 22, 0x1000, 0x870, "p");
            Resolution_Drone.R23 = new Resolution_Drone("R23", 23, 23, 0x1000, 0x870, "i");
            Resolution_Drone.OTHER = new Resolution_Drone("OTHER", 24, -1, 0, 0, "-");
            Resolution_Drone.$VALUES = new Resolution_Drone[]{Resolution_Drone.R0, Resolution_Drone.R1, Resolution_Drone.R2, Resolution_Drone.R3, Resolution_Drone.R4, Resolution_Drone.R5, Resolution_Drone.R6, Resolution_Drone.R7, Resolution_Drone.R8, Resolution_Drone.R9, Resolution_Drone.R10, Resolution_Drone.R11, Resolution_Drone.R12, Resolution_Drone.R13, Resolution_Drone.R14, Resolution_Drone.R15, Resolution_Drone.R16, Resolution_Drone.R17, Resolution_Drone.R18, Resolution_Drone.R19, Resolution_Drone.R20, Resolution_Drone.R21, Resolution_Drone.R22, Resolution_Drone.R23, Resolution_Drone.OTHER};
        }

        private Resolution_Drone(String s, int v, int v1, int v2, int v3, String s1) {
        }

        public boolean _equals(int v) {
        }

        public static Resolution_Drone find(int v) {
        }

        public int height() {
        }

        public String suffix() {
            return this.suffix;
        }

        public int type() {
        }

        public static Resolution_Drone valueOf(String s) {
        }

        public static Resolution_Drone[] values() {
        }

        public int width() {
        }
    }

    private static DataCameraGetVideoParams instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getFileId() {
    }

    public int getFolderId() {
    }

    public int getFps() {
        return (int)(((Integer)this.get(9, 1, Integer.class)));
    }

    public static DataCameraGetVideoParams getInstance() {
    }

    public int getRatio() {
    }

    public long getUuid() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

