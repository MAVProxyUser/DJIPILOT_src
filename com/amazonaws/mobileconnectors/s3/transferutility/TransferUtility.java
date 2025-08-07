package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.Context;
import android.net.ConnectivityManager;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.logging.Log;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.util.VersionInfoUtils;
import java.io.File;
import java.util.List;

public class TransferUtility {
    public static class Builder {
        private Context appContext;
        private AWSConfiguration awsConfig;
        private String defaultBucket;
        private AmazonS3 s3;
        private TransferUtilityOptions transferUtilityOptions;

        public Builder awsConfiguration(AWSConfiguration aWSConfiguration0) {
        }

        public TransferUtility build() {
        }

        public Builder context(Context context0) {
            this.appContext = context0.getApplicationContext();
            return this;
        }

        public Builder defaultBucket(String s) {
            this.defaultBucket = s;
            return this;
        }

        public Builder s3Client(AmazonS3 amazonS30) {
        }

        public Builder transferUtilityOptions(TransferUtilityOptions transferUtilityOptions0) {
            this.transferUtilityOptions = transferUtilityOptions0;
            return this;
        }
    }

    private static final Object LOCK;
    private static final Log LOGGER;
    static final int MINIMUM_UPLOAD_PART_SIZE;
    private static final String TRANSFER_ADD;
    private static final String TRANSFER_CANCEL;
    private static final String TRANSFER_PAUSE;
    private static final String TRANSFER_RESUME;
    final ConnectivityManager connManager;
    private TransferDBUtil dbUtil;
    private final String defaultBucket;
    private final AmazonS3 s3;
    private final TransferUtilityOptions transferUtilityOptions;
    private TransferStatusUpdater updater;
    private static String userAgentFromConfig;

    static {
    }

    public TransferUtility(AmazonS3 amazonS30, Context context0) {
    }

    private TransferUtility(AmazonS3 amazonS30, Context context0, String s, TransferUtilityOptions transferUtilityOptions0) {
    }

    TransferUtility(AmazonS3 amazonS30, Context context0, String s, TransferUtilityOptions transferUtilityOptions0, com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility.1 transferUtility$10) {
    }

    static void access$000(String s) {
    }

    static AmazonWebServiceRequest appendMultipartTransferServiceUserAgentString(AmazonWebServiceRequest amazonWebServiceRequest0) {
        amazonWebServiceRequest0.getRequestClientOptions().appendUserAgent("TransferService_multipart/" + TransferUtility.getUserAgentFromConfig() + VersionInfoUtils.getVersion());
        return amazonWebServiceRequest0;
    }

    static AmazonWebServiceRequest appendTransferServiceUserAgentString(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    public static Builder builder() {
    }

    public boolean cancel(int v) {
    }

    public void cancelAllWithType(TransferType transferType0) {
    }

    private int createMultipartUploadRecords(String s, String s1, File file0, ObjectMetadata objectMetadata0, CannedAccessControlList cannedAccessControlList0) {
    }

    public boolean deleteTransferRecord(int v) {
    }

    public TransferObserver download(String s, File file0) {
    }

    public TransferObserver download(String s, File file0, TransferListener transferListener0) {
    }

    public TransferObserver download(String s, String s1, File file0) {
    }

    public TransferObserver download(String s, String s1, File file0, TransferListener transferListener0) {
    }

    TransferDBUtil getDbUtil() {
    }

    private String getDefaultBucketOrThrow() {
    }

    public TransferObserver getTransferById(int v) {
    }

    private List getTransferIdsWithTypeAndStates(TransferType transferType0, TransferState[] arr_transferState) {
    }

    public List getTransfersWithType(TransferType transferType0) {
    }

    public List getTransfersWithTypeAndState(TransferType transferType0, TransferState transferState0) {
    }

    public List getTransfersWithTypeAndStates(TransferType transferType0, TransferState[] arr_transferState) {
    }

    private static String getUserAgentFromConfig() {
    }

    public boolean pause(int v) {
    }

    public void pauseAllWithType(TransferType transferType0) {
    }

    public TransferObserver resume(int v) {
    }

    public List resumeAllWithType(TransferType transferType0) {
    }

    private static void setUserAgentFromConfig(String s) {
    }

    private boolean shouldUploadInMultipart(File file0) {
    }

    private void submitTransferJob(String s, int v) {
        TransferRecord transferRecord0;
        synchronized(this) {
            S3ClientReference.put(Integer.valueOf(v), this.s3);
            transferRecord0 = this.updater.getTransfer(v);
            if(transferRecord0 == null) {
                transferRecord0 = this.dbUtil.getTransferById(v);
                if(transferRecord0 == null) {
                    TransferUtility.LOGGER.error("Cannot find transfer with id: " + v);
                    return;
                }
                goto label_9;
            }
            else {
                goto label_11;
            }
            goto label_15;
        }
        return;
        try {
        label_9:
            this.updater.addTransfer(transferRecord0);
            goto label_15;
        label_11:
            if("add_transfer".equals(s)) {
                TransferUtility.LOGGER.warn("Transfer has already been added: " + v);
                return;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return;
        try {
        label_15:
            if(("add_transfer".equals(s)) || ("resume_transfer".equals(s))) {
                transferRecord0.start(this.s3, this.dbUtil, this.updater, this.connManager);
            }
            else if("pause_transfer".equals(s)) {
                transferRecord0.pause(this.s3, this.updater);
            }
            else if("cancel_transfer".equals(s)) {
                transferRecord0.cancel(this.s3, this.updater);
            }
            else {
                TransferUtility.LOGGER.error("Unknown action: " + s);
            }
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    public TransferObserver upload(String s, File file0) {
    }

    public TransferObserver upload(String s, File file0, CannedAccessControlList cannedAccessControlList0) {
    }

    public TransferObserver upload(String s, File file0, ObjectMetadata objectMetadata0) {
        return this.upload(this.getDefaultBucketOrThrow(), s, file0, objectMetadata0, null);
    }

    public TransferObserver upload(String s, File file0, ObjectMetadata objectMetadata0, CannedAccessControlList cannedAccessControlList0) {
    }

    public TransferObserver upload(String s, File file0, ObjectMetadata objectMetadata0, CannedAccessControlList cannedAccessControlList0, TransferListener transferListener0) {
    }

    public TransferObserver upload(String s, String s1, File file0) {
    }

    public TransferObserver upload(String s, String s1, File file0, CannedAccessControlList cannedAccessControlList0) {
    }

    public TransferObserver upload(String s, String s1, File file0, ObjectMetadata objectMetadata0) {
    }

    public TransferObserver upload(String s, String s1, File file0, ObjectMetadata objectMetadata0, CannedAccessControlList cannedAccessControlList0) {
    }

    public TransferObserver upload(String s, String s1, File file0, ObjectMetadata objectMetadata0, CannedAccessControlList cannedAccessControlList0, TransferListener transferListener0) {
    }

    class com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility.1 {
    }

}

