package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.liveview.DataStreamSource;

public class DataOsdSetDebugDulVideo extends DataBase implements DJIDataSyncListener {
    public static final byte kzA;
    public static final byte kzB;
    private byte kzC;
    private DataStreamSource kzD;
    private int kzE;
    private byte kzj;
    public static final byte kzv;
    public static final byte kzw;
    public static final byte kzx;
    public static final byte kzy;
    public static final byte kzz;
    private int mReceiverType;

    public DataOsdSetDebugDulVideo Oz(int v) {
    }

    public DataOsdSetDebugDulVideo Wwwwwwwwww(byte b) {
        this.kzC = b;
        return this;
    }

    public DataOsdSetDebugDulVideo Wwwwwwwwwww(byte b) {
    }

    public DataOsdSetDebugDulVideo Wwwwwwwwwwww(DeviceType deviceType0) {
    }

    public DataOsdSetDebugDulVideo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataStreamSource dataStreamSource0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dvQ() {
        return (int)(((Integer)this.get(3, 1, Integer.class)));
    }

    public boolean dvR() {
    }

    public boolean dvS() {
        return ((int)(((Integer)this.get(2, 1, Integer.class)))) == 2;
    }

    public boolean isOpen() {
        return ((int)(((Integer)this.get(1, 1, Integer.class)))) == 1;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

