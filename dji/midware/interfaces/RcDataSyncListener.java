package dji.midware.interfaces;

import dji.midware.data.packages.P3.Pack;

public interface RcDataSyncListener {
    void ack(Pack arg1);

    void send(DJIDataCallBack arg1, byte[] arg2);
}

