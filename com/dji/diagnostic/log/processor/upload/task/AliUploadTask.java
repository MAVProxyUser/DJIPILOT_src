package com.dji.diagnostic.log.processor.upload.task;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSS;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.internal.OSSAsyncTask;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.dji.diagnostic.log.processor.upload.callback.UploadProgressListener;
import com.dji.diagnostic.log.processor.upload.net.model.UploadToken;
import dji.common.error.DJIDiagnosticError;
import java.io.File;

public class AliUploadTask implements UploadTask {
    private final String TAG;
    private volatile boolean Tg;
    private UploadToken bZY;
    private OSS bkX;
    private UploadProgressListener caa;
    private OSSAsyncTask cah;
    private File mFile;

    public AliUploadTask(UploadToken uploadToken0, File file0, OSS oSS0) {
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

    static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AliUploadTask aliUploadTask0) {
        return aliUploadTask0.mFile;
    }

    static UploadProgressListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AliUploadTask aliUploadTask0) {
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

        class com.dji.diagnostic.log.processor.upload.task.AliUploadTask.1 implements OSSProgressCallback {
            long cac;
            long cad;
            int cai;
            final long[] caj;
            final AliUploadTask cak;
            long lastTime;
            int speed;

            com.dji.diagnostic.log.processor.upload.task.AliUploadTask.1(AliUploadTask aliUploadTask0, long[] arr_v) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutObjectRequest putObjectRequest0, long v, long v1) {
            }

            @Override  // com.alibaba.sdk.android.oss.callback.OSSProgressCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, long v, long v1) {
            }
        }


        class com.dji.diagnostic.log.processor.upload.task.AliUploadTask.2 implements OSSCompletedCallback {
            final long[] caj;
            final AliUploadTask cak;

            com.dji.diagnostic.log.processor.upload.task.AliUploadTask.2(long[] arr_v) {
                AliUploadTask.this = aliUploadTask0;
                this.caj = arr_v;
                super();
            }

            @Override  // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, ClientException clientException0, ServiceException serviceException0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((PutObjectRequest)oSSRequest0), clientException0, serviceException0);
            }

            @Override  // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, OSSResult oSSResult0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutObjectRequest putObjectRequest0, ClientException clientException0, ServiceException serviceException0) {
                if(clientException0 == null || !clientException0.isCanceledException().booleanValue()) {
                    AliUploadTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AliUploadTask.this).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AliUploadTask.this, this.caj[0], DJIDiagnosticError.UPLOAD_FILE_FAILED);
                }
                else if(!clientException0.isCanceledException().booleanValue()) {
                    AliUploadTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AliUploadTask.this).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AliUploadTask.this, this.caj[0], DJIDiagnosticError.UPLOAD_FILE_CANCELED);
                    return;
                }
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutObjectRequest putObjectRequest0, PutObjectResult putObjectResult0) {
            }
        }

    }
}

