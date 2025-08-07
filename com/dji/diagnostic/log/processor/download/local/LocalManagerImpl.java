package com.dji.diagnostic.log.processor.download.local;

import com.dji.diagnostic.log.processor.LogProcessModel;
import com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener;
import com.dji.diagnostic.log.processor.download.callback.ManagerCallback;
import com.dji.diagnostic.log.processor.download.task.DownloadTask;
import com.dji.diagnostic.log.processor.download.task.LocalDownloadTask;
import dji.common.error.DJIError;
import java.util.Deque;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class LocalManagerImpl implements DownloadTaskProgressListener, LocalManager {
    private final String TAG;
    private volatile Map bYB;
    private ManagerCallback bYL;
    private volatile Map bYT;
    private ExecutorService executorService;
    private int maxRequests;
    private final Deque readyAsyncCalls;
    private final Deque runningAsyncCalls;

    @Override  // com.dji.diagnostic.log.processor.download.local.LocalManager
    public void Ox() {
    }

    private int Wwwwwwwwww(String s, int v) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, long v) {
        __monitor_enter(this);
        int v1 = 0;
        try {
            this.bYT.put(s, Integer.valueOf(100));
            for(Object object0: this.bYT.values()) {
                v1 += (int)(((Integer)object0));
            }
            int v2 = v1 / this.bYT.size();
            if(v2 > 100) {
                v2 = 100;
            }
            __monitor_exit(this);
            return v2;
        label_14:
            __monitor_exit(this);
        }
        catch(Throwable throwable0) {
            goto label_14;
        }
        throw throwable0;
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocalDownloadTask localDownloadTask0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocalDownloadTask localDownloadTask0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.local.LocalManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, ManagerCallback managerCallback0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, int v) {
        ManagerCallback managerCallback0 = this.bYL;
        if(managerCallback0 != null) {
            managerCallback0.Wwwwwwwwwww("LocalManagerImpl", this.Wwwwwwwwww(downloadTask0.OQ(), v));
        }
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, long v) {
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

    @Override  // com.dji.diagnostic.log.processor.download.local.LocalManager
    public String getTag() {
    }

    private void promoteCalls() {
        if(this.runningAsyncCalls.size() >= this.maxRequests) {
            return;
        }
        if(this.readyAsyncCalls.isEmpty()) {
            return;
        }
        Iterator iterator0 = this.readyAsyncCalls.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            iterator0.remove();
            this.runningAsyncCalls.add(((LocalDownloadTask)object0));
            this.executorService().execute(((LocalDownloadTask)object0));
            if(this.runningAsyncCalls.size() >= this.maxRequests) {
                return;
            }
        }
    }
}

