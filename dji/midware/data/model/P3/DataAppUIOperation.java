package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataAppUIOperation extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AppUIOperateSubType extends Enum {
        public static final enum AppUIOperateSubType AppSetHomePoint;
        public static final enum AppUIOperateSubType OTHER;
        private final int data;
        private static AppUIOperateSubType[] kiH;
        private static final AppUIOperateSubType[] kiI;

        static {
        }

        private AppUIOperateSubType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static AppUIOperateSubType find(int v) {
        }

        public int value() {
        }

        public static AppUIOperateSubType valueOf(String s) {
            return (AppUIOperateSubType)Enum.valueOf(AppUIOperateSubType.class, s);
        }

        public static AppUIOperateSubType[] values() {
            return (AppUIOperateSubType[])AppUIOperateSubType.kiI.clone();
        }
    }

    public AppUIOperateSubType kiE;
    public DataAppUIOperateSetHome kiF;

    public DataAppUIOperation(boolean z) {
    }

    public DataAppUIOperation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataAppUIOperateSetHome dataAppUIOperateSetHome0) {
    }

    public DataAppUIOperation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUIOperateSubType dataAppUIOperation$AppUIOperateSubType0) {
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
        if(this.kiE == null) {
            return super.toString();
        }
        if(AppUIOperateSubType.AppSetHomePoint == this.kiE) {
            return this.kiF == null ? super.toString() : this.kiF.toString();
        }
        return super.toString();
    }

    class dji.midware.data.model.P3.DataAppUIOperation.1 {
        static final int[] kiG;

        static {
        }
    }

}

