package com.dji.diagnostic.log.processor.download.ftp;

import com.dji.diagnostic.log.processor.LogProcessModel;
import com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener;
import com.dji.diagnostic.log.processor.download.callback.FTPDownloadProgressCallback;
import com.dji.diagnostic.log.processor.download.task.DownloadTask;
import com.dji.diagnostic.log.processor.download.task.FTPDownloadTask;
import com.dji.diagnostic.util.DiagnosticUtil;
import dji.common.error.DJIError;
import dji.common.log.LogCmdReceiver;
import java.util.Deque;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class FTPDownloadManagerImpl implements DownloadTaskProgressListener, FTPDownloadManager {
    private final String TAG;
    private long bYG;
    private volatile Map bYH;
    private FTPDownloadProgressCallback bYI;
    private ExecutorService executorService;
    private Map logNameSizeMap;
    private int maxRequests;
    private final Deque readyAsyncCalls;
    private final Deque runningAsyncCalls;

    @Override  // com.dji.diagnostic.log.processor.download.ftp.FTPDownloadManager
    public void Ox() {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPDownloadTask fTPDownloadTask0) {
        this.finished(this.runningAsyncCalls, fTPDownloadTask0);
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPDownloadTask fTPDownloadTask0) {
        synchronized(this) {
            if(this.runningAsyncCalls.size() < this.maxRequests) {
                this.runningAsyncCalls.add(fTPDownloadTask0);
                this.executorService().execute(fTPDownloadTask0);
            }
            else {
                this.readyAsyncCalls.add(fTPDownloadTask0);
            }
        }
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, long v) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.ftp.FTPDownloadManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPDownloadTask fTPDownloadTask0) {
        fTPDownloadTask0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fTPDownloadTask0);
    }

    @Override  // com.dji.diagnostic.log.processor.download.ftp.FTPDownloadManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, FTPDownloadProgressCallback fTPDownloadProgressCallback0) {
        this.bYI = fTPDownloadProgressCallback0;
        this.logNameSizeMap.clear();
        this.logNameSizeMap.putAll(logProcessModel0.Os());
        for(Object object0: DiagnosticUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogCmdReceiver._3399, logProcessModel0.Oq()).keySet()) {
            this.logNameSizeMap.remove(((String)object0));
        }
        for(Object object1: DiagnosticUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogCmdReceiver.APP, logProcessModel0.Oq()).keySet()) {
            this.logNameSizeMap.remove(((String)object1));
        }
        this.logNameSizeMap.remove("0600_00_0000_00.zip");
        this.bYH.clear();
        this.bYG = 0L;
        for(Object object2: this.logNameSizeMap.entrySet()) {
            this.bYG += (long)(((Long)((Map.Entry)object2).getValue()));
            this.bYH.put(((Map.Entry)object2).getKey(), Long.valueOf(0L));
        }
        this.readyAsyncCalls.clear();
        this.runningAsyncCalls.clear();
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, int v) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, long v) {
        FTPDownloadProgressCallback fTPDownloadProgressCallback0 = this.bYI;
        if(fTPDownloadProgressCallback0 != null) {
            fTPDownloadProgressCallback0.fh(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(downloadTask0, v));
        }
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, long v, DJIError dJIError0) {
    }

    private ExecutorService executorService() {
    }

    private void finished(Deque deque0, Object object0) {
        synchronized(this) {
            if(!deque0.remove(object0)) {
                return;
            }
            this.promoteCalls();
            return;
        }
    }

    private void promoteCalls() {
    }
}

