package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MODE extends Enum {
        private static final MODE[] $VALUES;
        public static final enum MODE BROADCAST;
        public static final enum MODE DOWNLOAD;
        public static final enum MODE NEW_PLAYBACK;
        public static final enum MODE OTHER;
        public static final enum MODE PLAYBACK;
        public static final enum MODE RECORD;
        public static final enum MODE SAVEPOWER;
        public static final enum MODE TAKEPHOTO;
        public static final enum MODE TRANSCODE;
        public static final enum MODE TUNING;
        private static volatile MODE[] cameraModes;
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
            return this.data;
        }

        public static MODE valueOf(String s) {
        }

        public static MODE[] values() {
        }
    }

    private static DataCameraGetMode instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetMode getInstance() {
    }

    public MODE getMode() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

