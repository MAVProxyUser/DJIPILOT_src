package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.event.ProgressEvent;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.event.ProgressListenerChain.ProgressEventFilter;
import com.amazonaws.event.ProgressListenerChain;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.AbstractTransfer;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.DownloadImpl;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileDownloadImpl;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransfer;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.MultipleFileTransferMonitor;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.S3ProgressListener;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.S3ProgressListenerChain;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferManagerUtils;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferProgressUpdatingListener;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.TransferStateChangeListener;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadCallable;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadImpl;
import com.amazonaws.mobileconnectors.s3.transfermanager.internal.UploadMonitor;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.internal.ServiceUtils.RetryableS3DownloadTask;
import com.amazonaws.services.s3.model.CopyObjectRequest;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.ListObjectsRequest;
import com.amazonaws.services.s3.model.ObjectListing;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectSummary;
import com.amazonaws.services.s3.util.Mimetypes;
import com.amazonaws.util.VersionInfoUtils;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class TransferManager {
    private static final String DEFAULT_DELIMITER;
    private static final String USER_AGENT;
    private static final String USER_AGENT_MULTIPART;
    private TransferManagerConfiguration configuration;
    private static final ThreadFactory daemonThreadFactory;
    private static final Log log;
    private final AmazonS3 s3;
    private final ExecutorService threadPool;
    private final ScheduledExecutorService timedThreadPool;

    static {
        TransferManager.log = LogFactory.getLog(TransferManager.class);
        TransferManager.USER_AGENT = TransferManager.class.getName() + "/" + VersionInfoUtils.getVersion();
        TransferManager.USER_AGENT_MULTIPART = TransferManager.class.getName() + "_multipart/" + VersionInfoUtils.getVersion();
        TransferManager.daemonThreadFactory = new ThreadFactory() {
            final AtomicInteger threadCount;

            @Override
            public Thread newThread(Runnable runnable0) {
            }
        };
    }

    public TransferManager() {
    }

    public TransferManager(AWSCredentials aWSCredentials0) {
    }

    public TransferManager(AWSCredentialsProvider aWSCredentialsProvider0) {
    }

    public TransferManager(AmazonS3 amazonS30) {
    }

    public TransferManager(AmazonS3 amazonS30, ExecutorService executorService0) {
    }

    public void abortMultipartUploads(String s, Date date0) throws AmazonServiceException, AmazonClientException {
    }

    static AmazonS3 access$000(TransferManager transferManager0) {
    }

    public static AmazonWebServiceRequest appendMultipartUserAgent(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    public static AmazonWebServiceRequest appendSingleObjectUserAgent(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    private void assertParameterNotNull(Object object0, String s) {
        if(object0 != null) {
            return;
        }
        throw new IllegalArgumentException(s);
    }

    public Copy copy(CopyObjectRequest copyObjectRequest0) {
        return this.copy(copyObjectRequest0, null);
    }

    public Copy copy(CopyObjectRequest copyObjectRequest0, TransferStateChangeListener transferStateChangeListener0) throws AmazonServiceException, AmazonClientException {
    }

    public Copy copy(String s, String s1, String s2, String s3) throws AmazonServiceException, AmazonClientException {
    }

    private Download doDownload(GetObjectRequest getObjectRequest0, File file0, TransferStateChangeListener transferStateChangeListener0, S3ProgressListener s3ProgressListener0, boolean z) {

        class com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager.1 implements ProgressEventFilter {
            com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager.1(TransferManager transferManager0) {
            }

            @Override  // com.amazonaws.event.ProgressListenerChain$ProgressEventFilter
            public ProgressEvent filter(ProgressEvent progressEvent0) {
                if(progressEvent0.getEventCode() == 4) {
                    progressEvent0.setEventCode(0);
                }
                return progressEvent0;
            }
        }

    }

    private Upload doUpload(PutObjectRequest putObjectRequest0, TransferStateChangeListener transferStateChangeListener0, S3ProgressListener s3ProgressListener0, PersistableUpload persistableUpload0) throws AmazonServiceException, AmazonClientException {
        TransferManager.appendSingleObjectUserAgent(putObjectRequest0);
        String s = persistableUpload0 == null ? null : persistableUpload0.getMultipartUploadId();
        if(putObjectRequest0.getMetadata() == null) {
            putObjectRequest0.setMetadata(new ObjectMetadata());
        }
        ObjectMetadata objectMetadata0 = putObjectRequest0.getMetadata();
        File file0 = TransferManagerUtils.getRequestFile(putObjectRequest0);
        if(file0 == null) {
            goto label_11;
        }
        objectMetadata0.setContentLength(file0.length());
        if(objectMetadata0.getContentType() == null) {
            objectMetadata0.setContentType(Mimetypes.getInstance().getMimetype(file0));
            goto label_12;
        label_11:
            if(s != null) {
                throw new IllegalArgumentException("Unable to resume the upload. No file specified.");
            }
        }
    label_12:
        TransferProgress transferProgress0 = new TransferProgress();
        transferProgress0.setTotalBytesToTransfer(TransferManagerUtils.getContentLength(putObjectRequest0));
        S3ProgressListenerChain s3ProgressListenerChain0 = new S3ProgressListenerChain(new ProgressListener[]{new TransferProgressUpdatingListener(transferProgress0), putObjectRequest0.getGeneralProgressListener(), s3ProgressListener0});
        putObjectRequest0.setGeneralProgressListener(s3ProgressListenerChain0);
        Upload upload0 = new UploadImpl("Uploading to " + putObjectRequest0.getBucketName() + "/" + putObjectRequest0.getKey(), transferProgress0, s3ProgressListenerChain0, transferStateChangeListener0);
        UploadCallable uploadCallable0 = new UploadCallable(this, this.threadPool, ((UploadImpl)upload0), putObjectRequest0, s3ProgressListenerChain0, s, transferProgress0);
        UploadMonitor uploadMonitor0 = new UploadMonitor(this, ((UploadImpl)upload0), this.threadPool, uploadCallable0, putObjectRequest0, s3ProgressListenerChain0);
        uploadMonitor0.setTimedThreadPool(this.timedThreadPool);
        ((UploadImpl)upload0).setMonitor(uploadMonitor0);
        return upload0;
    }

    public Download download(GetObjectRequest getObjectRequest0, File file0) {
    }

    public Download download(GetObjectRequest getObjectRequest0, File file0, S3ProgressListener s3ProgressListener0) {
    }

    public Download download(String s, String s1, File file0) {
    }

    public MultipleFileDownload downloadDirectory(String s, String s1, File file0) {
        if(s1 == null) {
            s1 = "";
        }
        LinkedList linkedList0 = new LinkedList();
        Stack stack0 = new Stack();
        stack0.add(s1);
        long v = 0L;
        do {
            String s2 = (String)stack0.pop();
            ObjectListing objectListing0 = null;
            do {
                if(objectListing0 == null) {
                    ListObjectsRequest listObjectsRequest0 = new ListObjectsRequest().withBucketName(s).withDelimiter("/").withPrefix(s2);
                    objectListing0 = this.s3.listObjects(listObjectsRequest0);
                }
                else {
                    objectListing0 = this.s3.listNextBatchOfObjects(objectListing0);
                }
                for(Object object0: objectListing0.getObjectSummaries()) {
                    S3ObjectSummary s3ObjectSummary0 = (S3ObjectSummary)object0;
                    if(!s3ObjectSummary0.getKey().equals(s2) && !objectListing0.getCommonPrefixes().contains(s3ObjectSummary0.getKey() + "/")) {
                        linkedList0.add(s3ObjectSummary0);
                        v += s3ObjectSummary0.getSize();
                        continue;
                    }
                    TransferManager.log.debug("Skipping download for object " + s3ObjectSummary0.getKey() + " since it is also a virtual directory");
                }
                stack0.addAll(objectListing0.getCommonPrefixes());
            }
            while(objectListing0.isTruncated());
        }
        while(!stack0.isEmpty());
        ProgressListenerChain progressListenerChain0 = new ProgressListenerChain(new ProgressListener[0]);
        TransferProgress transferProgress0 = new TransferProgress();
        transferProgress0.setTotalBytesToTransfer(v);
        MultipleFileTransferProgressUpdatingListener multipleFileTransferProgressUpdatingListener0 = new MultipleFileTransferProgressUpdatingListener(transferProgress0, progressListenerChain0);
        ArrayList arrayList0 = new ArrayList();
        MultipleFileDownload multipleFileDownload0 = new MultipleFileDownloadImpl("Downloading from " + s + "/" + s1, transferProgress0, progressListenerChain0, s1, s, arrayList0);
        ((MultipleFileDownloadImpl)multipleFileDownload0).setMonitor(new MultipleFileTransferMonitor(((AbstractTransfer)multipleFileDownload0), arrayList0));
        CountDownLatch countDownLatch0 = new CountDownLatch(1);
        MultipleFileTransferStateChangeListener multipleFileTransferStateChangeListener0 = new MultipleFileTransferStateChangeListener(countDownLatch0, ((MultipleFileTransfer)multipleFileDownload0));
        for(Object object1: linkedList0) {
            File file1 = new File(file0, ((S3ObjectSummary)object1).getKey());
            File file2 = file1.getParentFile();
            if(!file2.exists() && !file2.mkdirs()) {
                throw new RuntimeException("Couldn\'t create parent directories for " + file1.getAbsolutePath());
            }
            arrayList0.add(((DownloadImpl)this.doDownload(new GetObjectRequest(((S3ObjectSummary)object1).getBucketName(), ((S3ObjectSummary)object1).getKey()).withGeneralProgressListener(multipleFileTransferProgressUpdatingListener0), file1, multipleFileTransferStateChangeListener0, null, false)));
        }
        if(arrayList0.isEmpty()) {
            ((MultipleFileDownloadImpl)multipleFileDownload0).setState(TransferState.Completed);
            return multipleFileDownload0;
        }
        countDownLatch0.countDown();
        return multipleFileDownload0;
    }

    @Override
    protected void finalize() throws Throwable {
    }

    public AmazonS3 getAmazonS3Client() {
    }

    public TransferManagerConfiguration getConfiguration() {
    }

    private void listFiles(File file0, List list0, boolean z) {
    }

    public Download resumeDownload(PersistableDownload persistableDownload0) {
    }

    public Upload resumeUpload(PersistableUpload persistableUpload0) {
    }

    public void setConfiguration(TransferManagerConfiguration transferManagerConfiguration0) {
        this.configuration = transferManagerConfiguration0;
    }

    private void shutdown() {
    }

    public void shutdownNow() {
        this.shutdownNow(true);
    }

    public void shutdownNow(boolean z) {
    }

    private Future submitDownloadTask(GetObjectRequest getObjectRequest0, File file0, boolean z, CountDownLatch countDownLatch0, DownloadImpl downloadImpl0) {

        class com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager.2 implements Callable {
            final DownloadImpl val$download;
            final File val$file;
            final GetObjectRequest val$getObjectRequest;
            final CountDownLatch val$latch;
            final boolean val$resumeExistingDownload;

            com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager.2(TransferManager transferManager0, CountDownLatch countDownLatch0, DownloadImpl downloadImpl0, File file0, GetObjectRequest getObjectRequest0, boolean z) {
            }

            @Override
            public Object call() throws Exception {

                class com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager.2.1 implements RetryableS3DownloadTask {
                    com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager.2.1(com.amazonaws.mobileconnectors.s3.transfermanager.TransferManager.2 transferManager$20) {
                    }

                    @Override  // com.amazonaws.services.s3.internal.ServiceUtils$RetryableS3DownloadTask
                    public S3Object getS3ObjectStream() {
                    }

                    @Override  // com.amazonaws.services.s3.internal.ServiceUtils$RetryableS3DownloadTask
                    public boolean needIntegrityCheck() {
                    }
                }

            }
        }

    }

    public Upload upload(PutObjectRequest putObjectRequest0) throws AmazonServiceException, AmazonClientException {
    }

    public Upload upload(PutObjectRequest putObjectRequest0, S3ProgressListener s3ProgressListener0) throws AmazonServiceException, AmazonClientException {
        return this.doUpload(putObjectRequest0, null, s3ProgressListener0, null);
    }

    public Upload upload(String s, String s1, File file0) throws AmazonServiceException, AmazonClientException {
    }

    public Upload upload(String s, String s1, InputStream inputStream0, ObjectMetadata objectMetadata0) throws AmazonServiceException, AmazonClientException {
    }

    public MultipleFileUpload uploadDirectory(String s, String s1, File file0, boolean z) {
        return this.uploadDirectory(s, s1, file0, z, null);
    }

    public MultipleFileUpload uploadDirectory(String s, String s1, File file0, boolean z, ObjectMetadataProvider objectMetadataProvider0) {
    }

    public MultipleFileUpload uploadFileList(String s, String s1, File file0, List list0) {
    }

    public MultipleFileUpload uploadFileList(String s, String s1, File file0, List list0, ObjectMetadataProvider objectMetadataProvider0) {
    }
}

