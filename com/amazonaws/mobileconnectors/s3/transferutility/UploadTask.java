package com.amazonaws.mobileconnectors.s3.transferutility;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.logging.Log;
import com.amazonaws.retry.RetryUtils;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.UploadPartRequest;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

class UploadTask implements Callable {
    class UploadPartTaskMetadata {
        long bytesTransferredSoFar;
        TransferState state;
        UploadPartRequest uploadPartRequest;
        Future uploadPartTask;

        UploadPartTaskMetadata(UploadTask uploadTask0) {
        }
    }

    class UploadTaskProgressListener implements ProgressListener {
        private long prevTotalBytesTransferredOfAllParts;

        UploadTaskProgressListener(UploadTask uploadTask0, TransferRecord transferRecord0) {
        }

        public void onProgressChanged(int v, long v1) {
        }

        @Override  // com.amazonaws.event.ProgressListener
        public void progressChanged(ProgressEvent progressEvent0) {
        }
    }

    private static final Map CANNED_ACL_MAP;
    private static final Log LOGGER;
    private static final String OBJECT_TAGS_DELIMITER;
    private static final String OBJECT_TAG_KEY_VALUE_SEPARATOR;
    private static final String REQUESTER_PAYS;
    private final TransferDBUtil dbUtil;
    private List requestList;
    private final AmazonS3 s3;
    private final TransferStatusUpdater updater;
    private final TransferRecord upload;
    Map uploadPartTasks;

    static {
    }

    public UploadTask(TransferRecord transferRecord0, AmazonS3 amazonS30, TransferDBUtil transferDBUtil0, TransferStatusUpdater transferStatusUpdater0) {
    }

    private void abortMultiPartUpload(int v, String s, String s1, String s2) {
    }

    static Log access$000() {
    }

    static TransferRecord access$100(UploadTask uploadTask0) {
        return uploadTask0.upload;
    }

    static TransferStatusUpdater access$200(UploadTask uploadTask0) {
    }

