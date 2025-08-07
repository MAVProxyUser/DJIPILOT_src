package com.dji.diagnostic.log.processor;

import android.content.Context;
import com.dji.diagnostic.db.DataBaseProxy;
import com.dji.diagnostic.log.manager.model.LogRecord;
import com.dji.diagnostic.log.manager.model.UploadStatus;
import com.dji.diagnostic.log.processor.download.LogDownloader;
import com.dji.diagnostic.log.processor.download.callback.LogDownloadCallback;
import com.dji.diagnostic.log.processor.download.task.DownloadTask;
import com.dji.diagnostic.log.processor.record.LogRecorder;
import com.dji.diagnostic.log.processor.upload.LogUploader;
import com.dji.diagnostic.log.processor.upload.callback.LogUploadCallback;
import dji.common.error.DJIError;
import java.io.File;
import java.util.Iterator;
import java.util.List;

public class LogProcessor {
    private volatile int bXU;
    private volatile int bXV;
    private DataBaseProxy bXi;
    private LogDownloader bYd;
    private LogUploader bYe;
    private LogRecorder bYf;
    private volatile int bYg;
    private volatile int bYh;
    private LogProcessModel bYi;
    private LogAutoProcessCallback bYj;
    private Context context;

    public LogProcessor(Context context0, DataBaseProxy dataBaseProxy0) {
    }

    public void Illlllllllllllllll(String s, String s1) {
    }

    public List OA() {
        return this.Ov().OA();
    }

    public List OB() {
    }

    private LogDownloader Ot() {
    }

    private LogUploader Ou() {
    }

    private LogRecorder Ov() {
    }

    public void Ow() {
    }

    public void Ox() {
    }

    public void Oy() {
    }

    public void Oz() {
    }

    static LogDownloader Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessor logProcessor0) {
        return logProcessor0.Ot();
    }

    static LogUploader Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessor logProcessor0) {
        return logProcessor0.Ou();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessor logProcessor0) {
        return logProcessor0.bXV;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessor logProcessor0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessor logProcessor0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessor logProcessor0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessor logProcessor0, int v) {
        logProcessor0.bXU = v;
        return v;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessor logProcessor0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessor logProcessor0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessor logProcessor0, int v) {
    }

    static LogAutoProcessCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessor logProcessor0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0) {
        LogRecord logRecord0 = new LogRecord();
        logRecord0.logName = new File(logProcessModel0.Ol()).getName();
        logRecord0.logPath = logProcessModel0.Ol();
        logRecord0.bXa = System.currentTimeMillis();
        Iterator iterator0 = logProcessModel0.Os().values().iterator();
        long v;
        for(v = 0L; iterator0.hasNext(); v += (long)(((Long)object0))) {
            Object object0 = iterator0.next();
        }
        logRecord0.bXe = logProcessModel0.Ok();
        logRecord0.fileSize = (int)(v / 0x400L / 0x400L);
        logRecord0.bXf = UploadStatus.WAIT;
        logRecord0.isControlFlight = logProcessModel0.Gz();
        this.Ov().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logRecord0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, LogAutoProcessCallback logAutoProcessCallback0) {

        class com.dji.diagnostic.log.processor.LogProcessor.1 implements LogDownloadCallback {
            final LogProcessModel bYk;
            final LogProcessor bYl;

            com.dji.diagnostic.log.processor.LogProcessor.1(LogProcessor logProcessor0, LogProcessModel logProcessModel0) {
            }

            @Override  // com.dji.diagnostic.log.processor.download.callback.LogDownloadCallback
            public void Uuuuuuuuu(int v, int v1) {
            }

            @Override  // com.dji.diagnostic.log.processor.download.callback.LogDownloadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
            }

            @Override  // com.dji.diagnostic.log.processor.download.callback.LogDownloadCallback
            public void onDownloadFailed(DJIError dJIError0) {
            }

            @Override  // com.dji.diagnostic.log.processor.download.callback.LogDownloadCallback
            public void onDownloadSuccess() {
            }
        }


        class com.dji.diagnostic.log.processor.LogProcessor.2 implements LogUploadCallback {
            final LogProcessModel bYk;
            final LogProcessor bYl;
            final LogDownloadCallback bYm;

            com.dji.diagnostic.log.processor.LogProcessor.2(LogProcessor logProcessor0, LogProcessModel logProcessModel0, LogDownloadCallback logDownloadCallback0) {
            }

            @Override  // com.dji.diagnostic.log.processor.upload.callback.LogUploadCallback
            public void OC() {
            }

            @Override  // com.dji.diagnostic.log.processor.upload.callback.LogUploadCallback
            public void Uuuuuuuu(int v, int v1) {
            }

            @Override  // com.dji.diagnostic.log.processor.upload.callback.LogUploadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
            }

            @Override  // com.dji.diagnostic.log.processor.upload.callback.LogUploadCallback
            public void bV(String s) {
                this.bYl.Ox();
                this.bYl.Illlllllllllllllll(this.bYk.Ol(), s);
                this.bYl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bYk.Ol(), UploadStatus.UPLOAD_SUCCESS);
                if(LogProcessor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bYl) != null) {
                    LogProcessor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bYl).onSuccess(s);
                }
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, LogDownloadCallback logDownloadCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, List list0, LogUploadCallback logUploadCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, UploadStatus uploadStatus0) {
    }

    public void bT(String s) {
        this.Ov().bT(s);
    }

    public void bU(String s) {
        this.Ov().bU(s);
    }

    public void destroy() {
    }
}

