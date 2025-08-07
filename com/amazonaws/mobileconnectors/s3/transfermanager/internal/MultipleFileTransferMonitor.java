package com.amazonaws.mobileconnectors.s3.transfermanager.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class MultipleFileTransferMonitor implements TransferMonitor {
    private final Future future;
    private final Collection subTransfers;
    private final AbstractTransfer transfer;

    public MultipleFileTransferMonitor(AbstractTransfer abstractTransfer0, Collection collection0) {

        class com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransferMonitor.1 implements Future {
            com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransferMonitor.1(MultipleFileTransferMonitor multipleFileTransferMonitor0) {
            }

            @Override
            public boolean cancel(boolean z) {
            }

            @Override
            public Object get() throws InterruptedException, ExecutionException {
                Iterator iterator0 = MultipleFileTransferMonitor.access$000(MultipleFileTransferMonitor.this).iterator();
                Object object0;
                for(object0 = null; iterator0.hasNext(); object0 = ((AbstractTransfer)object1).getMonitor().getFuture().get()) {
                    Object object1 = iterator0.next();
                }
                return object0;
            }

            @Override
            public Object get(long v, TimeUnit timeUnit0) throws InterruptedException, ExecutionException, TimeoutException {
            }

            @Override
            public boolean isCancelled() {
            }

            @Override
            public boolean isDone() {
            }
        }

    }

    static Collection access$000(MultipleFileTransferMonitor multipleFileTransferMonitor0) {
    }

    static AbstractTransfer access$100(MultipleFileTransferMonitor multipleFileTransferMonitor0) {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferMonitor
    public Future getFuture() {
    }

    @Override  // com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferMonitor
    public boolean isDone() {
    }
}

