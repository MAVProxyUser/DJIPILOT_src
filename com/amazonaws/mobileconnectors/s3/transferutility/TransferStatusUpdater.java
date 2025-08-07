package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.Context;
import android.os.Handler;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

class TransferStatusUpdater {
    class TransferProgressListener implements ProgressListener {
        private long bytesTransferredSoFar;
        private final TransferRecord transfer;

        public TransferProgressListener(TransferStatusUpdater transferStatusUpdater0, TransferRecord transferRecord0) {
        }

        @Override  // com.amazonaws.event.ProgressListener
        public void progressChanged(ProgressEvent progressEvent0) {
        }
    }

    static final Map LISTENERS;
    private static final Log LOGGER;
    private static final HashSet STATES_NOT_TO_NOTIFY;
    private static TransferDBUtil dbUtil;
    private final Handler mainHandler;
    private static TransferStatusUpdater transferStatusUpdater;
    private final Map transfers;

    static {
        TransferStatusUpdater.LOGGER = LogFactory.getLog(TransferStatusUpdater.class);
        TransferStatusUpdater.STATES_NOT_TO_NOTIFY = new HashSet(Arrays.asList(new TransferState[]{TransferState.PART_COMPLETED, TransferState.PENDING_CANCEL, TransferState.PENDING_PAUSE, TransferState.PENDING_NETWORK_DISCONNECT}));
        TransferStatusUpdater.LISTENERS = new ConcurrentHashMap() {
        };
    }

    TransferStatusUpdater(TransferDBUtil transferDBUtil0) {
    }

    static Log access$000() {
    }

    void addTransfer(TransferRecord transferRecord0) {
    }

    void clear() {
    }

    public static TransferStatusUpdater getInstance(Context context0) {
    }

    TransferRecord getTransfer(int v) {
    }

    Map getTransfers() {
    }

    ProgressListener newProgressListener(int v) {
    }

    static void registerListener(int v, TransferListener transferListener0) {
        if(transferListener0 != null) {
            Map map0 = TransferStatusUpdater.LISTENERS;
            synchronized(map0) {
                List list0 = (List)TransferStatusUpdater.LISTENERS.get(Integer.valueOf(v));
                if(list0 == null) {
                    CopyOnWriteArrayList copyOnWriteArrayList0 = new CopyOnWriteArrayList();
                    copyOnWriteArrayList0.add(transferListener0);
                    TransferStatusUpdater.LISTENERS.put(Integer.valueOf(v), copyOnWriteArrayList0);
                }
                else if(!list0.contains(transferListener0)) {
                    list0.add(transferListener0);
                }
                return;
            }
        }
        throw new IllegalArgumentException("Listener can\'t be null");
    }

    void removeTransfer(int v) {
    }

    void removeTransferRecordFromDB(int v) {
    }

    void throwError(int v, Exception exception0) {

        class com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.4 implements Runnable {
            final Exception val$e;
            final int val$id;
            final TransferListener val$l;

            com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.4(TransferStatusUpdater transferStatusUpdater0, TransferListener transferListener0, int v, Exception exception0) {
            }

            @Override
            public void run() {
                this.val$l.onError(this.val$id, this.val$e);
            }
        }

    }

    static void unregisterListener(int v, TransferListener transferListener0) {
        if(transferListener0 != null) {
            Map map0 = TransferStatusUpdater.LISTENERS;
            synchronized(map0) {
                List list0 = (List)TransferStatusUpdater.LISTENERS.get(Integer.valueOf(v));
                if(list0 != null && !list0.isEmpty()) {
                    list0.remove(transferListener0);
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException("Listener can\'t be null");
    }

    void updateProgress(int v, long v1, long v2, boolean z) {

        class com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.3 implements Runnable {
            final long val$bytesCurrent;
            final long val$bytesTotal;
            final int val$id;
            final TransferListener val$l;

            com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.3(TransferStatusUpdater transferStatusUpdater0, TransferListener transferListener0, int v, long v1, long v2) {
            }

            @Override
            public void run() {
            }
        }

    }

    void updateState(int v, TransferState transferState0) {

        class com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.2 implements Runnable {
            final int val$id;
            final TransferListener val$l;
            final TransferState val$newState;

            com.amazonaws.mobileconnectors.s3.transferutility.TransferStatusUpdater.2(TransferListener transferListener0, int v, TransferState transferState0) {
                TransferStatusUpdater.this = transferStatusUpdater0;
                this.val$l = transferListener0;
                this.val$id = v;
                this.val$newState = transferState0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }
}

