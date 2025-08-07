package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeSetTimeLapseKeyFrame extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Action extends Enum {
        public static final enum Action ADD;
        public static final enum Action DELETE;
        private static final Action[] ksa;

        static {
        }

        private Action(String s, int v) {
        }

        public static Action valueOf(String s) {
        }

        public static Action[] values() {
        }
    }

    private static DataEyeSetTimeLapseKeyFrame krY;
    private int krZ;
    private long mIndex;

    static {
    }

    public DataEyeSetTimeLapseKeyFrame Q(long v) {
    }

    public DataEyeSetTimeLapseKeyFrame Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action dataEyeSetTimeLapseKeyFrame$Action0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeSetTimeLapseKeyFrame getInstance() {
        DataEyeSetTimeLapseKeyFrame dataEyeSetTimeLapseKeyFrame0;
        Class class0 = DataEyeSetTimeLapseKeyFrame.class;
        synchronized(class0) {
            if(DataEyeSetTimeLapseKeyFrame.krY == null) {
                DataEyeSetTimeLapseKeyFrame.krY = new DataEyeSetTimeLapseKeyFrame();
            }
            dataEyeSetTimeLapseKeyFrame0 = DataEyeSetTimeLapseKeyFrame.krY;
        }
        return dataEyeSetTimeLapseKeyFrame0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

