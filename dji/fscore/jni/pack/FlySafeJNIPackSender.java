package dji.fscore.jni.pack;

import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class FlySafeJNIPackSender extends DataBase implements DJIDataSyncListener {
    private boolean hasResultCode;
    private CmdIdInterface mCmdId;
    private CmdSet mCmdSet;
    private byte[] mDataContent;
    private int mDataLength;
    private int mReceiverId;
    private DeviceType mReceiverType;
    private int mResultCode;
    private int mRetryTime;
    private int mTimeout;
    private int seq;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getResultCode() {
    }

    public boolean isHasResultCode() {
        return this.hasResultCode;
    }

    public FlySafeJNIPackSender setCmdId(CmdIdInterface cmdIdInterface0) {
    }

    public FlySafeJNIPackSender setCmdSet(CmdSet cmdSet0) {
    }

    public FlySafeJNIPackSender setDataContent(byte[] arr_b) {
    }

    public FlySafeJNIPackSender setDataLength(int v) {
        this.mDataLength = v;
        return this;
    }

    public FlySafeJNIPackSender setHasResultCode(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    public FlySafeJNIPackSender setReceiverId(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public DataBase setReceiverId(int v) {
    }

    public FlySafeJNIPackSender setReceiverType(DeviceType deviceType0) {
        this.mReceiverType = deviceType0;
        return this;
    }

    public FlySafeJNIPackSender setRetryTime(int v) {
    }

    public FlySafeJNIPackSender setSeq(int v) {
    }

    public FlySafeJNIPackSender setTimeout(float f) {
    }

    public void start() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

