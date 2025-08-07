package com.dji.diagnostic.log.processor.upload;

import android.content.Context;
import com.alibaba.sdk.android.oss.OSS;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility;
import com.dji.diagnostic.log.processor.upload.callback.CommonUploadCallback;
import com.dji.diagnostic.log.processor.upload.callback.UploadProgressListener;
import com.dji.diagnostic.log.processor.upload.net.model.UploadToken;
import com.dji.diagnostic.log.processor.upload.task.UploadTask;
import com.dji.diagnostic.util.InnerUtil;
import dji.common.error.DJIError;
import dji.log.DJILog;
import java.io.File;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class UploadTaskManager implements UploadProgressListener {
    private final String TAG;
    private volatile long bYR;
    private final String bZD;
    private final String bZE;
    private CommonUploadCallback bZF;
    private UploadConfig bZG;
    private TransferUtility bZH;
    private long bZI;
    private Map bZJ;
    private volatile Map bZK;
    private int bZL;
    private OSS bkX;
    private Context context;
    private ExecutorService executorService;
    private int maxRequests;
    private final Deque readyAsyncCalls;
    private final Deque runningAsyncCalls;

    public UploadTaskManager(Context context0) {
    }

    private void OZ() {
        this.readyAsyncCalls.clear();
        this.runningAsyncCalls.clear();
        this.bZJ.clear();
        this.bZK.clear();
        this.bZL = 0;
        if(this.bZG != null) {
            this.bZG = null;
        }
        this.bZH = null;
        this.bkX = null;
    }

    public void Oy() {
    }

    private boolean Pa() {
    }

    private void Wwwwwww(File file0) {
    }

    public void Wwwwwwww(File file0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadTask uploadTask0) {
        this.finished(this.runningAsyncCalls, uploadTask0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadTask uploadTask0) {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.callback.UploadProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadTask uploadTask0) {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.callback.UploadProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadTask uploadTask0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(uploadTask0);
        long v = System.currentTimeMillis() - this.bYR;
        long v1 = uploadTask0.OR();
        InnerUtil.Wwwwwwwwwwwwwwwwwwwww((" name:" + uploadTask0.OQ() + "|" + "size:" + v1 / 1000L + "kb" + "|" + "spend:" + v / 1000L + "s" + "|" + "speed:" + ((float)v1) / 1000.0f / (((float)v) / 1000.0f) + "kb/s"), true);
        this.bZF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(uploadTask0);
        if(this.Pa()) {
            InnerUtil.Wwwwwwwwwwwwwwwwwwwww(("upload all success:" + this.bZG.logNameSizeMap.size() + "|" + this.bZL), true);
            this.bZF.fk(this.bZL);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadToken uploadToken0, Context context0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadConfig uploadConfig0) {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.callback.UploadProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadTask uploadTask0) {
        this.bYR = System.currentTimeMillis();
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadTask uploadTask0, long v) {
        __monitor_enter(this);
        long v1 = 0L;
        try {
            double f = ((double)v) * 1.0 / ((double)uploadTask0.OR());
            if(this.bZJ.get(uploadTask0.OQ()) == null) {
                __monitor_exit(this);
                return 0;
            }
            long v2 = (long)(((Long)this.bZJ.get(uploadTask0.OQ())));
            this.bZK.put(uploadTask0.OQ(), Long.valueOf(((long)(((double)v2) * f))));
            for(Object object0: this.bZK.values()) {
                v1 += (long)(((Long)object0));
            }
            __monitor_exit(this);
            return (int)(((double)v1) * 100.0 / ((double)this.bZI));
        label_16:
            __monitor_exit(this);
        }
        catch(Throwable throwable0) {
            goto label_16;
        }
        throw throwable0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadToken uploadToken0, Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadConfig uploadConfig0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonUploadCallback commonUploadCallback0) {
    }

    @Override  // com.dji.diagnostic.log.processor.upload.callback.UploadProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadTask uploadTask0, long v, int v1) {
        if(this.bZJ.containsKey(uploadTask0.OQ())) {
            this.bZF.Uuuuuuuu(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(uploadTask0, v), v1);
            return;
        }
        DJILog.e("UploadTaskManager", uploadTask0.OQ() + "|" + this.bZJ.size(), new Object[0]);
    }

    @Override  // com.dji.diagnostic.log.processor.upload.callback.UploadProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadTask uploadTask0, long v, DJIError dJIError0) {
    }

    private ExecutorService executorService() {
    }

    private void finished(Deque deque0, Object object0) {
    }

    private void promoteCalls() {
    }
}

