package dji.midware.data.model.litchis;

import dji.midware.data.config.litchis.DataConfig.SubType;

public class DataRequestFile extends DataAppRequest {
    private int index;
    private SubType jQe;
    private static DataRequestFile kHX;
    private int kHY;
    private boolean kHZ;
    private boolean kIa;
    private int num;
    private long offset;
    private long size;
    private int subIndex;

    static {
    }

    public DataRequestFile QA(int v) {
    }

    public DataRequestFile Qx(int v) {
        this.index = v;
        return this;
    }

    public DataRequestFile Qy(int v) {
    }

    public DataRequestFile Qz(int v) {
    }

    public DataRequestFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType dataConfig$SubType0) {
        this.jQe = dataConfig$SubType0;
        return this;
    }

    public DataRequestFile Z(long v) {
        this.offset = v;
        return this;
    }

    public DataRequestFile aa(long v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataRequestFile dyi() {
        this.kHZ = true;
        return this;
    }

    public static DataRequestFile getInstance() {
        DataRequestFile dataRequestFile0;
        Class class0 = DataRequestFile.class;
        synchronized(class0) {
            if(DataRequestFile.kHX == null) {
                DataRequestFile.kHX = new DataRequestFile();
            }
            dataRequestFile0 = DataRequestFile.kHX;
        }
        return dataRequestFile0;
    }

    public DataRequestFile us(boolean z) {
    }
}

