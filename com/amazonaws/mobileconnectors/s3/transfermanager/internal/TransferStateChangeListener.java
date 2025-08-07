package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer;

public interface TransferStateChangeListener {
    void transferStateChanged(Transfer arg1, TransferState arg2);
}

