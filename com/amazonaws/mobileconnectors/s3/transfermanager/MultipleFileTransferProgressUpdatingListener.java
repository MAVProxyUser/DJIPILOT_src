package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferProgressUpdatingListener;

final class MultipleFileTransferProgressUpdatingListener extends TransferProgressUpdatingListener {
    private final ProgressListenerChain progressListenerChain;

    public MultipleFileTransferProgressUpdatingListener(TransferProgress transferProgress0, ProgressListenerChain progressListenerChain0) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferProgressUpdatingListener
    public void progressChanged(ProgressEvent progressEvent0) {
    }
}

