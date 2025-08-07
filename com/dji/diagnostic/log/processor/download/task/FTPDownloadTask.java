package com.dji.diagnostic.log.processor.download.task;

import com.dji.diagnostic.log.processor.download.callback.AbstractCopyStreamListener;
import com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener;
import com.dji.diagnostic.util.FTPUtil;
import com.dji.diagnostic.util.InnerUtil;
import dji.common.error.DJIDiagnosticError;
import dji.log.DJILog;
import java.io.File;
import java.io.IOException;

public class FTPDownloadTask implements DownloadTask {
    private final int MAX_RETRY_COUNT;
    private final String TAG;
    private DownloadTaskProgressListener bZc;
    private String bZd;
    private String bZe;
    private String bZf;
    private boolean bZg;
    private String bZh;
    private File bZi;
    private long bZj;
    private String bZk;
    private int bZl;

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public String OQ() {
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public long OR() {
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public String OS() {
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public void Ow() {
    }

    public void Wwwwwwwwww(File file0) {
        this.bZi = file0;
    }

    static DownloadTaskProgressListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPDownloadTask fTPDownloadTask0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPDownloadTask fTPDownloadTask0) {
        return fTPDownloadTask0.bZg;
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTaskProgressListener downloadTaskProgressListener0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public void bW(String s) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public void bX(String s) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public void bY(String s) {
    }

    public void bZ(String s) {
    }

    private void ca(String s) {
        ++this.bZl;
        long[] arr_v = new long[1];
        FTPUtil fTPUtil0 = new FTPUtil();
        try {
            fTPUtil0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bZd, 21, "dji_ftp", "DJi_dajiang001");
        }
        catch(IOException unused_ex) {
            InnerUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, "connect try:" + this.bZl);
            if(this.bZl < 5) {
                this.ca(s);
                return;
            }
            InnerUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, DJIDiagnosticError.CONNECT_FTP_SERVER_FAILED);
            this.bZc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, 0L, DJIDiagnosticError.CONNECT_FTP_SERVER_FAILED);
            return;
        }
        try {
            fTPUtil0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, this.bZi, new AbstractCopyStreamListener(arr_v) {
                final long[] bZm;
                final FTPDownloadTask bZn;

                @Override  // com.dji.diagnostic.log.processor.download.callback.AbstractCopyStreamListener
                public boolean OI() {
                }

                @Override  // org.apache.commons.net.io.CopyStreamListener
                public void bytesTransferred(long v, int v1, long v2) {
                }
            });
            fTPUtil0.Pi();
            DJILog.d("FTPDownloadTask", this.OQ() + " download done", new Object[0]);
            this.bZc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
        catch(IOException iOException0) {
            DJILog.e("FTPDownloadTask", this.OQ() + " download error, retry:" + this.bZl + "\n" + iOException0.getMessage(), new Object[0]);
            fTPUtil0.Pi();
            if(this.bZl < 5) {
                InnerUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, "download try:" + this.bZl);
                this.bZc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, 0L);
                this.ca(s);
                return;
            }
            InnerUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, DJIDiagnosticError.FTP_DOWNLOAD_FAILED);
            this.bZc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, arr_v[0], DJIDiagnosticError.FTP_DOWNLOAD_FAILED);
        }
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public File getFile() {
        return this.bZi;
    }

    @Override
    public void run() {
    }
}

