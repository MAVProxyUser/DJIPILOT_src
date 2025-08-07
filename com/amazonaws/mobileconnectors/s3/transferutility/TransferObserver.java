package com.amazonaws.mobileconnectors.s3.transferutility;

import android.database.Cursor;
import java.io.File;

public class TransferObserver {
    class TransferStatusListener implements TransferListener {
        private TransferStatusListener() {
        }

        TransferStatusListener(TransferObserver transferObserver0, com.amazonaws.mobileconnectors.s3.transferutility.TransferObserver.1 transferObserver$10) {
        }

        @Override  // com.amazonaws.mobileconnectors.s3.transferutility.TransferListener
        public void onError(int v, Exception exception0) {
        }

        @Override  // com.amazonaws.mobileconnectors.s3.transferutility.TransferListener
        public void onProgressChanged(int v, long v1, long v2) {
        }

        @Override  // com.amazonaws.mobileconnectors.s3.transferutility.TransferListener
        public void onStateChanged(int v, TransferState transferState0) {
        }
    }

    private String bucket;
    private long bytesTotal;
    private long bytesTransferred;
    private final TransferDBUtil dbUtil;
    private String filePath;
    private final int id;
    private String key;
    private TransferStatusListener statusListener;
    private TransferListener transferListener;
    private TransferState transferState;

    TransferObserver(int v, TransferDBUtil transferDBUtil0) {
    }

    TransferObserver(int v, TransferDBUtil transferDBUtil0, String s, String s1, File file0) {
    }

    TransferObserver(int v, TransferDBUtil transferDBUtil0, String s, String s1, File file0, TransferListener transferListener0) {
    }

    static TransferState access$102(TransferObserver transferObserver0, TransferState transferState0) {
    }

    static long access$202(TransferObserver transferObserver0, long v) {
    }

    static long access$302(TransferObserver transferObserver0, long v) {
        transferObserver0.bytesTotal = v;
        return v;
    }

    public void cleanTransferListener() {
    }

    public String getAbsoluteFilePath() {
        return this.filePath;
    }

    public String getBucket() {
        return this.bucket;
    }

    public long getBytesTotal() {
    }

    public long getBytesTransferred() {
    }

    public int getId() {
    }

    public String getKey() {
    }

    public TransferState getState() {
    }

    public void refresh() {
    }

    public void setTransferListener(TransferListener transferListener0) {
    }

    @Override
    public String toString() {
    }

    protected void updateFromDB(Cursor cursor0) {
    }

    class com.amazonaws.mobileconnectors.s3.transferutility.TransferObserver.1 {
    }

}

