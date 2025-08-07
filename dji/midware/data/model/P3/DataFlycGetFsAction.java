package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycGetFsAction extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FS_ACTION extends Enum {
        private static final FS_ACTION[] $VALUES;
        public static final enum FS_ACTION GoHome;
        public static final enum FS_ACTION Hover;
        public static final enum FS_ACTION Landing;
        public static final enum FS_ACTION OTHER;
        private int data;

        static {
            FS_ACTION.Hover = new FS_ACTION("Hover", 0, 0);
            FS_ACTION.Landing = new FS_ACTION("Landing", 1, 1);
            FS_ACTION.GoHome = new FS_ACTION("GoHome", 2, 2);
            FS_ACTION.OTHER = new FS_ACTION("OTHER", 3, 100);
            FS_ACTION.$VALUES = new FS_ACTION[]{FS_ACTION.Hover, FS_ACTION.Landing, FS_ACTION.GoHome, FS_ACTION.OTHER};
        }

        private FS_ACTION(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static FS_ACTION find(int v) {
        }

        public int value() {
        }

        public static FS_ACTION valueOf(String s) {
        }

        public static FS_ACTION[] values() {
        }
    }

    private static DataFlycGetFsAction instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public FS_ACTION getFsAction() {
    }

    public static DataFlycGetFsAction getInstance() {
        DataFlycGetFsAction dataFlycGetFsAction0;
        Class class0 = DataFlycGetFsAction.class;
        synchronized(class0) {
            if(DataFlycGetFsAction.instance == null) {
                DataFlycGetFsAction.instance = new DataFlycGetFsAction();
            }
            dataFlycGetFsAction0 = DataFlycGetFsAction.instance;
        }
        return dataFlycGetFsAction0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

