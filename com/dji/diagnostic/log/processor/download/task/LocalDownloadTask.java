package com.dji.diagnostic.log.processor.download.task;

import com.dji.diagnostic.log.processor.download.callback.DownloadTaskProgressListener;
import java.io.File;

public class LocalDownloadTask implements DownloadTask {
    private final String TAG;
    private String bZk;
    private DownloadTaskProgressListener bZo;
    private String bZp;
    private String bZq;
    private String bZr;
    private File bZs;
    private long bZt;

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public String OQ() {
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public long OR() {
        return this.bZs.length();
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public String OS() {
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public void Ow() {
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTaskProgressListener downloadTaskProgressListener0) {
        this.bZo = downloadTaskProgressListener0;
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public void bW(String s) {
        this.bZp = s;
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public void bX(String s) {
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public void bY(String s) {
    }

    private void fj(int v) {
        this.bZo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v);
    }

    @Override  // com.dji.diagnostic.log.processor.download.task.DownloadTask
    public File getFile() {
    }

    public static void lambda$MQM1mcCXHe0NAy-SuDfN4satZfg(LocalDownloadTask localDownloadTask0, int v) {
    }

    @Override
    public void run() {
    }
}

