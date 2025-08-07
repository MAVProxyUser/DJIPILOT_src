package com.dji.diagnostic.log.processor.upload.task;

import com.amazonaws.mobileconnectors.s3.transferutility.TransferListener;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility;
import com.dji.diagnostic.log.processor.upload.callback.UploadProgressListener;
import com.dji.diagnostic.log.processor.upload.net.model.UploadToken;
import java.io.File;

public class AWSUploadTask implements UploadTask {
    private final int MAX_RETRY_COUNT;
    private String TAG;
    private volatile boolean Tg;
    private TransferUtility bZH;
    private UploadToken bZY;
    private int bZZ;
    private int bZl;
    private UploadProgressListener caa;
    private File mFile;

    public AWSUploadTask(UploadToken uploadToken0, File file0, TransferUtility transferUtility0) {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.task.UploadTask
    public String OQ() {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.task.UploadTask
    public long OR() {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.task.UploadTask
    public void Pg() {
    }

    static TransferUtility Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AWSUploadTask aWSUploadTask0) {
        return aWSUploadTask0.bZH;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AWSUploadTask aWSUploadTask0) {
        return aWSUploadTask0.bZl;
    }

    static UploadProgressListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AWSUploadTask aWSUploadTask0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AWSUploadTask aWSUploadTask0, String s, String s1, File file0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, File file0) {

        class com.dji.diagnostic.log.processor.upload.task.AWSUploadTask.1 implements TransferListener {
            long cab;
            long cac;
            long cad;
            final String cae;
            final String caf;
            final AWSUploadTask cag;
            long lastTime;
            int speed;
            final File val$file;

            com.dji.diagnostic.log.processor.upload.task.AWSUploadTask.1(AWSUploadTask aWSUploadTask0, File file0, String s, String s1) {
            }

            @Override  // com.amazonaws.mobileconnectors.s3.transferutility.TransferListener
            public void onError(int v, Exception exception0) {
            }

            @Override  // com.amazonaws.mobileconnectors.s3.transferutility.TransferListener
            public void onProgressChanged(int v, long v1, long v2) {
            }

            @Override  // com.amazonaws.mobileconnectors.s3.transferutility.TransferListener
            public void onStateChanged(int v, TransferState transferState0) {
                if(transferState0 == TransferState.COMPLETED) {
                    if(this.cag.isCanceled()) {
                        return;
                    }
                    long v1 = this.val$file.length();
                    AWSUploadTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cag).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cag, v1, 0);
                    AWSUploadTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cag).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cag);
                }
            }
        }

    }

    @Override  // com.dji.diagnostic.log.processor.upload.task.UploadTask
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadProgressListener uploadProgressListener0) {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.task.UploadTask
    public File getFile() {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.task.UploadTask
    public boolean isCanceled() {
    }

    @Override
    public void run() {
    }
}

