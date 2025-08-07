package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycGetIoc extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MODE extends Enum {
        private static final MODE[] $VALUES;
        public static final enum MODE CourseLock;
        public static final enum MODE HomeLock;
        public static final enum MODE HotspotSurround;
        public static final enum MODE OTHER;
        private int data;

        static {
        }

        private MODE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static MODE find(int v) {
        }

        public int value() {
        }

        public static MODE valueOf(String s) {
        }

        public static MODE[] values() {
        }
    }

    private static DataFlycGetIoc instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycGetIoc getInstance() {
    }

    public MODE getMode() {
        return MODE.find(this._recData[0]);
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

