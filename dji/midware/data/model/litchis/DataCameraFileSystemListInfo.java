package dji.midware.data.model.litchis;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.litchis.FileRecvPack;

public class DataCameraFileSystemListInfo extends DataBase {
    private FileRecvPack kHM;
    private static DataCameraFileSystemListInfo kHP;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileRecvPack fileRecvPack0) {
        this.kHM = fileRecvPack0;
        this.setPushRecData(fileRecvPack0.data);
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public FileRecvPack dyc() {
    }

    public int getDataLength() {
    }

    public int getFileCount() {
    }

    public static DataCameraFileSystemListInfo getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

