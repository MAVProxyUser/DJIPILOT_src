package com.dji.industry.pilot.domain.model;

public class ReceivedMultiRcSyncData {
    private MultiRcSyncData dnW;
    private RemoteControllerMode dnX;

    public ReceivedMultiRcSyncData(byte[] arr_b, RemoteControllerMode remoteControllerMode0) {
    }

    public MultiRcSyncData aqG() {
        return this.dnW;
    }

    public RemoteControllerMode aqH() {
        return this.dnX;
    }

    @Override
    public String toString() {
        return "ReceivedMultiRcSyncData{mSyncData=" + this.dnW.toString() + ", mSourceRc=" + this.dnX.name() + '}';
    }
}

