package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer.TransferState;
import com.amazonaws.mobileconnectors.s3.transfermanager.Transfer;
import com.amazonaws.mobileconnectors.s3.transfermanager.TransferProgress;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class MultipleFileTransfer extends AbstractTransfer {
    private AtomicBoolean subTransferStarted;
    protected final Collection subTransfers;

    MultipleFileTransfer(String s, TransferProgress transferProgress0, ProgressListenerChain progressListenerChain0, Collection collection0) {
    }

    public void collateFinalState() {
        Iterator iterator0 = this.subTransfers.iterator();
        int v = 0;
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(((Transfer)object0).getState() == TransferState.Failed) {
                this.setState(TransferState.Failed);
                return;
            }
            if(((Transfer)object0).getState() != TransferState.Canceled) {
                continue;
            }
            v = 1;
        }
        if(v != 0) {
            this.setState(TransferState.Canceled);
            return;
        }
        this.setState(TransferState.Completed);
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.AbstractTransfer
    public void setState(TransferState transfer$TransferState0) {
    }

    class com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer.1 {
        static final int[] $SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState;

        static {
            com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer.1.$SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState = new int[TransferState.values().length];
            try {
                com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer.1.$SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState[TransferState.Waiting.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer.1.$SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState[TransferState.InProgress.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer.1.$SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState[TransferState.Completed.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer.1.$SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState[TransferState.Canceled.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer.1.$SwitchMap$com$amazonaws$mobileconnectors$s3$transfermanager$Transfer$TransferState[TransferState.Failed.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

