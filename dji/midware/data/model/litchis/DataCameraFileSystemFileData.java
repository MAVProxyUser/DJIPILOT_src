package dji.midware.data.model.litchis;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.litchis.FileRecvPack;
import java.io.File;
import java.io.FileOutputStream;

public class DataCameraFileSystemFileData extends DataBase {
    private boolean bVd;
    private File file;
    private int i;
    private FileRecvPack kHM;
    private static DataCameraFileSystemFileData kHN;
    private long kHO;
    private FileOutputStream outputStream;

    static {
    }

    public DataCameraFileSystemFileData() {
        this.file = new File("/sdcard/testwrite.bin");
        this.i = 0;
        this.bVd = false;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileRecvPack fileRecvPack0) {
    }

    public DataCameraFileSystemFileData Y(long v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public FileRecvPack dyc() {
    }

    public int dyd() {
    }

    public int dye() {
    }

    public int dyf() {
    }

    public int getIndex() {
    }

    public static DataCameraFileSystemFileData getInstance() {
        DataCameraFileSystemFileData dataCameraFileSystemFileData0;
        Class class0 = DataCameraFileSystemFileData.class;
        synchronized(class0) {
            if(DataCameraFileSystemFileData.kHN == null) {
                DataCameraFileSystemFileData.kHN = new DataCameraFileSystemFileData();
            }
            dataCameraFileSystemFileData0 = DataCameraFileSystemFileData.kHN;
        }
        return dataCameraFileSystemFileData0;
    }

    public int getOffset() {
    }

    public String getPath() {
        return this.get(13, this.dyd());
    }

    public int getSize() {
    }

    public long getTime() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

