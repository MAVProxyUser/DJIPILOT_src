package com.dji.csdkcommon;

import dji.midware.data.config.P3.CmdIdFlyc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.RecvPack;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.CmdIdInterface;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class ProtocolPackSender extends DataBase implements DJIDataSyncListener {
    private DeviceType bVI;
    private int bVJ;
    private int bVK;
    private int bVL;
    private boolean bVM;
    private boolean hasResultCode;
    private CmdIdInterface mCmdId;
    private CmdSet mCmdSet;
    private int mCmdType;
    private byte[] mDataContent;
    private int mDataLength;
    private int mReceiverId;
    private DeviceType mReceiverType;
    private int mResultCode;
    private int mRetryTime;
    private int mSeq;
    private int mTimeout;

    public ProtocolPackSender() {
        this.mTimeout = 1000;
        this.mRetryTime = 2;
        this.mDataLength = 1;
        this.mDataContent = new byte[1];
        this.mCmdSet = CmdSet.OTHER;
        this.mCmdId = CmdIdType.Other;
        this.mReceiverType = DeviceType.FLYC;
        this.mReceiverId = 0;
        this.bVI = DeviceType.APP;
        this.bVJ = 0;
        this.hasResultCode = false;
        this.mResultCode = 0;
        this.mCmdType = CMDTYPE.REQUEST.value();
        this.bVK = NEEDACK.YES.value();
        this.bVL = EncryptType.NO.value();
    }

    public ProtocolPackSender K(boolean z) {
    }

    public ProtocolPackSender L(boolean z) {
    }

    public RecvPack Nh() {
    }

    private SendPack Ni() {
    }

    public ProtocolPackSender OO0000(float f) {
    }

    public ProtocolPackSender Wwwwwwww(byte[] arr_b) {
        this.mDataContent = arr_b;
        return this;
    }

    public ProtocolPackSender Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    public ProtocolPackSender Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    public ProtocolPackSender Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdSet cmdSet0) {
    }

    public ProtocolPackSender Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdIdInterface cmdIdInterface0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = this.mDataContent;
    }

    public ProtocolPackSender eU(int v) {
    }

    public ProtocolPackSender eV(int v) {
    }

    public ProtocolPackSender eW(int v) {
    }

    public ProtocolPackSender eX(int v) {
    }

    public ProtocolPackSender eY(int v) {
    }

    public ProtocolPackSender eZ(int v) {
    }

    public ProtocolPackSender fa(int v) {
        this.bVK = v;
        return this;
    }

    public ProtocolPackSender fb(int v) {
        this.bVL = v;
        return this;
    }

    public ProtocolPackSender fc(int v) {
    }

    public int getResultCode() {
    }

    public boolean hasResultCode() {
        return this.hasResultCode;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public DataBase setReceiverId(int v) {
        return this.eW(v);
    }

    public void start() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        this.start(this.Ni(), dJIDataCallBack0);
    }
}