    public Boolean call() throws Exception {
        try {
            if(TransferNetworkLossHandler.getInstance() != null && !TransferNetworkLossHandler.getInstance().isNetworkConnected()) {
                UploadTask.LOGGER.info("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                this.updater.updateState(this.upload.id, TransferState.WAITING_FOR_NETWORK);
                return Boolean.valueOf(false);
            }
        }
        catch(TransferUtilityException transferUtilityException0) {
            UploadTask.LOGGER.error("TransferUtilityException: [" + transferUtilityException0 + "]");
        }
        this.updater.updateState(this.upload.id, TransferState.IN_PROGRESS);
        if(this.upload.isMultipart == 1 && this.upload.partNumber == 0) {
            return this.uploadMultipartAndWaitForCompletion();
        }
        return this.upload.isMultipart == 0 ? this.uploadSinglePartAndWaitForCompletion() : Boolean.valueOf(false);
    }

    @Override
    public Object call() throws Exception {
        return this.call();
    }

    private void completeMultiPartUpload(int v, String s, String s1, String s2) throws AmazonClientException, AmazonServiceException {
    }

    private PutObjectRequest createPutObjectRequest(TransferRecord transferRecord0) {
    }

    private static CannedAccessControlList getCannedAclFromString(String s) {
        return s == null ? null : ((CannedAccessControlList)UploadTask.CANNED_ACL_MAP.get(s));
    }

    private String initiateMultipartUpload(PutObjectRequest putObjectRequest0) {
    }

    private Boolean uploadMultipartAndWaitForCompletion() throws ExecutionException {
        int v3;
        int v2;
        long v1;
        Boolean boolean0 = Boolean.valueOf(false);
        if(this.upload.multipartId != null && !this.upload.multipartId.isEmpty()) {
            long v = this.dbUtil.queryBytesTransferredByMainUploadId(this.upload.id);
            if(v > 0L) {
                UploadTask.LOGGER.info(String.format("Resume transfer %d from %d bytes", ((int)this.upload.id), v));
            }
            v1 = v;
        }
        else {
            PutObjectRequest putObjectRequest0 = this.createPutObjectRequest(this.upload);
            TransferUtility.appendMultipartTransferServiceUserAgentString(putObjectRequest0);
            try {
                this.upload.multipartId = this.initiateMultipartUpload(putObjectRequest0);
            }
            catch(AmazonClientException amazonClientException0) {
                UploadTask.LOGGER.error("Error initiating multipart upload: " + this.upload.id + " due to " + amazonClientException0.getMessage(), amazonClientException0);
                this.updater.throwError(this.upload.id, amazonClientException0);
                this.updater.updateState(this.upload.id, TransferState.FAILED);
                return boolean0;
            }
            this.dbUtil.updateMultipartId(this.upload.id, this.upload.multipartId);
            v1 = 0L;
        }
        UploadTaskProgressListener uploadTask$UploadTaskProgressListener0 = new UploadTaskProgressListener(this, this.upload);
        this.updater.updateProgress(this.upload.id, v1, this.upload.bytesTotal, false);
        this.requestList = this.dbUtil.getNonCompletedPartRequestsFromDB(this.upload.id, this.upload.multipartId);
        UploadTask.LOGGER.info("Multipart upload " + this.upload.id + " in " + this.requestList.size() + " parts.");
        for(Object object0: this.requestList) {
            TransferUtility.appendMultipartTransferServiceUserAgentString(((UploadPartRequest)object0));
            UploadPartTaskMetadata uploadTask$UploadPartTaskMetadata0 = new UploadPartTaskMetadata(this);
            uploadTask$UploadPartTaskMetadata0.uploadPartRequest = (UploadPartRequest)object0;
            uploadTask$UploadPartTaskMetadata0.bytesTransferredSoFar = 0L;
            uploadTask$UploadPartTaskMetadata0.state = TransferState.WAITING;
            this.uploadPartTasks.put(Integer.valueOf(((UploadPartRequest)object0).getPartNumber()), uploadTask$UploadPartTaskMetadata0);
            uploadTask$UploadPartTaskMetadata0.uploadPartTask = TransferThreadPool.submitTask(new UploadPartTask(uploadTask$UploadPartTaskMetadata0, uploadTask$UploadTaskProgressListener0, ((UploadPartRequest)object0), this.s3, this.dbUtil));
        }
        try {
            Iterator iterator1 = this.uploadPartTasks.values().iterator();
            v2 = 1;
            while(true) {
            label_35:
                if(!iterator1.hasNext()) {
                    goto label_40;
                }
                Object object1 = iterator1.next();
                v3 = ((Boolean)((UploadPartTaskMetadata)object1).uploadPartTask.get()).booleanValue();
                break;
            }
        }
        catch(Exception exception0) {
            goto label_49;
        }
        v2 &= v3;
        goto label_35;
    label_40:
        if(v2 == 0) {
            try {
                if(TransferNetworkLossHandler.getInstance() == null || (TransferNetworkLossHandler.getInstance().isNetworkConnected())) {
                    goto label_87;
                }
                UploadTask.LOGGER.info("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                this.updater.updateState(this.upload.id, TransferState.WAITING_FOR_NETWORK);
                return boolean0;
            }
            catch(TransferUtilityException transferUtilityException0) {
                try {
                    UploadTask.LOGGER.error("TransferUtilityException: [" + transferUtilityException0 + "]");
                }
                catch(Exception exception0) {
                label_49:
                    UploadTask.LOGGER.error("Upload resulted in an exception. " + exception0);
                    for(Object object2: this.uploadPartTasks.values()) {
                        ((UploadPartTaskMetadata)object2).uploadPartTask.cancel(true);
                    }
                    if(TransferState.PENDING_CANCEL.equals(this.upload.state)) {
                        this.updater.updateState(this.upload.id, TransferState.CANCELED);
                        UploadTask.LOGGER.info("Transfer is " + TransferState.CANCELED);
                        return boolean0;
                    }
                    if(TransferState.PENDING_PAUSE.equals(this.upload.state)) {
                        this.updater.updateState(this.upload.id, TransferState.PAUSED);
                        UploadTask.LOGGER.info("Transfer is " + TransferState.PAUSED);
                        return boolean0;
                    }
                    for(Object object3: this.uploadPartTasks.values()) {
                        if(!TransferState.WAITING_FOR_NETWORK.equals(((UploadPartTaskMetadata)object3).state)) {
                            continue;
                        }
                        UploadTask.LOGGER.info("Individual part is WAITING_FOR_NETWORK.");
                        this.updater.updateState(this.upload.id, TransferState.WAITING_FOR_NETWORK);
                        return boolean0;
                    }
                    try {
                        if(TransferNetworkLossHandler.getInstance() == null || (TransferNetworkLossHandler.getInstance().isNetworkConnected())) {
                            goto label_78;
                        }
                        UploadTask.LOGGER.info("Network not connected. Setting the state to WAITING_FOR_NETWORK.");
                        this.updater.updateState(this.upload.id, TransferState.WAITING_FOR_NETWORK);
                        return boolean0;
                    }
                    catch(TransferUtilityException transferUtilityException1) {
                        UploadTask.LOGGER.error("TransferUtilityException: [" + transferUtilityException1 + "]");
                    }
                label_78:
                    if(RetryUtils.isInterrupted(exception0)) {
                        UploadTask.LOGGER.info("Transfer is interrupted. " + exception0);
                        this.updater.updateState(this.upload.id, TransferState.FAILED);
                        return boolean0;
                    }
                    UploadTask.LOGGER.error("Error encountered during multi-part upload: " + this.upload.id + " due to " + exception0.getMessage(), exception0);
                    this.updater.throwError(this.upload.id, exception0);
                    this.updater.updateState(this.upload.id, TransferState.FAILED);
                    return boolean0;
                }
            }
            catch(Exception exception0) {
                goto label_49;
            }
        }
    label_87:
        UploadTask.LOGGER.info("Completing the multi-part upload transfer for " + this.upload.id);
        try {
            this.completeMultiPartUpload(this.upload.id, this.upload.bucketName, this.upload.key, this.upload.multipartId);
            this.updater.updateProgress(this.upload.id, this.upload.bytesTotal, this.upload.bytesTotal, true);
            this.updater.updateState(this.upload.id, TransferState.COMPLETED);
            return Boolean.valueOf(true);
        }
        catch(AmazonClientException amazonClientException1) {
            UploadTask.LOGGER.error("Failed to complete multipart: " + this.upload.id + " due to " + amazonClientException1.getMessage(), amazonClientException1);
            this.abortMultiPartUpload(this.upload.id, this.upload.bucketName, this.upload.key, this.upload.multipartId);
            this.updater.throwError(this.upload.id, amazonClientException1);
            this.updater.updateState(this.upload.id, TransferState.FAILED);
            return boolean0;
        }
    }

    private Boolean uploadSinglePartAndWaitForCompletion() {
    }
}

