package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdSimulator.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataSimulatorSetGetMotorSetting extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorSetGetMotorSetting instance;
    private float[] mCl;
    private float[] mCq;
    private int mFlag;
    private int[] mIMax;
    private int[] mIMin;
    private float[] mInertiaMotor;
    private float[] mInertiaProp;
    private int[] mKV;
    private int mMarkBits;
    private int[] mMotorTiltAngle;
    private boolean mReqFlag;
    private int[] mRm;
    private int[] mVoltMax;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        if(!this.mReqFlag) {
            this._sendData = new byte[2];
            this._sendData[0] = (byte)this.mMarkBits;
            this._sendData[1] = (byte)this.mFlag;
            return;
        }
        this._sendData = new byte[this.mMarkBits * 28 + 2];
        for(int v = 0; v < this.mMarkBits; ++v) {
            System.arraycopy(BytesUtil.Rr(this.mVoltMax[v]), 0, this._sendData, v * 28 + 2, 2);
            System.arraycopy(BytesUtil.Rr(this.mKV[v]), 0, this._sendData, v * 28 + 4, 2);
            System.arraycopy(BytesUtil.Rr(this.mRm[v]), 0, this._sendData, v * 28 + 6, 2);
            System.arraycopy(BytesUtil.Rr(this.mIMax[v]), 0, this._sendData, v * 28 + 8, 2);
            System.arraycopy(BytesUtil.Rr(this.mIMin[v]), 0, this._sendData, v * 28 + 10, 2);
            System.arraycopy(BytesUtil.Rr(this.mMotorTiltAngle[v]), 0, this._sendData, v * 28 + 12, 2);
            System.arraycopy(BytesUtil.dm(this.mInertiaMotor[v]), 0, this._sendData, v * 28 + 14, 4);
            System.arraycopy(BytesUtil.dm(this.mCl[v]), 0, this._sendData, v * 28 + 18, 4);
            System.arraycopy(BytesUtil.dm(this.mCq[v]), 0, this._sendData, v * 28 + 22, 4);
            System.arraycopy(BytesUtil.dm(this.mInertiaProp[v]), 0, this._sendData, v * 28 + 26, 2);
        }
    }

    public static DataSimulatorSetGetMotorSetting getInstance() {
        Class class0 = DataSimulatorSetGetMotorSetting.class;
        synchronized(class0) {
            if(DataSimulatorSetGetMotorSetting.instance == null) {
                DataSimulatorSetGetMotorSetting.instance = new DataSimulatorSetGetMotorSetting();
            }
        }
        return null;
    }

    public float[] getmCl() {
    }

    public float[] getmCq() {
        return this.mCq;
    }

    public int[] getmIMax() {
        return this.mIMax;
    }

    public int[] getmIMin() {
    }

    public float[] getmInertiaMotor() {
    }

    public float[] getmInertiaProp() {
    }

    public int[] getmKV() {
        return this.mKV;
    }

    public int[] getmMotorTiltAngle() {
    }

    public int[] getmRm() {
    }

    public int[] getmVoltMax() {
        return this.mVoltMax;
    }

    public DataSimulatorSetGetMotorSetting setAckFlag(boolean z) {
    }

    public DataSimulatorSetGetMotorSetting setMarkBits(int v) {
    }

    public DataSimulatorSetGetMotorSetting setReqFlag(boolean z) {
    }

    public void setmCl(float[] arr_f) {
        this.mCl = arr_f;
    }

    public void setmCq(float[] arr_f) {
    }

    public void setmIMax(int[] arr_v) {
    }

    public void setmIMin(int[] arr_v) {
    }

    public void setmInertiaMotor(float[] arr_f) {
    }

    public void setmInertiaProp(float[] arr_f) {
    }

    public void setmKV(int[] arr_v) {
    }

    public void setmMotorTiltAngle(int[] arr_v) {
        this.mMotorTiltAngle = arr_v;
    }

    public void setmRm(int[] arr_v) {
    }

    public void setmVoltMax(int[] arr_v) {
        this.mVoltMax = arr_v;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.FLYC.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.SIMULATOR.value();
        sendPack0.cmdId = CmdIdType.SetGetMotorSetting.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

