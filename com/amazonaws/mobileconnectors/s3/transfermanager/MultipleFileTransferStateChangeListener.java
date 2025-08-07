package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.AmazonClientException;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferStateChangeListener;
import java.util.concurrent.CountDownLatch;

final class MultipleFileTransferStateChangeListener implements TransferStateChangeListener {
    private final CountDownLatch latch;
    private final MultipleFileTransfer multipleFileTransfer;

    public MultipleFileTransferStateChangeListener(CountDownLatch countDownLatch0, MultipleFileTransfer multipleFileTransfer0) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferStateChangeListener
    public void transferStateChanged(Transfer transfer0, TransferState transfer$TransferState0) {
        try {
            this.latch.await();
        }
        catch(InterruptedException unused_ex) {
            throw new AmazonClientException("Couldn\'t wait for all downloads to be queued");
        }
        MultipleFileTransfer multipleFileTransfer0 = this.multipleFileTransfer;
        synchronized(multipleFileTransfer0) {
            if(this.multipleFileTransfer.getState() != transfer$TransferState0 && !this.multipleFileTransfer.isDone()) {
                if(transfer$TransferState0 == TransferState.InProgress) {
                    this.multipleFileTransfer.setState(transfer$TransferState0);
                }
                else if(this.multipleFileTransfer.getMonitor().isDone()) {
                    this.multipleFileTransfer.collateFinalState();
                }
                else {
                    this.multipleFileTransfer.setState(TransferState.InProgress);
                }
                return;
            }
            return;
        }
    }
}

