package com.amazonaws.mobileconnectors.s3.transferutility;

import java.io.Serializable;

public class TransferUtilityOptions implements Serializable {
    private static final int MILLIS_IN_MINUTE;
    private static final long serialVersionUID;
    private TransferNetworkConnectionType transferNetworkConnectionType;
    private long transferServiceCheckTimeInterval;
    private int transferThreadPoolSize;

    public TransferUtilityOptions() {
    }

    public TransferUtilityOptions(int v, TransferNetworkConnectionType transferNetworkConnectionType0) {
    }

    static long getDefaultCheckTimeInterval() {
    }

    static int getDefaultThreadPoolSize() {
    }

    static TransferNetworkConnectionType getDefaultTransferNetworkConnectionType() {
        return TransferNetworkConnectionType.ANY;
    }

    public TransferNetworkConnectionType getTransferNetworkConnectionType() {
        return this.transferNetworkConnectionType;
    }

    public long getTransferServiceCheckTimeInterval() {
    }

    public int getTransferThreadPoolSize() {
    }

    public void setTransferServiceCheckTimeInterval(long v) {
    }

    public void setTransferThreadPoolSize(int v) {
    }
}

