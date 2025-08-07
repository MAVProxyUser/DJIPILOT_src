package com.dji.diagnostic.log.processor.download.ftp;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.dji.diagnostic.log.processor.LogProcessModel;
import com.dji.diagnostic.log.processor.download.callback.FTPCompressProgressCallback;
import com.dji.diagnostic.log.processor.download.callback.FTPDownloadProgressCallback;
import com.dji.diagnostic.log.processor.download.callback.ManagerCallback;
import com.dji.diagnostic.log.processor.download.task.DownloadTask;
import com.dji.diagnostic.log.processor.download.task.FTPDownloadTask;
import com.dji.diagnostic.util.InnerUtil;
import dji.common.error.DJIError;

public class FTPManagerImpl implements FTPCompressProgressCallback, FTPDownloadProgressCallback, FTPManager {
    class SpyHandler extends Handler {
        final FTPManagerImpl bYS;

        public SpyHandler(FTPManagerImpl fTPManagerImpl0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private final String TAG;
    private FTPCompressManager bYJ;
    private FTPDownloadManager bYK;
    private ManagerCallback bYL;
    private static final int bYM;
    private static final int bYN;
    private boolean bYO;
    private boolean bYP;
    private SpyHandler bYQ;
    private volatile long bYR;

    @Override  // com.dji.diagnostic.log.processor.download.callback.FTPCompressProgressCallback
    public void OJ() {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.FTPCompressProgressCallback
    public void OK() {
    }

    private FTPCompressManager OM() {
    }

    private FTPDownloadManager ON() {
    }

    @Override  // com.dji.diagnostic.log.processor.download.ftp.FTPManager
    public void Ox() {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.FTPDownloadProgressCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.FTPDownloadProgressCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
        this.bYR = System.currentTimeMillis();
        InnerUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(downloadTask0, "download start");
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.FTPCompressProgressCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    static SpyHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPManagerImpl fTPManagerImpl0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPManagerImpl fTPManagerImpl0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.FTPDownloadProgressCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0, DJIError dJIError0) {
    }

    static SpyHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPManagerImpl fTPManagerImpl0, SpyHandler fTPManagerImpl$SpyHandler0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPManagerImpl fTPManagerImpl0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPManagerImpl fTPManagerImpl0, boolean z) {
        fTPManagerImpl0.bYP = z;
        return z;
    }

    @Override  // com.dji.diagnostic.log.processor.download.ftp.FTPManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, ManagerCallback managerCallback0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.FTPCompressProgressCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPDownloadTask fTPDownloadTask0) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.ftp.FTPManager
    public void destroy() {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.FTPCompressProgressCallback
    public void fg(int v) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.callback.FTPDownloadProgressCallback
    public void fh(int v) {
        this.bYL.Wwwwwwwww("FTPManagerImpl", v);
    }

    @Override  // com.dji.diagnostic.log.processor.download.ftp.FTPManager
    public String getTag() {
    }
}

