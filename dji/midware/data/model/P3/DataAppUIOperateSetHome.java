package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataAppUIOperateSetHome extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class HomeSourceFrom extends Enum {
        public static final enum HomeSourceFrom From_LeftMenu;
        public static final enum HomeSourceFrom From_RTHDialog;
        public static final enum HomeSourceFrom From_Settings;
        public static final enum HomeSourceFrom OTHER;
        private final int data;
        private static HomeSourceFrom[] kiC;
        private static final HomeSourceFrom[] kiD;

        static {
        }

        private HomeSourceFrom(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static HomeSourceFrom find(int v) {
        }

        public int value() {
        }

        public static HomeSourceFrom valueOf(String s) {
        }

        public static HomeSourceFrom[] values() {
        }
    }

    public double kiA;
    public byte kiB;
    public HomeSourceFrom kix;
    public HOMETYPE kiy;
    public double kiz;

    public DataAppUIOperateSetHome(boolean z) {
        super(z);
        this.kix = HomeSourceFrom.From_Settings;
        this.kiy = HOMETYPE.AIRCRAFT;
        this.kiz = 0.0;
        this.kiA = 0.0;
        this.kiB = 0;
    }

    public DataAppUIOperateSetHome Illll(double f, double f1) {
    }

    public DataAppUIOperateSetHome Wwwwwwwwwwwwwwwwwwww(byte b) {
    }

    public DataAppUIOperateSetHome Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSourceFrom dataAppUIOperateSetHome$HomeSourceFrom0) {
    }

    public DataAppUIOperateSetHome Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HOMETYPE dataFlycSetHomePoint$HOMETYPE0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public byte[] getRecData() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override
    public String toString() {
        return AppUIOperateSubType.AppSetHomePoint + ";" + this.kix + ";" + this.kiy + ";" + this.kiz + ";" + this.kiA + ";" + ((int)this.kiB) + ";";
    }
}

