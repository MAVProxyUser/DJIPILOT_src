package dji.midware.data.model.P3;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsyncListener;
import dji.midware.interfaces.DJIDataCallBack;

public class DataOldSpecialControl extends DataSpecialControl implements DJIDataAsyncListener {
    private Handler handler;
    protected boolean isReset;
    protected byte kyA;
    protected PlayCtrType kyB;
    protected PlayBrowseType kyC;
    protected boolean kyD;
    protected boolean kyE;
    protected boolean kyF;
    protected FlyGoHomeStaus kyg;
    protected FlycMode kyi;
    protected byte kyj;
    private static final int kys;
    private static final int kyt;
    private static final int kyu;
    private static final long kyv;
    private static DataOldSpecialControl kyw;
    public static final int kyx;
    public static final int kyy;
    public static final int kyz;
    protected final byte[] mData;
    protected boolean mInit;
    protected DeviceType mReceiveType;
    protected int mReceiverId;

    static {
    }

    public boolean Ob(int v) {
    }

    public DataOldSpecialControl Oc(int v) {
    }

    public DataOldSpecialControl Wwwwww(short v) {
    }

    public DataOldSpecialControl Wwwwwwwwwwwwwwww(boolean z, int v) {
    }

    public DataOldSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
    }

    public DataOldSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TYPE dataCameraSetPhoto$TYPE0) {
    }

    public DataOldSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycMode dataFlycSetJoyStickParams$FlycMode0) {
    }

    public DataOldSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE dataGimbalControl$MODE0) {
        this._reset();
        this.mReceiveType = DeviceType.GIMBAL;
        this.kyj = (byte)(dataGimbalControl$MODE0.value() << 2);
        this.kyj = (byte)(this.kyj | 2);
        return this;
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOldSpecialControl dataOldSpecialControl0) {
        return dataOldSpecialControl0.handler;
    }

    public DataOldSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TYPE dataCameraSetPhoto$TYPE0, int v, int v1) {
    }

    public DataOldSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE dataGimbalControl$MODE0, boolean z) {
        this._reset();
        this.mReceiveType = DeviceType.GIMBAL;
        this.kyj = (byte)(dataGimbalControl$MODE0.value() << 2);
        this.kyj = (byte)(this.kyj | 2);
        this.kyj = (byte)(this.kyj | ((int)z));
        return this;
    }

    public DataOldSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyGoHomeStaus dataSpecialControl$FlyGoHomeStaus0) {
    }

    public DataOldSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBrowseType dataSpecialControl$PlayBrowseType0, byte b, byte b1) {
    }

    public DataOldSpecialControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayCtrType dataSpecialControl$PlayCtrType0, byte b) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOldSpecialControl dataOldSpecialControl0) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    protected void _reset() {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public void doPack() {
    }

    private void dqE() {
    }

    protected DataOldSpecialControl dvC() {
    }

    public DataOldSpecialControl dvD() {
    }

    public DataOldSpecialControl dvE() {
    }

    public DataOldSpecialControl dvF() {
    }

    public static DataOldSpecialControl getInstance() {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl init() {
        return this.dvD();
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    protected DataSpecialControl reset() {
        return this.dvC();
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl resetGimbal() {
        return this.dvE();
    }

    public DataOldSpecialControl sM(boolean z) {
    }

    public DataOldSpecialControl sN(boolean z) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl selfieGimbal() {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setFlyGoHomeStatus(FlyGoHomeStaus dataSpecialControl$FlyGoHomeStaus0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataSpecialControl$FlyGoHomeStaus0);
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setFlycMode(FlycMode dataFlycSetJoyStickParams$FlycMode0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataFlycSetJoyStickParams$FlycMode0);
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setGimbalMode(MODE dataGimbalControl$MODE0) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setGimbalMode(MODE dataGimbalControl$MODE0, boolean z) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setPhotoType(TYPE dataCameraSetPhoto$TYPE0) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setPhotoType(TYPE dataCameraSetPhoto$TYPE0, int v, int v1) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setPlayBackBrowserScaleType(short v) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setPlayBackBrowserType(PlayBrowseType dataSpecialControl$PlayBrowseType0, byte b, byte b1) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setPlayBackPlayCtr(PlayCtrType dataSpecialControl$PlayCtrType0, byte b) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataSpecialControl$PlayCtrType0, b);
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setPlayBackType(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public DataBase setReceiverId(int v) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setRecordType(boolean z) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public DataSpecialControl setRecordType(boolean z, int v, int v1) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl, dji.midware.interfaces.DJIDataAsyncListener
    public void start(long v) {
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl
    public void start(DJIDataCallBack dJIDataCallBack0) {
        this.start(20L);
    }

    @Override  // dji.midware.data.model.P3.DataSpecialControl, dji.midware.interfaces.DJIDataAsyncListener
    public void stop() {
    }

    class dji.midware.data.model.P3.DataOldSpecialControl.1 implements Handler.Callback {
        final DataOldSpecialControl kyG;

        dji.midware.data.model.P3.DataOldSpecialControl.1(DataOldSpecialControl dataOldSpecialControl0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}

