package com.dji.diagnostic.log.processor.download;

import com.dji.diagnostic.log.processor.LogProcessModel;
import com.dji.diagnostic.log.processor.download.callback.LogDownloadCallback;
import com.dji.diagnostic.log.processor.download.callback.ManagerCallback;
import com.dji.diagnostic.log.processor.download.ftp.FTPManager;
import com.dji.diagnostic.log.processor.download.ftp.FTPManagerImpl;
import com.dji.diagnostic.log.processor.download.local.LocalManager;
import com.dji.diagnostic.log.processor.download.pigeon.PigeonLogManager;
import com.dji.diagnostic.log.processor.download.pigeon.PigeonLogManagerImpl;
import com.dji.diagnostic.log.processor.download.task.DownloadTask;
import dji.common.error.DJIError;
import java.util.Map.Entry;
import java.util.Map;

public class LogDownloaderImpl implements LogDownloader, ManagerCallback {
    private final String TAG;
    private volatile int bYg;
    private volatile int bYh;
    private LogDownloadCallback bYn;
    private FTPManager bYo;
    private LocalManager bYp;
    private PigeonLogManager bYq;
    private int bYr;
    private int bYs;
    private final float bYt;
    private final float bYu;
    private final float bYv;
    private Map bYw;
    private Map bYx;

    @Override  // com.dji.diagnostic.log.processor.download.LogDownloader
    public void OD() {
    }

    private FTPManager OE() {
        if(this.bYo == null) {
            synchronized(this) {
                if(this.bYo == null) {
                    this.bYo = new FTPManagerImpl();
                }
                return this.bYo;
            }
        }
        return this.bYo;
    }

    private LocalManager OF() {
    }

    private PigeonLogManager OG() {
        if(this.bYq == null) {
            synchronized(this) {
                if(this.bYq == null) {
                    this.bYq = new PigeonLogManagerImpl();
                }
                return this.bYq;
            }
        }
        return this.bYq;
    }

    private boolean OH() {
    }

    private int Wwwwwwww(String s, int v) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.ManagerCallback
    public void Wwwwwwwww(String s, int v) {
    }

    private int Wwwwwwwwww(String s, int v) {
        float f3;
        int v3;
        float f2;
        float f1;
        float f;
        __monitor_enter(this);
        int v1 = 0;
        try {
            int v2 = this.bYw.size();
            if(v2 < 2) {
                __monitor_exit(this);
                return v;
            }
            this.bYw.put(s, Integer.valueOf(v));
            if(v2 == 2) {
                for(Object object0: this.bYw.entrySet()) {
                    Map.Entry map$Entry0 = (Map.Entry)object0;
                    if(((String)map$Entry0.getKey()).equals(this.OF().getTag())) {
                        f = (float)v1;
                        f1 = ((float)(((int)(((Integer)map$Entry0.getValue()))))) * 0.2f;
                    }
                    else {
                        f = (float)v1;
                        f1 = ((float)(((int)(((Integer)map$Entry0.getValue()))))) * 0.8f;
                    }
                    v1 = (int)(f + f1);
                }
            }
            else {
                for(Object object1: this.bYw.entrySet()) {
                    Map.Entry map$Entry1 = (Map.Entry)object1;
                    if(((String)map$Entry1.getKey()).equals(this.OF().getTag())) {
                        f2 = (float)v1;
                        v3 = (int)(((Integer)map$Entry1.getValue()));
                        f3 = ((float)v3) * 0.2f;
                    }
                    else {
                        if(((String)map$Entry1.getKey()).equals(this.OG().getTag())) {
                            f2 = (float)v1;
                            v3 = (int)(((Integer)map$Entry1.getValue()));
                            f3 = ((float)v3) * 0.2f;
                            goto label_37;
                        }
                        f2 = (float)v1;
                        f3 = ((float)(((int)(((Integer)map$Entry1.getValue()))))) * 0.6f;
                    }
                label_37:
                    v1 = (int)(f2 + f3);
                }
            }
            __monitor_exit(this);
            return v1;
        label_42:
            __monitor_exit(this);
        }
        catch(Throwable throwable0) {
            goto label_42;
        }
        throw throwable0;
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.ManagerCallback
    public void Wwwwwwwwwww(String s, int v) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.LogDownloader
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, LogDownloadCallback logDownloadCallback0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.ManagerCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.ManagerCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, DJIError dJIError0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.LogDownloader
    public void destroy() {
        this.OE().destroy();
    }
}

