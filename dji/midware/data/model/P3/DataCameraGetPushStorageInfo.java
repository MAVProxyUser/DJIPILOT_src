package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;

public class DataCameraGetPushStorageInfo extends DJICameraDataBase {
    public static final int STORAGE_BYTE_LENGTH;
    public static final int STORAGE_DOUBLE_BYTE;
    private static DataCameraGetPushStorageInfo instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getInnerStorageFreeSize() {
    }

    public boolean getInnerStorageInsertStatus() {
    }

    public long getInnerStorageRemainedShots() {
    }

    public int getInnerStorageRemainedTime() {
    }

    public SDCardState getInnerStorageStatus() {
    }

    public int getInnerStorageTotalSize() {
    }

    public static DataCameraGetPushStorageInfo getInstance() {
    }

    public int getSDCardFreeSize() {
        return (int)(((Integer)this.get(this.getRecDataLen() - 12, 4, Integer.class)));
    }

    public boolean getSDCardInsertState() {
    }

    public long getSDCardRemainedShots() {
    }

    public int getSDCardRemainedTime() {
        return (int)(((Integer)this.get(this.getRecDataLen() - 4, 4, Integer.class)));
    }

    public SDCardState getSDCardState() {
    }

    public int getSDCardTotalSize() {
    }

    public Storage getStorageLocation() {
    }
}

