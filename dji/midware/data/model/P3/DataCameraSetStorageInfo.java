package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;

public class DataCameraSetStorageInfo extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Storage extends Enum {
        public static final enum Storage INNER_STORAGE;
        public static final enum Storage OTHER;
        public static final enum Storage OUTER_STORAGE;
        public static final enum Storage SDCARD;
        private int data;
        private static final Storage[] kmZ;

        static {
        }

        private Storage(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static Storage find(int v) {
            Storage dataCameraSetStorageInfo$Storage0 = Storage.SDCARD;
            for(int v1 = 0; v1 < Storage.values().length; ++v1) {
                if(Storage.values()[v1]._equals(v)) {
                    return Storage.values()[v1];
                }
            }
            return dataCameraSetStorageInfo$Storage0;
        }

        public int value() {
        }

        public static Storage valueOf(String s) {
        }

        public static Storage[] values() {
        }
    }

    public static class StorageDesc {
        public byte kna;
        public StorageRelationship knb;
        public List knc;

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StorageRelationship extends Enum {
        public static final enum StorageRelationship BACKUP;
        public static final enum StorageRelationship EXTEND;
        public static final enum StorageRelationship OTHER;
        private int data;
        private static final StorageRelationship[] knd;

        static {
        }

        private StorageRelationship(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static StorageRelationship find(int v) {
        }

        public int value() {
        }

        public static StorageRelationship valueOf(String s) {
        }

        public static StorageRelationship[] values() {
        }
    }

    private static final int kmW;
    private static DataCameraSetStorageInfo kmX;
    private boolean kmY;
    private Storage mStorage;

    static {
    }

    public DataCameraSetStorageInfo() {
        this.kmY = false;
        this.mStorage = Storage.SDCARD;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dqN() {
    }

    private StorageDesc dqO() {
    }

    public static DataCameraSetStorageInfo getInstance() {
        DataCameraSetStorageInfo dataCameraSetStorageInfo0;
        Class class0 = DataCameraSetStorageInfo.class;
        synchronized(class0) {
            if(DataCameraSetStorageInfo.kmX == null) {
                DataCameraSetStorageInfo.kmX = new DataCameraSetStorageInfo();
            }
            dataCameraSetStorageInfo0 = DataCameraSetStorageInfo.kmX;
        }
        return dataCameraSetStorageInfo0;
    }

    public Storage getStorageLocation() {
    }

    public void rz(boolean z) {
    }

    public void setStorageLocation(Storage dataCameraSetStorageInfo$Storage0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

