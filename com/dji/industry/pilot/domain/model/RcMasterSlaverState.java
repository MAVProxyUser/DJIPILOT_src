package com.dji.industry.pilot.domain.model;

public class RcMasterSlaverState {
    private String authorizationCode;
    private RemoteControllerMode djC;
    private String freqPoint;
    private boolean isConnected;
    private String masterId;
    private String receiveFreq;
    private String rssi;
    private String sendFreq;
    private String slaveId;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    public RemoteControllerMode agy() {
    }

    public boolean am(Object object0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public void gB(String s) {
        this.rssi = s;
    }

    public void gC(String s) {
        this.slaveId = s;
    }

    public void gD(String s) {
    }

    public void gE(String s) {
    }

    public void gF(String s) {
        this.receiveFreq = s;
    }

    public void gG(String s) {
    }

    public String getAuthorizationCode() {
    }

    public String getFreqPoint() {
    }

    public String getMasterId() {
    }

    public String getReceiveFreq() {
    }

    public String getRssi() {
    }

    public String getSendFreq() {
    }

    public String getSlaveId() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isConnected() {
    }

    public void setIsConnected(boolean z) {
    }

    public void setMasterId(String s) {
        this.masterId = s;
    }

    @Override
    public String toString() {
        return "RcMasterSlaverState:{rcMode:\'" + (this.djC == null ? "is null" : this.djC.name()) + "\',masterId:\'" + this.masterId + "\',slaveId:\'" + this.slaveId + "\',isConnected:\'" + this.isConnected + "\',freqPoint:\'" + this.freqPoint + "\',sendFreq:\'" + this.sendFreq + "\',receiveFreq:\'" + this.receiveFreq + "\',authorizationCode:\'" + this.authorizationCode + "\',rssi:\'" + this.rssi + "\'}";
    }
}

