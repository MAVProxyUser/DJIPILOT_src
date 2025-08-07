package com.amazonaws.mobileconnectors.s3.transferutility;

import android.database.Cursor;
import android.net.ConnectivityManager;
import com.amazonaws.logging.Log;
import com.amazonaws.services.s3.AmazonS3;
import com.google.gson.Gson;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeoutException;

class TransferRecord {
    private static final Log LOGGER;
    public String bucketName;
    public long bytesCurrent;
    public long bytesTotal;
    public String cannedAcl;
    public String eTag;
    public String expirationTimeRuleId;
    public String file;
    public long fileOffset;
    private Gson gson;
    public String headerCacheControl;
    public String headerContentDisposition;
    public String headerContentEncoding;
    public String headerContentLanguage;
    public String headerContentType;
    public String headerExpire;
    public String headerStorageClass;
    public String httpExpires;
    public int id;
    public int isEncrypted;
    public int isLastPart;
    public int isMultipart;
    public int isRequesterPays;
    public String key;
    public int mainUploadId;
    public String md5;
    public String multipartId;
    public int partNumber;
    public long rangeLast;
    public long rangeStart;
    public long speed;
    public String sseAlgorithm;
    public String sseKMSKey;
    public TransferState state;
    private Future submittedTask;
    public TransferUtilityOptions transferUtilityOptions;
    public TransferType type;
    public Map userMetadata;
    public String versionId;

    static {
    }

    public TransferRecord(int v) {
    }

    static Log access$000() {
    }

    public boolean cancel(AmazonS3 amazonS30, TransferStatusUpdater transferStatusUpdater0) {

        class com.amazonaws.mobileconnectors.s3.transferutility.TransferRecord.1 implements Runnable {
            final AmazonS3 val$s3;

            com.amazonaws.mobileconnectors.s3.transferutility.TransferRecord.1(TransferRecord transferRecord0, AmazonS3 amazonS30) {
            }

            @Override
            public void run() {
            }
        }

    }

    private boolean checkIsReadyToRun() {
    }

    private boolean checkPreferredNetworkAvailability(TransferStatusUpdater transferStatusUpdater0, ConnectivityManager connectivityManager0) {
    }

    private boolean isFinalState(TransferState transferState0) {
        return (TransferState.COMPLETED.equals(transferState0)) || (TransferState.FAILED.equals(transferState0)) || (TransferState.CANCELED.equals(transferState0));
    }

    boolean isRunning() {
    }

    public boolean pause(AmazonS3 amazonS30, TransferStatusUpdater transferStatusUpdater0) {
    }

    boolean pauseIfRequiredForNetworkInterruption(AmazonS3 amazonS30, TransferStatusUpdater transferStatusUpdater0, ConnectivityManager connectivityManager0) {
    }

    public boolean start(AmazonS3 amazonS30, TransferDBUtil transferDBUtil0, TransferStatusUpdater transferStatusUpdater0, ConnectivityManager connectivityManager0) {
    }

    @Override
    public String toString() {
    }

    public void updateFromDB(Cursor cursor0) {
    }

    void waitTillFinish(long v) throws InterruptedException, ExecutionException, TimeoutException {
    }
}

